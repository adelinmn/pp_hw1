error id: file://<WORKSPACE>/misc.worksheet.sc:complement.
file://<WORKSPACE>/misc.worksheet.sc
empty definition using pc, found symbol in pc: complement.
empty definition using semanticdb

found definition using fallback; symbol complement
offset: 1193
uri: file://<WORKSPACE>/misc.worksheet.sc
text:
```scala
extension[A](l: List[A])
    def groupedByEquality: List[List[A]] = {
        def loop(l: List[A], acc: List[List[A]]): List[List[A]] = l match{
            case Nil => acc.reverse
            case h :: t => {
                val (same, rest) = t.span(_ == h)
                loop(rest, (h::same)::acc)
            }
        }
        loop(l, Nil)
    }

val l = List(1, 1, 1, 2, 2, 2, 3, 4, 4, 1, 1, 1)
l.groupedByEquality

    given char2Bit: Conversion[Char, Bit] with 
      def apply(x: Char): Bit = x match {
        case '0' => Zero
        case '1' => One
      }
    given int2Bit: Conversion[Int, Bit] with
      def apply(s: Int): Bit = s match {
        case 0 => Zero
        case 1 => One
      }

    // TODO 1.1.2
    extension(c:Bit)
      def complement: Bit = c match {
        case Zero => One
        case One => Zero
      }
    // TODO 1.1.3
    val LStrings: List[String] = List("0001101", "0011001", "0010011", "0111101", "0100011",
    "0110001", "0101111", "0111011", "0110111", "0001011")
    val leftOddList: List[List[Bit]] = LStrings
    .map(_.toList.map(x => char2Bit(x)));// codificări L
    val rightList: List[List[Bit]] = leftOddList
    .map(_.map(_.compl@@ement)) // codificări R
    val leftEvenList: List[List[Bit]] = leftEvenList
    .map(_.reverse) // codificări  G
```


#### Short summary: 

empty definition using pc, found symbol in pc: complement.