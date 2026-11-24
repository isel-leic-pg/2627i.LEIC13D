// Etapa 2: o herói numa célula, que muda de célula com as setas sem sair da grelha. Usa o Cell.kt.

import pt.isel.canvas.*

fun main(){
	onStart {
		val arena = Canvas(GRID_WIDTH, GRID_HEIGHT, BLACK)
		var pos = Cell(ROWS / 2, COLS / 2)   // o único var
		arena.drawArena(pos)
		arena.onKeyPressed { k ->
			val dir = dirOf(k.code)
			if (dir != null) {
				pos = pos.moveTo(dir)
				arena.drawArena(pos)
			}
		}
	}
	onFinish { }
}

// Desenha a grelha e o herói na célula pos, sempre com a mesma imagem (a da etapa 1).
private fun Canvas.drawArena(pos: Cell) {
	erase()
	drawGrid()
	drawImage("hero|48,0,48,48", pos.col * CELL_SIDE, pos.row * CELL_SIDE, CELL_SIDE, CELL_SIDE)
}
