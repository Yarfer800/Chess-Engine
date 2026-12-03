package chessengine
package enums



enum Figure(val index: Int):
  case Pawn   extends Figure(0)
  case Knight extends Figure(1)
  case Bishop extends Figure(2)
  case Rook   extends Figure(3)
  case Queen  extends Figure(4)
  case King   extends Figure(5)

case class PieceValues(values: Array[Int]):
  def apply(fig: Figure): Int = values(fig.index)

object PieceValues:
  val default: PieceValues = PieceValues(Array(100, 280, 320, 479, 929, 60000))


case class PieceWeights(
  pawn: Int,
  knight: Int,
  bishop: Int,
  rook: Int,
  queen: Int,
  king: Int
) derives ReadWriter
