plugins {
    id("version-catalog")
    id("maven-publish")
}

catalog {
    versionCatalog {
        from(files("../gradle/libs.versions.toml"))
    }
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                groupId = "com.thussey"
                artifactId = "notesversioncatalogtoml"
                version = "1.0.0"

                from(components["versionCatalog"])

                pom {
                    name.set("Version Catalog")
                    description.set("A master version catalog for other modules.")
                    url.set("https://github.com/yourcompany/yourproject")

                    licenses {
                        license {
                            name.set("The Apache License, Version 2.0")
                            url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                        }
                    }
                    developers {
                        developer {
                            id.set("your-id")
                            name.set("Your Name")
                            email.set("you@example.com")
                        }
                    }
                }
            }
        }
        repositories {
            mavenLocal {
                name = "local"
            }
        }
    }
}
