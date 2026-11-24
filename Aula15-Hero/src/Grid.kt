// A grelha onde o herói anda: as suas dimensões e o desenho das linhas.

import pt.isel.canvas.*

const val CELL_SIDE = 64                   // lado de cada célula, em píxeis
const val ROWS = 6                         // número de linhas da grelha
const val COLS = 8                         // número de colunas da grelha
const val GRID_WIDTH = COLS * CELL_SIDE    // largura da grelha, em píxeis
const val GRID_HEIGHT = ROWS * CELL_SIDE   // altura da grelha, em píxeis

/** Desenha as linhas da grelha, a amarelo. */
fun Canvas.drawGrid() {
	for (y in 0..GRID_HEIGHT step CELL_SIDE)
		drawLine(0, y, GRID_WIDTH, y, YELLOW)
	for (x in 0..GRID_WIDTH step CELL_SIDE)
		drawLine(x, 0, x, GRID_HEIGHT, YELLOW)
}
