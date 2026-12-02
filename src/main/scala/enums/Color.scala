package chessengine
package enums

enum Color:
  case White, Black

  def flip: Color = this match
    case White => Black
    case Black => White
  
  
