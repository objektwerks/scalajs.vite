enablePlugins(ScalaJSPlugin)

scalaVersion := "3.10.2-RC1"
libraryDependencies ++= {
  Seq(
    "org.scala-js" %%% "scalajs-dom" % "2.8.1",
    "com.outr" %%% "scribe" % "3.19.0",
    "com.lihaoyi" %%% "utest" % "0.9.5" % Test
  )
}
scalacOptions ++= Seq(
  "-Wunused:all"
)
jsEnv := new org.scalajs.jsenv.jsdomnodejs.JSDOMNodeJSEnv()
testFrameworks += new TestFramework("utest.runner.Framework")
scalaJSUseMainModuleInitializer := true
