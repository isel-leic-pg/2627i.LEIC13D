// Etapa 4: o herói anda de célula em célula com uma animação de 3 imagens, a cada ANIM_PERIOD ms. Usa o Hero.kt.

import pt.isel.canvas.*

fun main(){
	onStart {
		val arena = Canvas(GRID_WIDTH, GRID_HEIGHT, BLUE)
		var hero = startHero()   // o único var
		arena.drawArena(hero)
		arena.onKeyPressed { k ->
			val dir = dirOf(k.code)
			if (dir != null) {
				hero = hero.startAnim(dir)
				arena.drawArena(hero)
			}
		}
		arena.onTimeProgress(ANIM_PERIOD) {
			hero = hero.nextAnim()
			arena.drawArena(hero)
		}
	}
	onFinish { }
}

// Desenha a grelha e o herói.
private fun Canvas.drawArena(h: Hero) {
	erase()
	drawGrid()
	drawHero(h)
}
