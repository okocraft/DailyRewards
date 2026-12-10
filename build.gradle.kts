plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.platform.paper)
    jarName = "DailyRewards-${project.version}"
}
