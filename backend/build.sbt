ThisBuild / organization := "org.avrp"
ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "3.9.0"
ThisBuild / javacOptions ++= Seq("--release", "21")
ThisBuild / scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked",
  "-Wvalue-discard",
  "-Wunused:all"
)

lazy val zioVersion = "2.1.26"
lazy val tapirVersion = "1.14.1"

lazy val commonSettings = Seq(
  Test / parallelExecution := true,
  Test / fork := true
)

lazy val domain = project
  .in(file("modules/domain"))
  .settings(commonSettings)
  .settings(name := "avrp-domain")

lazy val application = project
  .in(file("modules/application"))
  .dependsOn(domain)
  .settings(commonSettings)
  .settings(name := "avrp-application")

lazy val infrastructure = project
  .in(file("modules/infrastructure"))
  .dependsOn(domain, application)
  .settings(commonSettings)
  .settings(name := "avrp-infrastructure")

lazy val api = project
  .in(file("modules/api"))
  .dependsOn(domain, application, infrastructure)
  .settings(commonSettings)
  .settings(name := "avrp-api")
  .settings(
    libraryDependencies ++= Seq(
      "dev.zio" %% "zio" % zioVersion,
      "dev.zio" %% "zio-streams" % zioVersion,
      "com.softwaremill.sttp.tapir" %% "tapir-zio" % tapirVersion,
      "com.softwaremill.sttp.tapir" %% "tapir-zio-http-server" % tapirVersion,
      "dev.zio" %% "zio-test" % zioVersion % Test,
      "dev.zio" %% "zio-test-sbt" % zioVersion % Test,
      "dev.zio" %% "zio-test-scalacheck" % zioVersion % Test
    ),
    testFrameworks += new TestFramework("zio.test.sbt.ZTestFramework")
  )

lazy val root = project
  .in(file("."))
  .aggregate(domain, application, infrastructure, api)
  .settings(
    name := "avrp-backend",
    publish / skip := true,
    Compile / sources := Nil,
    Test / sources := Nil
  )
