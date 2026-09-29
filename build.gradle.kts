plugins {
    alias(libs.plugins.iridium.conventions)
}

dependencies {
    api(libs.iridium.core)
    api(libs.iridium.config)
    api(libs.iridium.log)
    compileOnly(libs.iridium.web)
    compileOnly(libs.iridium.codegen)
    annotationProcessor(libs.iridium.codegen)
    annotationProcessor(libs.iridium.core)
    annotationProcessor(libs.iridium.web)
    annotationProcessor(libs.iridium.config)

    api(libs.jimmer.sql)
    api(libs.jackson.databind)
    implementation(libs.hikaricp)
}
