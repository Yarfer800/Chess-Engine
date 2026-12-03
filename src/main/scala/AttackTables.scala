package chessengine
package attack_tables

import chessengine.square.Square

object AttackTables:
  val knight: Array[Long] = Array.tabulate(64) { sq =>
    val f = Square.fileOf(sq); val r = Square.rankOf(sq)
    val deltas = List((1,2),(2,1),(2,-1),(1,-2),(-1,-2),(-2,-1),(-2,1),(-1,2))
    deltas.foldLeft(0L) { case (bb, (df, dr)) =>
      val nf = f + df; val nr = r + dr
      if Square.isOnBoard(nf, nr) then bb | (1L << Square.square(nf, nr)) else bb
    }
  }

  val king: Array[Long] = Array.tabulate(64) { sq =>
    List(Square.north(sq), Square.south(sq), Square.east(sq), Square.west(sq),
         Square.northEast(sq), Square.northWest(sq),
         Square.southEast(sq), Square.southWest(sq))
      .flatten.foldLeft(0L)((bb, t) => bb | (1L << t))
  }

  val pawnWhite: Array[Long] = Array.tabulate(64) { sq =>
    List(Square.northEast(sq), Square.northWest(sq))
      .flatten.foldLeft(0L)((bb, t) => bb | (1L << t))
  }

  val pawnBlack: Array[Long] = Array.tabulate(64) { sq =>
    List(Square.southEast(sq), Square.southWest(sq))
      .flatten.foldLeft(0L)((bb, t) => bb | (1L << t))
  }
