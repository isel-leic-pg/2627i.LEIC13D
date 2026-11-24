// As posições na grelha e as quatro direções em que o herói se pode mover.

import pt.isel.canvas.*

/** Uma posição na grelha: a linha e a coluna, contadas a partir de 0. */
data class Cell(val row: Int, val col: Int)

/**
 * As quatro direções. Cada uma sabe quanto muda a linha e a coluna e qual é a sua seta no teclado.
 * A ordem é a das linhas do hero.png (baixo, esquerda, direita, cima): o ordinal de cada direção
 * é a linha do hero.png onde estão as suas imagens.
 */
enum class Dir(val dRow: Int, val dCol: Int, val keyCode: Int) {
	DOWN(1, 0, DOWN_CODE),
	LEFT(0, -1, LEFT_CODE),
	RIGHT(0, 1, RIGHT_CODE),
	UP(-1, 0, UP_CODE)
}

/** A direção da seta com o código code, ou null se code não for o de uma seta. */
fun dirOf(code: Int): Dir? {
	for (d in Dir.entries)
		if (d.keyCode == code) return d
	return null
}

/** A célula vizinha na direção dir, ou a própria célula se a vizinha ficasse fora da grelha. */
fun Cell.moveTo(dir: Dir): Cell {
	val r = row + dir.dRow
	val c = col + dir.dCol
	return if (r in 0..<ROWS && c in 0..<COLS) Cell(r, c) else this
}
