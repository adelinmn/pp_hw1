error id: E50A2B7645D431B0C01BC578B8B6636B
file://<WORKSPACE>/src/main/scala/decoder/Decoder.scala
### java.lang.AssertionError: assertion failed: position error, parent span does not contain child span
parent      =  extends Conversion[Char, Bit] {
  def apply(x: Char): Bit =
    x match
      {
        case _ =>
          <empty>
      }
} # -1,
parent span = <185..333>,
child       = def apply(x: Char): Bit =
  x match
    {
      case _ =>
        <empty>
    } # -1,
child span  = [219..223..357]

occurred in the presentation compiler.



action parameters:
uri: file://<WORKSPACE>/src/main/scala/decoder/Decoder.scala
text:
```scala
package decoder

import Types.{Bit, Digit, Even, Odd, NoParity, One, Parity, Pixel, Str, Zero}
import scala.collection.immutable

object Decoder {
    // TODO 1.1.1
    given char2Bit: Conversion[Char, Bit] with 
      def apply(x: Char): Bit = x match 
    given int2Bit: Conversion[Int, Bit] with
      def apply(s: Int): Bit = ???

    // TODO 1.1.2
    extension(c:Bit)
      def complement: Bit = ???
    // TODO 1.1.3
    val LStrings: List[String] = List("0001101", "0011001", "0010011", "0111101", "0100011",
    "0110001", "0101111", "0111011", "0110111", "0001011")
    val leftOddList: List[List[Bit]] = Nil // codificări L
    val rightList: List[List[Bit]] = Nil // codificări R
    val leftEvenList: List[List[Bit]] = Nil // codificări  G
  
    // TODO 1.1.4
    extension[A](l: List[A])
      def groupedByEquality: List[List[A]] = ???
  
    // TODO 1.1.5
    def runLength[A](l: List[A]): List[(Int, A)] = ???
  
  case class RatioInt(n: Int, d: Int) extends Ordered[RatioInt] {
    require(d != 0, "Denominator cannot be zero")
    private val gcd = BigInt(n).gcd(BigInt(d)).toInt
    val a = n / gcd // numărător
    val b = d / gcd // numitor

    override def toString: String = s"$a/$b"

    override def equals(obj: Any): Boolean = obj match {
      case that: RatioInt => this.a.abs == that.a.abs &&
        this.b.abs == that.b.abs &&
        this.a.sign * this.b.sign == that.a.sign * that.b.sign
      case _ => false
    }
    //TODO 1.2.1
    def -(other: RatioInt) = ???

    def +(other: RatioInt) = ???

    def *(other: RatioInt) = ???

    def /(other: RatioInt) = ???

    //TODO 1.2.2
    def compare(other: RatioInt): Int = ???
  }

    // TODO 1.3.1
    def scaleToOne[A](l: List[(Int, A)]): List[(RatioInt, A)] = ???

    // TODO 1.3.2
    def scaledRunLength(l: List[(Int, Bit)]): (Bit, List[RatioInt]) = ???
  
    // TODO 1.3.3
    def toParities(s: Str): List[Parity] = ???
  
    // TODO 1.3.4
    val PStrings: List[String] = List("LLLLLL", "LLGLGG", "LLGGLG", "LLGGGL", "LGLLGG",
      "LGGLLG", "LGGGLL", "LGLGLG", "LGLGGL", "LGGLGL")
    val leftParityList: List[List[Parity]] = Nil

    // TODO 1.3.5
    type SRL = (Bit, List[RatioInt])
    val leftOddSRL:  List[SRL] = Nil
    val leftEvenSRL:  List[SRL] = Nil
    val rightSRL:  List[SRL] = Nil

    // TODO 1.4.1
    def distance(l1: SRL, l2: SRL): RatioInt = ???
  
    // TODO 1.4.2
    def bestMatch(SRL_Codes: List[SRL], digitCode: SRL): (RatioInt, Digit) = ???
  
    // TODO 1.4.3
    def bestLeft(digitCode: SRL): (Parity, Digit) = ???
  
    // TODO 1.4.4
    def bestRight(digitCode: SRL): (Parity, Digit) = ???
    
    def chunksOf[A](n: Int)(l: List[A]): List[List[A]] = {  
      def chunkWith[A](f: List[A] => (List[A], List[A]))(l: List[A]): List[List[A]] = {
      l match {
        case Nil => Nil
        case _ =>
          val (h, t) = f(l)
          h :: chunkWith(f)(t)
        }
      }
      chunkWith((l: List[A]) => l.splitAt(n))(l)
      }

    // TODO 1.4.5
    def findLast12Digits(rle:  List[(Int, Bit)]): List[(Parity, Digit)] = ???

    // TODO 1.4.6
    def firstDigit(l: List[(Parity, Digit)]): Option[Digit] = ???

    // TODO 1.4.7
    def checkDigit(l: List[Digit]): Digit = ???
  
    // TODO 1.4.8
    def verifyCode(code: List[(Parity, Digit)]): Option[String] = ???
  
    // TODO 1.4.9
    def solve(rle:  List[(Int, Bit)]): Option[String] = ???
    
    def checkRow(row: List[Pixel]): List[List[(Int, Bit)]] = {
      val rle = runLength(row);

      def condition(sl: List[(Int, Pixel)]): Boolean = {
        if (sl.isEmpty) false
        else if (sl.size < 59) false
        else sl.head._2 == 1 &&
          sl.head._1 == sl.drop(2).head._1 &&
          sl.drop(56).head._1 == sl.drop(58).head._1
      }

      rle.sliding(59, 1)
        .filter(condition)
        .toList
        .map(_.map(pair => (pair._1, pair._2)))
    }
}

```


presentation compiler configuration:
Scala version: 3.8.2-bin-nonbootstrapped
Classpath:
<WORKSPACE>/.bloop/root/bloop-bsp-clients-classes/classes-Metals-6iNsxWtXS0WrcW5GVhw2KA== [exists ], <HOME>/.cache/bloop/semanticdb/com.sourcegraph.semanticdb-javac.0.11.2/semanticdb-javac-0.11.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.8.2/scala3-library_3-3.8.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/com/github/tototoshi/scala-csv_3/1.3.10/scala-csv_3-1.3.10.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/scalameta_3/4.15.2/scalameta_3-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/3.8.2/scala-library-3.8.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/parsers_3/4.15.2/parsers_3-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/trees_2.13/4.15.2/trees_2.13-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/common_2.13/4.15.2/common_2.13-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scalameta/io_2.13/4.15.2/io_2.13-4.15.2.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/com/lihaoyi/sourcecode_2.13/0.4.4/sourcecode_2.13-0.4.4.jar [exists ], <WORKSPACE>/.bloop/root/bloop-bsp-clients-classes/classes-Metals-6iNsxWtXS0WrcW5GVhw2KA==/META-INF/best-effort [missing ]
Options:
-Xsemanticdb -sourceroot <WORKSPACE> -Ywith-best-effort-tasty




#### Error stacktrace:

```
scala.runtime.Scala3RunTime$.assertFailed(Scala3RunTime.scala:10)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:186)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:327)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:327)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:211)
	dotty.tools.dotc.ast.Positioned.check$1$$anonfun$3(Positioned.scala:216)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	scala.collection.immutable.List.foreach(List.scala:327)
	dotty.tools.dotc.ast.Positioned.check$1(Positioned.scala:216)
	dotty.tools.dotc.ast.Positioned.checkPos(Positioned.scala:237)
	dotty.tools.dotc.parsing.Parser.parse$$anonfun$1(ParserPhase.scala:39)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:15)
	scala.runtime.function.JProcedure1.apply(JProcedure1.java:10)
	dotty.tools.dotc.core.Phases$Phase.monitor(Phases.scala:533)
	dotty.tools.dotc.parsing.Parser.parse(ParserPhase.scala:40)
	dotty.tools.dotc.parsing.Parser.$anonfun$2(ParserPhase.scala:52)
	scala.collection.Iterator$$anon$6.hasNext(Iterator.scala:495)
	scala.collection.Iterator$$anon$9.hasNext(Iterator.scala:599)
	scala.collection.immutable.List.prependedAll(List.scala:156)
	scala.collection.immutable.List$.from(List.scala:682)
	scala.collection.immutable.List$.from(List.scala:682)
	scala.collection.IterableOps$WithFilter.map(Iterable.scala:911)
	dotty.tools.dotc.parsing.Parser.runOn(ParserPhase.scala:51)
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

java.lang.AssertionError: assertion failed: position error, parent span does not contain child span
parent      =  extends Conversion[Char, Bit] {
  def apply(x: Char): Bit =
    x match
      {
        case _ =>
          <empty>
      }
} # -1,
parent span = <185..333>,
child       = def apply(x: Char): Bit =
  x match
    {
      case _ =>
        <empty>
    } # -1,
child span  = [219..223..357]