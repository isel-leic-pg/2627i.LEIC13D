// Etapa 5: a etapa 4 com a contagem dos passos, escrita com drawText por baixo da grelha. Usa o Game.kt.

import pt.isel.canvas.*

fun main(){
	onStart {
		val arena = Canvas(GRID_WIDTH, GRID_HEIGHT + BAR_HEIGHT, BLUE)
		var game = Game(startHero(), 0)   // o único var
		arena.drawGame(game)
		arena.onKeyPressed { k ->
			val dir = dirOf(k.code)
			if (dir != null) {
				game = game.press(dir)
				arena.drawGame(game)
			}
		}
		arena.onTimeProgress(ANIM_PERIOD) {
			game = game.tick()
			arena.drawGame(game)
		}
	}
	onFinish { }
}
