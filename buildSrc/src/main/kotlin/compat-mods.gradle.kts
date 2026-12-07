import dev.kikugie.stonecutter.build.StonecutterBuildExtension
import groovy.json.JsonOutput
import groovy.json.JsonSlurper

plugins {
    `java-library`
}

val sc = extensions.getByType<StonecutterBuildExtension>()
val modId = sc.properties.get<String>("mod.id")
val modPackage = sc.properties.get<String>("mod.group").replace('.', '/')
val absentPackages = COMPAT_PACKAGES.filterKeys { sc.properties.getOrNull<String>("deps.$it") == null }.values.toList()

if (absentPackages.isNotEmpty()) {
    sourceSets.main {
        java {
            absentPackages.forEach { exclude("$modPackage/compat/$it/**", "$modPackage/mixin/client/compat/$it/**") }
        }
    }

    tasks.processResources {
        val mixinConfig = destinationDir.resolve("$modId.mixins.json")
        val absentMixinPrefixes = absentPackages.map { "compat.$it." }
        inputs.property("absentCompatPackages", absentPackages)
        doLast {
            val config = JsonSlurper().parse(mixinConfig) as Map<*, *>
            val presentMixins = config.mapValues { (_, value) ->
                if (value is List<*>) value.filterNot { mixin -> absentMixinPrefixes.any { (mixin as String).startsWith(it) } } else value
            }
            mixinConfig.writeText(JsonOutput.prettyPrint(JsonOutput.toJson(presentMixins)))
        }
    }
}

val loader = sc.current.project.substringAfter('-')
val minimumCompatVersions = sc.properties.rawOrNull("min_compat")?.asMap().orEmpty().keys
    .associateWith { mod -> sc.properties.get<String>("min_compat.$mod") }
val optionalDependencyFlags = mapOf("forge" to "mandatory = false", "neoforge" to "type = \"optional\"")

if (minimumCompatVersions.isNotEmpty()) {
    tasks.processResources {
        val fabricMetadata = destinationDir.resolve("fabric.mod.json")
        val tomlMetadata = listOf("META-INF/neoforge.mods.toml", "META-INF/mods.toml").map { destinationDir.resolve(it) }
        val isFabric = loader == "fabric"
        val breaks = minimumCompatVersions.mapValues { (_, version) -> "<$version" }
        val optionalDependencyFlag = if (isFabric) "" else requireNotNull(optionalDependencyFlags[loader]) {
            "min_compat needs a loader in ${optionalDependencyFlags.keys + "fabric"}, got '$loader'"
        }
        val dependencySide = modSides(sc.properties.get<String>("mod.environment")).dependencySide
        val optionalDependencies = minimumCompatVersions.entries.joinToString("") { (mod, version) ->
            "\n[[dependencies.$modId]]\nmodId = \"$mod\"\n$optionalDependencyFlag\nversionRange = \"[$version,)\"\nordering = \"NONE\"\nside = \"$dependencySide\"\n"
        }
        inputs.property("minimumCompatVersions", minimumCompatVersions)
        doLast {
            if (isFabric) {
                val metadata = JsonSlurper().parse(fabricMetadata) as Map<*, *>
                fabricMetadata.writeText(JsonOutput.prettyPrint(JsonOutput.toJson(metadata + ("breaks" to breaks))))
                return@doLast
            }

            val modsToml = requireNotNull(tomlMetadata.firstOrNull { it.exists() }) {
                "min_compat needs a mods.toml or neoforge.mods.toml in ${tomlMetadata.first().parentFile}, found neither"
            }
            modsToml.appendText(optionalDependencies)
        }
    }
}
