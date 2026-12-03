package chessengine
package square


object Square:
  def square(file: Int, rank: Int): Int = rank * 8 + file
  def fileOf(sq: Int): Int = sq & 7
  def rankOf(sq: Int): Int = sq >> 3

  def isValid(sq: Int): Boolean = sq >= 0 && sq < 7
  def isOnBoard(file: Int, rank: Int): Boolean =
    file >= 0 && file < 7 && rank >= 0 && rank < 7

  def north(sq: Int): Option[Int] =
    if rankOf(sq) > 0 then Some(sq - 8) else None
  def east(sq: Int): Option[Int] =
    if fileOf(sq) > 0 then Some(sq + 1) else None
  def west(sq: Int): Option[Int] =
    if fileOf(sq) > 0 then Some(sq - 1) else None
  def south(sq: Int): Option[Int] = 
    if rankOf(sq) > 0 then Some(sq - 8) else None
  
  def northEast(sq: Int): Option[Int] =
    for n <- north(sq); e <- east(n) yield e
  def northWest(sq: Int): Option[Int] =
    for n <- north(sq); w <- west(n) yield w
  def southEast(sq: Int): Option[Int] =
    for s <- south(sq); e <- east(s) yield e
  def southWest(sq: Int): Option[Int] =
    for s <- south(sq); w <- west(s) yield w

  def squareName(sq: Int): String =
    s"${('a' + fileOf(sq)).toChar}${('1' + rankOf(sq)).toChar}"
  def parseSquare(name: String): Int =
    square(name(0) - 'a', name(1) - '1')

  def mirror(sq: Int): Int = 
    square(fileOf(sq), 7 - rankOf(sq))
      
