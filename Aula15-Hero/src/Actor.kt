// Uma personagem na grelha (onde está e para onde está virada) e o seu desenho com uma parte do hero.png.

import pt.isel.canvas.*

const val SPRITE_SIDE = 48   // lado de cada imagem dentro do hero.png, em píxeis
const val STANDING = 1       // coluna do hero.png com a imagem da personagem parada

/** Uma personagem: a célula onde está e a direção para onde está virada. */
data class Actor(val pos: Cell, val dir: Dir)

/** A personagem virada para dir e, se a célula seguinte estiver na grelha, já nessa célula. */
fun Actor.moveTo(dir: Dir) = Actor(pos.moveTo(dir), dir)

/**
 * O nome da parte do hero.png que está na coluna col e na linha row (contadas a partir de 0):
 * "hero|x,y,largura,altura", com x, y, a largura e a altura em píxeis, dentro do ficheiro.
 */
fun spriteOf(col: Int, row: Int) =
	"hero|${col * SPRITE_SIDE},${row * SPRITE_SIDE},$SPRITE_SIDE,$SPRITE_SIDE"

/** Desenha a personagem parada, a ocupar a sua célula, com a imagem da sua direção. */
fun Canvas.drawActor(a: Actor) {
	drawImage(spriteOf(STANDING, a.dir.ordinal), a.pos.col * CELL_SIDE, a.pos.row * CELL_SIDE, CELL_SIDE, CELL_SIDE)
}
