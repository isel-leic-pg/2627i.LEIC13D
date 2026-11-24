// O estado do programa da etapa 5 (o herói e os passos que já deu) e o seu desenho, com o texto da contagem.

import pt.isel.canvas.*

const val BAR_HEIGHT = 40             // altura da faixa por baixo da grelha, onde fica o texto
const val TEXT_X = 10                 // x do início do texto
const val TEXT_Y = GRID_HEIGHT + 30   // y da linha de base do texto (onde assenta o fundo das letras)
const val FONT_SIZE = 24              // tamanho das letras

/** O estado do programa: o herói e o número de passos que já deu. */
data class Game(val hero: Hero, val moves: Int)

/** O jogo depois de se premir a seta da direção dir: só conta um passo se o herói começou a andar. */
fun Game.press(dir: Dir): Game {
	val h = hero.startAnim(dir)
	return if (hero.anim == Anim.STAY && h.anim == Anim.START) Game(h, moves + 1) else copy(hero = h)
}

/** O jogo no passo seguinte da animação. */
fun Game.tick() = copy(hero = hero.nextAnim())

/** Desenha a grelha, o herói e, na faixa de baixo, o número de passos. */
fun Canvas.drawGame(g: Game) {
	erase()
	drawGrid()
	drawHero(g.hero)
	drawText(TEXT_X, TEXT_Y, "Passos: ${g.moves}", WHITE, FONT_SIZE)
}
