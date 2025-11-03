scalaVersion := "3.7.3"

assembly / assemblyMergeStrategy := {
  case PathList(path@_*) if path.last == "module-info.class" => MergeStrategy.discard
  case x => (assembly / assemblyMergeStrategy).value(x)
}
