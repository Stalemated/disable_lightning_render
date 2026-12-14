import dev.kikugie.stonecutter.build.StonecutterBuildExtension

val sc = extensions.getByType<StonecutterBuildExtension>()
val loader = sc.current.project.substringAfter('-')
val minecraft = sc.current.version
val slibVersion = sc.properties.get<String>("deps.slib")
val yacl = "dev.isxander:yet-another-config-lib:${sc.properties.get<String>("deps.yacl")}-$loader"
val jankson = "blue.endless:jankson:${sc.properties.get<String>("deps.jankson")}"
val slibLocal = flag("slibLocal")
val withSlib = !flag("noSlib")
val withYacl = withSlib && !flag("noYacl")

data class LoaderConfigurations(val compileOnly: String, val runtimeOnly: String)

val loaderConfigurations = mapOf(
    "fabric" to LoaderConfigurations("modCompileOnly", "modLocalRuntime"),
    "forge" to LoaderConfigurations("modCompileOnly", "modRuntimeOnly"),
    "neoforge" to LoaderConfigurations("compileOnly", "runtimeOnly"),
)

fun remappedTestRuntimeOnly(): String {
    val remapped = extensions.getByName("obfuscation").withGroovyBuilder {
        "createRemappingConfiguration"(configurations.getByName("testRuntimeOnly"))
    } as Configuration
    return remapped.name
}

val slibTestRuntime: Map<String, () -> String> = mapOf(
    "forge" to ::remappedTestRuntimeOnly,
    "neoforge" to { "testRuntimeOnly" },
)

val devMods: Map<String, () -> String> = mapOf(
    "fabric" to { "com.terraformersmc:modmenu:${sc.properties.get<String>("deps.modmenu")}" },
)

val janksonDevRuntime: Map<String, String> = mapOf(
    "fabric" to "localRuntime",
)

val loaderConfiguration = requireNotNull(loaderConfigurations[loader]) {
    "loader must be one of ${loaderConfigurations.keys.toList()}, got '$loader'"
}
val slib = if (slibLocal) "com.stalemated.lib:s-lib-$loader:$slibVersion+$minecraft" else "maven.modrinth:s-lib:$slibVersion+$minecraft-$loader"

repositories {
    exclusiveContent {
        forRepository { maven("https://api.modrinth.com/maven") { name = "Modrinth" } }
        filter { includeGroup("maven.modrinth") }
    }
    exclusiveContent {
        forRepository { mavenLocal() }
        filter { includeGroup("com.stalemated.lib") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.isxander.dev/releases") { name = "Isxander" } }
        filter { includeGroup("dev.isxander") }
    }
    exclusiveContent {
        forRepository { maven("https://thedarkcolour.github.io/KotlinForForge/") { name = "KotlinForForge" } }
        filter { includeGroup("thedarkcolour") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.quiltmc.org/repository/release") { name = "QuiltMC" } }
        filter { includeGroup("org.quiltmc.parsers") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.terraformersmc.com/releases") { name = "TerraformersMC" } }
        filter { includeGroup("com.terraformersmc") }
    }
}

dependencies {
    add(loaderConfiguration.compileOnly, slib)
    add(loaderConfiguration.compileOnly, yacl)
    slibTestRuntime[loader]?.let {
        val testRuntime = it()
        add(testRuntime, slib)
        add(testRuntime, yacl)
    }

    if (withSlib) {
        add(loaderConfiguration.runtimeOnly, slib)
        janksonDevRuntime[loader]?.let { add(it, jankson) }
    }
    if (withYacl) {
        add(loaderConfiguration.runtimeOnly, yacl)
        devMods[loader]?.let { add(loaderConfiguration.runtimeOnly, it()) { isTransitive = false } }
    }

    add("testRuntimeOnly", jankson)
}
