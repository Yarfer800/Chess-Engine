import chessengine.square.Square.*

class SquareSpec extends munit.FunSuite {

  test("square/fileOf/rankOf round-trip") {
    for sq <- 0 until 64 do
      assertEquals(square(fileOf(sq), rankOf(sq)), sq)
  }

  test("a1 = 0, h8 = 63") {
    assertEquals(parseSquare("a1"), 0)
    assertEquals(parseSquare("h8"), 63)
  }

  test("squareName/parseSquare round-trip") {
    for sq <- 0 until 64 do
      assertEquals(parseSquare(squareName(sq)), sq)
  }

  test("north/south/east/west boundaries") {
    assertEquals(north(parseSquare("e4")), Some(parseSquare("e5")))
    assertEquals(north(parseSquare("e8")), None)
    assertEquals(east(parseSquare("h1")), None)
    assertEquals(west(parseSquare("a1")), None)
    assertEquals(south(parseSquare("a1")), None)
  }
}
