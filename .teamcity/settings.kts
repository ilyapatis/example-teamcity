import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.maven
import jetbrains.buildServer.configs.kotlin.triggers.vcs

version = "2026.3"

project {
    // Подставьте реальный id вашего проекта — он виден в адресной строке
    // TeamCity: .../admin/editProject.html?projectId=ExampleTeamcity
    id = "ExampleTeamcity"
    name = "Example TeamCity"

    buildType(Build)
}

object Build : BuildType({
    name = "Build"
    id = "Build"

    artifactRules = "target/*.jar => jars"

    vcs {
        root(DslContext.settingsRoot)
    }

    steps {
        maven {
            name = "Deploy (master)"
            id = "Build_and_Test"

            conditions {
                equals("teamcity.build.branch", "master")
            }
            goals = "clean deploy"
            userSettingsSelection = "global-settings"
        }
        maven {
            name = "Test (other branches)"
            id = "Test_other_branches"

            conditions {
                doesNotEqual("teamcity.build.branch", "master")
            }
            goals = "clean test"
        }
    }

    triggers {
        vcs {
        }
    }
})

