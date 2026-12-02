import chessengine.bitboard.BitBoard

class BitBoardSpec extends munit.FunSuite {
  test("Test bitboard set 1 bit") {
    val want: Long = 1L << 1
    val got: Long = BitBoard.set(0L, 1)
    assertEquals(want, got)
  }
  test("Test bitboard set 0 bit") {
    val want: Long = 1L << 0
    val got: Long = BitBoard.set(0L, 0)
    assertEquals(want, got)
  }
  test("Test bitboard clear") {
    val want: Long = 0L
    val got: Long = BitBoard.clear(1L, 0)
    assertEquals(want, got)
  }
  test("set on non-empty bitboard keeps existing bits") {
    val bb = 1L << 2
    val actual = BitBoard.set(bb, 4)
    assertEquals(actual, (1L << 2) | (1L << 4))
  }

  test("set the highest bit (63)") {
    assertEquals(BitBoard.set(0L, 63), 1L << 63)
  }

  test("clear keeps other bits") {
    val bb = (1L << 0) | (1L << 1) | (1L << 2)
    val actual = BitBoard.clear(bb, 1)
    assertEquals(actual, (1L << 0) | (1L << 2))
  }

  test("clear a bit that is not set does nothing") {
    val bb = 1L << 3
    assertEquals(BitBoard.clear(bb, 5), bb)
  }

  test("clear on empty bitboard") {
    assertEquals(BitBoard.clear(0L, 5), 0L)
  }

  test("clear the highest bit (63)") {
    assertEquals(BitBoard.clear(1L << 63, 63), 0L)
  }
  test("Test bitboard isSet") {
    assertEquals(true, BitBoard.isSet(1L, 0))
  }
}
