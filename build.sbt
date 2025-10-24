ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.7"

lazy val root = (project in file("."))
    .settings(
        name := "scala-tests",
        version := "0.1.0",
        libraryDependencies ++= Seq(
            "org.springframework.boot" % "spring-boot-starter-web" % "3.3.4",
            "org.springframework.boot" % "spring-boot-starter-data-jpa" % "3.3.4",
            "com.h2database" % "h2" % "2.2.224",
            "org.springframework.boot" % "spring-boot-starter-test" % "3.3.4" % Test
        )
    )