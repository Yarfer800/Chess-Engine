package chessengine
package enums

enum Figure(val pieceValue: Int):
  // Enum of figures and piece values
  case King extends Figure(20000)
  case Rook extends  Figure(500)
  case Queen extends Figure(900)
  case Bishop extends Figure(330)
  case Knight extends Figure(320)
  case Pawn extends Figure(100)


