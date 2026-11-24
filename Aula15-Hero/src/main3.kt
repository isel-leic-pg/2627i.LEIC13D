// Etapa 3: o herói é uma personagem com célula e direção, e a imagem muda com a direção. Usa o Actor.kt.

import pt.isel.canvas.*

fun main(){
	onStart {
		val arena = Canvas(GRID_WIDTH, GRID_HEIGHT, BLACK)
		var actor = Actor(Cell(ROWS / 2, COLS / 2), Dir.DOWN)   // o único var
		arena.drawArena(actor)
		arena.onKeyPressed { k ->
			val dir = dirOf(k.code)
			if (dir != null) {
				actor = actor.moveTo(dir)
				arena.drawArena(actor)
			}
		}
	}
	onFinish { }
}

// Desenha a grelha e a personagem.
private fun Canvas.drawArena(a: Actor) {
	erase()
	drawGrid()
	drawActor(a)
}
