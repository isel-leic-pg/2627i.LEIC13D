// Etapa 1: a grelha e o herói ao centro, desenhado com uma parte do hero.png. Usa o Grid.kt.

import pt.isel.canvas.*

fun main(){
	onStart {
		val arena = Canvas(GRID_WIDTH, GRID_HEIGHT, BLACK)
		arena.drawGrid()
		val x = COLS / 2 * CELL_SIDE
		val y = ROWS / 2 * CELL_SIDE
		// A parte do hero.png com x = 48 e y = 0 (coluna 1, linha 0), com 48 x 48, desenhada com CELL_SIDE x CELL_SIDE.
		arena.drawImage("hero|48,0,48,48", x, y, CELL_SIDE, CELL_SIDE)
	}
	onFinish { }
}
