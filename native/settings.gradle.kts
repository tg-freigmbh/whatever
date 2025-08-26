rootProject.name = "native"
repeat(1000) {

    include("native-$it")
}
run {
    gradle.lifecycle.beforeProject {
        project.plugins.apply("cpp-library")
    }
}