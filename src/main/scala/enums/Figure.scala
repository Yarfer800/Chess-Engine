package chessengine
package enums

enum Figure(val pieceValue: Int):
  // Enum of figures and piece values
  case King extends Figure(60000)
  case Rook extends  Figure(479)
  case Queen extends Figure(929)
  case Bishop extends Figure(320)
  case Knight extends Figure(280)
  case Pawn extends Figure(100)


