import sbt.*

object AppDependencies {

  private val bootstrapVersion    = "10.10.0"
  private val hmrcMongoVersion    = "2.15.0"
  private lazy val logbackVersion = "1.6.8"

  val compile = Seq(
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30" % bootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"        % hmrcMongoVersion,
    "org.typelevel"     %% "cats-core"                 % "2.13.0",
    "com.networknt"      % "json-schema-validator"     % "1.5.9" exclude ("org.slf4j", "slf4j-api")
      exclude ("com.fasterxml.jackson.core", "jackson-databind")
  )

  val test = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30"  % bootstrapVersion % Test,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30" % hmrcMongoVersion % Test,
    "org.scalatestplus" %% "scalacheck-1-17"         % "3.2.18.0"       % Test
  )

  val itDependencies = Seq.empty

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )
}
