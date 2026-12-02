package chessengine
package bitboard

object BitBoard {
  def set(bb: Long, sq: Int): Long = bb | (1L << sq)
  def clear(bb: Long, sq: Int): Long = bb & ~(1L << sq)
  def toggle(bb: Long, sq: Int): Long = bb ^ (1L << sq)
  def isSet(bb: Long, sq: Int): Boolean = (bb & (1L << sq)) != 0
  def popCount(bb: Long): Int = java.lang.Long.bitCount(bb)
  def lsb(bb: Long): Int = java.lang.Long.numberOfTrailingZeros(bb)
  def isEmpty(bb: Long): Boolean = bb == 0L
  def nonEmpty(bb: Long): Boolean = bb != 0L
  def pretty(bb: Long): String =
    val sb = new StringBuilder
    for rank <- 7 to 0 by -1 do
      for file <- 0 to 7 do
        val sq = rank * 8 + file
        sb.append(if isSet(bb, sq) then '1' else '.')
        sb.append(' ')
      sb.append('\n')
    sb.toString
  def fromSquares(sqs: Int*): Long =
    sqs.foldLeft(0L)((bb, sq) => set(bb, sq))
  def popLsb(bb: Long): Long = bb & (bb - 1)
}
