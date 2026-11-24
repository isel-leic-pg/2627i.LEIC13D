// O herói animado (a personagem e o passo da animação em que está) e o seu desenho.

import pt.isel.canvas.*

const val ANIM_PERIOD = 200   // milissegundos entre dois passos da animação

/**
 * Os passos da animação. frame é a coluna do hero.png com a imagem desse passo;
 * back é quantos quartos de célula o desenho fica atrás da célula de destino.
 */
enum class Anim(val frame: Int, val back: Int) {
	STAY(1, 0),     // parado
	START(2, 3),    // acabou de sair da célula anterior
	MIDDLE(1, 2),   // a meio do caminho
	FINISH(0, 1)    // quase a chegar
}

/** O herói: a personagem (já com a célula de destino) e o passo da animação. */
data class Hero(val actor: Actor, val anim: Anim)

/** O herói no início: parado ao centro da grelha, virado para baixo. */
fun startHero() = Hero(Actor(Cell(ROWS / 2, COLS / 2), Dir.DOWN), Anim.STAY)

/**
 * O herói depois de se premir a seta da direção dir. Se já estiver a andar, não muda nada.
 * Se estiver parado, vira-se para dir e, se a célula seguinte estiver na grelha, começa a andar para lá.
 */
fun Hero.startAnim(dir: Dir): Hero {
	if (anim != Anim.STAY) return this
	val a = actor.moveTo(dir)
	return if (a.pos != actor.pos) Hero(a, Anim.START) else Hero(a, Anim.STAY)
}

/** O passo seguinte da animação: STAY fica em STAY e FINISH volta a STAY. */
fun Anim.next() = when (this) {
	Anim.STAY -> Anim.STAY
	Anim.START -> Anim.MIDDLE
	Anim.MIDDLE -> Anim.FINISH
	Anim.FINISH -> Anim.STAY
}

/** O herói no passo seguinte da animação. */
fun Hero.nextAnim() = copy(anim = anim.next())

/**
 * Desenha o herói com a imagem do passo da animação e da direção. Enquanto anda,
 * fica back quartos de célula atrás da célula de destino, do lado de onde veio.
 */
fun Canvas.drawHero(h: Hero) {
	val behind = h.anim.back * CELL_SIDE / 4
	val dir = h.actor.dir
	val x = h.actor.pos.col * CELL_SIDE - behind * dir.dCol
	val y = h.actor.pos.row * CELL_SIDE - behind * dir.dRow
	drawImage(spriteOf(h.anim.frame, dir.ordinal), x, y, CELL_SIDE, CELL_SIDE)
}
