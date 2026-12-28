import IdeSettings.packagePrefix
import sbtunidoc.ScalaUnidocPlugin

ThisBuild / description :=
  "Fine-grained algebraic type classes for Scala 3 library authors."

ThisBuild / homepage := Some(url("https://alecdorrington.com/scalgebra"))

ThisBuild / organization         := "com.alecdorrington"
ThisBuild / organizationName     := "Alec Dorrington"
ThisBuild / organizationHomepage := Some(url("https://alecdorrington.com"))

ThisBuild / versionScheme := Some("strict")

ThisBuild / licenses :=
  List("MIT" -> url("https://opensource.org/licenses/MIT"))

ThisBuild / developers := List(Developer(
  id = "SgtSwagrid",
  name = "Alec Dorrington",
  email = "alecdorrington@gmail.com",
  url = url("https://github.com/SgtSwagrid"),
))

ThisBuild / scalaVersion := "3.9.0"

ThisBuild / scalacOptions ++= Seq(
  "-explain",
  "-explain-types",
  "-explain-cyclic",
)

// MUnit is used as the test framework for all subprojects.
ThisBuild / libraryDependencies += "org.scalameta" %% "munit" % "1.3.7" % Test

lazy val `scalgebra-root` = project
  .in(file("."))
  .enablePlugins(ScalaUnidocPlugin)
  .aggregate(
    `scalgebra`,
    `scalgebra-connector-algebird`,
    `scalgebra-connector-breeze`,
    `scalgebra-connector-cats`,
    `scalgebra-connector-scalaz`,
    `scalgebra-connector-spire`,
    `scalgebra-connector-zio-prelude`,
  )
  .settings(
    // sbt already names the project to Scaladoc, after its artifact, so that
    // name is replaced: an option given twice is warned of.
    ScalaUnidoc / unidoc / scalacOptions ~= { options =>
      val (before, after) = options.span(_ != "-project")
      before ++ Seq("-project", "Scalgebra") ++ after.drop(2)
    },
  )

lazy val `scalgebra` = project
  .in(file("core"))
  .settings(packagePrefix := "com.alecdorrington.scalgebra")

lazy val `scalgebra-connector-algebird` = project
  .in(file("connectors/algebird"))
  .dependsOn(`scalgebra`)
  .settings(
    packagePrefix := "com.alecdorrington.scalgebra.connector.algebird",
    libraryDependencies += ("com.twitter" %% "algebird-core" % "0.13.10").cross(
      CrossVersion.for3Use2_13,
    ),
  )

lazy val `scalgebra-connector-breeze` = project
  .in(file("connectors/breeze"))
  .dependsOn(`scalgebra`)
  .settings(
    packagePrefix := "com.alecdorrington.scalgebra.connector.breeze",
    libraryDependencies += "org.scalanlp" %% "breeze" % "2.1.0",
  )

lazy val `scalgebra-connector-cats` = project
  .in(file("connectors/cats"))
  .dependsOn(`scalgebra`)
  .settings(
    packagePrefix := "com.alecdorrington.scalgebra.connector.cats",
    libraryDependencies += "org.typelevel" %% "algebra" % "2.13.0",
  )

lazy val `scalgebra-connector-scalaz` = project
  .in(file("connectors/scalaz"))
  .dependsOn(`scalgebra`)
  .settings(
    packagePrefix := "com.alecdorrington.scalgebra.connector.scalaz",
    libraryDependencies += "org.scalaz" %% "scalaz-core" % "7.3.9",
  )

lazy val `scalgebra-connector-spire` = project
  .in(file("connectors/spire"))
  .dependsOn(`scalgebra`)
  .settings(
    packagePrefix := "com.alecdorrington.scalgebra.connector.spire",
    libraryDependencies += "org.typelevel" %% "spire" % "0.18.0",
  )

lazy val `scalgebra-connector-zio-prelude` = project
  .in(file("connectors/zio-prelude"))
  .dependsOn(`scalgebra`)
  .settings(
    packagePrefix := "com.alecdorrington.scalgebra.connector.zioprelude",
    libraryDependencies += "dev.zio" %% "zio-prelude" % "1.0.0-RC49",
  )
