

object BitBoard {
  def set(bb: Long, sq: Int): Long = bb | (1L << sq)
  def clear(bb: Long, sq: Int): Long = bb & (1L << sq)
  def toggle(bb: Long, sq: Int): Long = bb ^ (1L << sq)
  def isSet(bb: Long, sq: Int): Boolean = (bb & (1L << sq)) != 0
  def popCount(bb: Long): Int = java.lang.Long.bitCount(bb)
}
