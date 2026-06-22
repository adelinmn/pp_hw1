error id: 6912C9F3582114617C3B59BB79ED8CFA
file://<WORKSPACE>/src/main/scala/decoder/Reader.scala
### java.lang.AssertionError: assertion failed

occurred in the presentation compiler.



action parameters:
uri: file://<WORKSPACE>/src/main/scala/decoder/Reader.scala
text:
```scala
package decoder

import Types.*
import Convertor.*
import Decoder.*

import java.nio.file.{Files, Path, Paths}
import scala.jdk.CollectionConverters.*
object Reader {
  // Parsing a colour .ppm image (header P6)

  def readBarcodes(ppmSource: String, ppmOutput: String) : List[(String, String)] = {
    val path: Path = Paths.get(".")
    val dir1: Path = path.resolve(ppmSource)
    val ppmExtension = ".ppm"

    if (Files.notExists(dir1)) {
      Files.createDirectories(dir1)
    }
    val fnames: List[String] = Files.list(dir1)
      .iterator()
      .asScala
      .map(_.getFileName.toString)
      .filter(!_.startsWith("."))
      .map(_.replaceFirst("[.][^.]+$", ""))
      .toList
      .sorted

    val p = new Parser().apply(dir1)
    val PPMImages = fnames.map(p)
    val PGMImages = PPMImages.map(toGreyScale)
    val PBMImages = PGMImages.map(toBlackAndWhite)

    val processedBarcodesPath = path.resolve(ppmOutput)

    if (Files.notExists(processedBarcodesPath)) {
      Files.createDirectories(processedBarcodesPath)
    }

    val pbmCreator = createPBMFile(processedBarcodesPath)
    fnames.zip(PBMImages).foreach(pair => pair._2 match {
      case Right(p) => pbmCreator(pair._1, p)
      case _ => None
    })

    fnames.zip(PBMImages.map {
      case Right(img) =>
        val sliceHeight: Int = img.height / 3
        val start: Int = img.height / 2 - sliceHeight / 2
        val end: Int = img.height / 2 + sliceHeight / 2
        val imageCenter = img.pixelData.slice(start, end)
        imageCenter.flatMap(checkRow).flatMap(solve).distinct.headOption.getOrElse("Codul de bare nu a fost identificat.")
      case Left(_) => ""
    })
  }
}

```


presentation compiler configuration:
Scala version: 3.8.2-bin-nonbootstrapped
Classpath:
<WORKSPACE>/.bloop/root/bloop-bsp-clients-classes/classes-Metals-WdF4AaOSSLSs5ac92b4E1w== [exists ], <HOME>/.cache/bloop/semanticdb/com.sourcegraph.semanticdb-javac.0.11.2/semanticdb-javac-0.11.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.8.2/scala3-library_3-3.8.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/com/github/tototoshi/scala-csv_3/1.3.10/scala-csv_3-1.3.10.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/scalameta_3/4.15.2/scalameta_3-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/3.8.2/scala-library-3.8.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/parsers_3/4.15.2/parsers_3-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/trees_2.13/4.15.2/trees_2.13-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/common_2.13/4.15.2/common_2.13-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/io_2.13/4.15.2/io_2.13-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/com/lihaoyi/sourcecode_2.13/0.4.4/sourcecode_2.13-0.4.4.jar [exists ], <WORKSPACE>/.bloop/root/bloop-bsp-clients-classes/classes-Metals-WdF4AaOSSLSs5ac92b4E1w==/META-INF/best-effort [missing ]
Options:
-Xsemanticdb -sourceroot <WORKSPACE> -Ywith-best-effort-tasty




#### Error stacktrace:

```
scala.runtime.Scala3RunTime$.assertFailed(Scala3RunTime.scala:13)
	dotty.tools.dotc.core.TypeOps$.dominators$1(TypeOps.scala:248)
	dotty.tools.dotc.core.TypeOps$.approximateOr$1(TypeOps.scala:392)
	dotty.tools.dotc.core.TypeOps$.orDominator(TypeOps.scala:410)
	dotty.tools.dotc.core.Types$OrType.join(Types.scala:3691)
	dotty.tools.dotc.core.Types$OrType.widenUnionWithoutNull(Types.scala:3707)
	dotty.tools.dotc.core.Types$Type.widenUnion(Types.scala:1464)
	dotty.tools.dotc.core.ConstraintHandling.widenOr$1(ConstraintHandling.scala:676)
	dotty.tools.dotc.core.ConstraintHandling.widenInferred(ConstraintHandling.scala:697)
	dotty.tools.dotc.core.ConstraintHandling.widenInferred$(ConstraintHandling.scala:29)
	dotty.tools.dotc.core.TypeComparer.widenInferred(TypeComparer.scala:34)
	dotty.tools.dotc.core.ConstraintHandling.instanceType(ConstraintHandling.scala:738)
	dotty.tools.dotc.core.ConstraintHandling.instanceType$(ConstraintHandling.scala:29)
	dotty.tools.dotc.core.TypeComparer.instanceType(TypeComparer.scala:34)
	dotty.tools.dotc.core.TypeComparer$.instanceType(TypeComparer.scala:3516)
	dotty.tools.dotc.core.Types$TypeVar.typeToInstantiateWith(Types.scala:5164)
	dotty.tools.dotc.core.Types$TypeVar.instantiate(Types.scala:5174)
	dotty.tools.dotc.typer.Inferencing.tryInstantiate$1(Inferencing.scala:830)
	dotty.tools.dotc.typer.Inferencing.doInstantiate$1(Inferencing.scala:833)
	dotty.tools.dotc.typer.Inferencing.instantiateTypeVars(Inferencing.scala:836)
	dotty.tools.dotc.typer.Inferencing.instantiateTypeVars$(Inferencing.scala:639)
	dotty.tools.dotc.typer.Typer.instantiateTypeVars(Typer.scala:163)
	dotty.tools.dotc.typer.Inferencing.interpolateTypeVars(Inferencing.scala:707)
	dotty.tools.dotc.typer.Inferencing.interpolateTypeVars$(Inferencing.scala:639)
	dotty.tools.dotc.typer.Typer.interpolateTypeVars(Typer.scala:163)
	dotty.tools.dotc.typer.Typer.simplify(Typer.scala:3896)
	dotty.tools.dotc.typer.Typer.typedUnadapted(Typer.scala:3881)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3965)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3970)
	dotty.tools.dotc.typer.Typer.traverse$1(Typer.scala:4019)
	dotty.tools.dotc.typer.Typer.typedStats(Typer.scala:4039)
	dotty.tools.dotc.typer.Typer.typedBlockStats(Typer.scala:1537)
	dotty.tools.dotc.typer.Typer.typedBlock(Typer.scala:1541)
	dotty.tools.dotc.typer.Typer.typedUnnamed$1(Typer.scala:3792)
	dotty.tools.dotc.typer.Typer.typedUnadapted(Typer.scala:3878)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3965)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3970)
	dotty.tools.dotc.typer.Typer.typedExpr(Typer.scala:4082)
	dotty.tools.dotc.typer.Typer.$anonfun$69(Typer.scala:3130)
	dotty.tools.dotc.inlines.PrepareInlineable$.dropInlineIfError(PrepareInlineable.scala:256)
	dotty.tools.dotc.typer.Typer.typedDefDef(Typer.scala:3130)
	dotty.tools.dotc.typer.Typer.typedNamed$1(Typer.scala:3766)
	dotty.tools.dotc.typer.Typer.typedUnadapted(Typer.scala:3877)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3965)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3970)
	dotty.tools.dotc.typer.Typer.traverse$1(Typer.scala:3992)
	dotty.tools.dotc.typer.Typer.typedStats(Typer.scala:4039)
	dotty.tools.dotc.typer.Typer.typedClassDef(Typer.scala:3433)
	dotty.tools.dotc.typer.Typer.typedTypeOrClassDef$1(Typer.scala:3772)
	dotty.tools.dotc.typer.Typer.typedNamed$1(Typer.scala:3776)
	dotty.tools.dotc.typer.Typer.typedUnadapted(Typer.scala:3877)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3965)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3970)
	dotty.tools.dotc.typer.Typer.traverse$1(Typer.scala:3992)
	dotty.tools.dotc.typer.Typer.typedStats(Typer.scala:4039)
	dotty.tools.dotc.typer.Typer.typedPackageDef(Typer.scala:3568)
	dotty.tools.dotc.typer.Typer.typedUnnamed$1(Typer.scala:3818)
	dotty.tools.dotc.typer.Typer.typedUnadapted(Typer.scala:3878)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3965)
	dotty.tools.dotc.typer.Typer.typed(Typer.scala:3970)
	dotty.tools.dotc.typer.Typer.typedExpr(Typer.scala:4082)
	dotty.tools.dotc.typer.TyperPhase.typeCheck$$anonfun$1(TyperPhase.scala:47)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	dotty.tools.dotc.core.Phases$Phase.monitor(Phases.scala:533)
	dotty.tools.dotc.typer.TyperPhase.typeCheck(TyperPhase.scala:53)
	dotty.tools.dotc.typer.TyperPhase.$anonfun$4(TyperPhase.scala:99)
	scala.collection.Iterator$$anon$6.hasNext(Iterator.scala:495)
	scala.collection.Iterator$$anon$9.hasNext(Iterator.scala:599)
	scala.collection.immutable.List.prependedAll(List.scala:156)
	scala.collection.immutable.List$.from(List.scala:682)
	scala.collection.immutable.List$.from(List.scala:682)
	scala.collection.IterableOps$WithFilter.map(Iterable.scala:911)
	dotty.tools.dotc.typer.TyperPhase.runOn(TyperPhase.scala:98)
	dotty.tools.dotc.Run.runPhases$1$$anonfun$1(Run.scala:380)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.ArrayOps$.foreach$extension(ArrayOps.scala:1324)
	dotty.tools.dotc.Run.runPhases$1(Run.scala:373)
	dotty.tools.dotc.Run.compileUnits$$anonfun$1$$anonfun$2(Run.scala:420)
	dotty.tools.dotc.Run.compileUnits$$anonfun$1$$anonfun$adapted$1(Run.scala:420)
	scala.Function0.apply$mcV$sp(Function0.scala:42)
	dotty.tools.dotc.Run.showProgress(Run.scala:482)
	dotty.tools.dotc.Run.compileUnits$$anonfun$1(Run.scala:420)
	dotty.tools.dotc.Run.compileUnits$$anonfun$adapted$1(Run.scala:432)
	dotty.tools.dotc.util.Stats$.maybeMonitored(Stats.scala:69)
	dotty.tools.dotc.Run.compileUnits(Run.scala:432)
	dotty.tools.dotc.Run.compileSources(Run.scala:319)
	dotty.tools.dotc.interactive.InteractiveDriver.run(InteractiveDriver.scala:165)
	dotty.tools.pc.CachingDriver.run(CachingDriver.scala:44)
	dotty.tools.pc.WithCompilationUnit.<init>(WithCompilationUnit.scala:31)
	dotty.tools.pc.SimpleCollector.<init>(PcCollector.scala:357)
	dotty.tools.pc.PcSemanticTokensProvider$Collector$.<init>(PcSemanticTokensProvider.scala:63)
	dotty.tools.pc.PcSemanticTokensProvider.Collector$lzyINIT1(PcSemanticTokensProvider.scala:63)
	dotty.tools.pc.PcSemanticTokensProvider.Collector(PcSemanticTokensProvider.scala:63)
	dotty.tools.pc.PcSemanticTokensProvider.provide(PcSemanticTokensProvider.scala:88)
	dotty.tools.pc.ScalaPresentationCompiler.semanticTokens$$anonfun$1(ScalaPresentationCompiler.scala:158)
	scala.meta.internal.pc.CompilerAccess.withSharedCompiler(CompilerAccess.scala:149)
	scala.meta.internal.pc.CompilerAccess.$anonfun$1(CompilerAccess.scala:93)
	scala.meta.internal.pc.CompilerAccess.onCompilerJobQueue$$anonfun$1(CompilerAccess.scala:210)
	scala.meta.internal.pc.CompilerJobQueue$Job.run(CompilerJobQueue.scala:153)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	java.base/java.lang.Thread.run(Thread.java:1583)
```
#### Short summary: 

java.lang.AssertionError: assertion failed