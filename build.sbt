ThisBuild / version := "1.0.0"
ThisBuild / scalaVersion := "3.3.4"

lazy val root = (project in file("."))
  .settings(
    name := "cobblestone-drop",
    
    // Repository for PaperMC
    resolvers ++= Seq(
      "PaperMC" at "https://repo.papermc.io/repository/maven-public/",
      "Sonatype OSS Snapshots" at "https://oss.sonatype.org/content/repositories/snapshots"
    ),
    
    // Dependencies
    libraryDependencies ++= Seq(
      "io.papermc.paper" % "paper-api" % "1.20.2-R0.1-SNAPSHOT" % "provided"
    ),
    
    // Java compatibility
    javacOptions ++= Seq("-source", "17", "-target", "17"),
    scalacOptions ++= Seq(
      "-release:17",
      "-deprecation",
      "-feature",
      "-unchecked"
    ),
    
    // Assembly plugin settings for creating fat JAR
    assembly / assemblyMergeStrategy := {
      case PathList("META-INF", xs @ _*) => MergeStrategy.discard
      case x => MergeStrategy.first
    },
    
    // Output JAR name
    assembly / assemblyJarName := s"${name.value}-${version.value}.jar",
    
    // Copy resources
    Compile / resourceDirectory := baseDirectory.value / "src" / "main" / "resources"
  ) 