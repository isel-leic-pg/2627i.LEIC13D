// Os testes das regras do herói: as setas, o movimento na grelha, a parte do hero.png, a animação e a contagem.

import pt.isel.canvas.*
import kotlin.test.Test
import kotlin.test.assertEquals

class HeroTest {
	@Test
	fun dirOfArrow() {
		assertEquals(Dir.LEFT, dirOf(LEFT_CODE))
	}

	@Test
	fun dirOfOtherKey() {
		assertEquals(null, dirOf(ESCAPE_CODE))
	}

	@Test
	fun moveInsideGrid() {
		assertEquals(Cell(2, 4), Cell(2, 3).moveTo(Dir.RIGHT))
	}

	@Test
	fun moveStopsAtBorder() {
		assertEquals(Cell(0, 5), Cell(0, 5).moveTo(Dir.UP))
	}

	@Test
	fun actorTurnsAtBorder() {
		val a = Actor(Cell(0, 5), Dir.DOWN)
		assertEquals(Actor(Cell(0, 5), Dir.UP), a.moveTo(Dir.UP))
	}

	@Test
	fun spriteOfStandingLeft() {
		assertEquals("hero|48,48,48,48", spriteOf(STANDING, Dir.LEFT.ordinal))
	}

	@Test
	fun spriteOfStartUp() {
		assertEquals("hero|96,144,48,48", spriteOf(Anim.START.frame, Dir.UP.ordinal))
	}

	@Test
	fun startWhenStopped() {
		val h = Hero(Actor(Cell(2, 3), Dir.DOWN), Anim.STAY)
		assertEquals(Hero(Actor(Cell(2, 2), Dir.LEFT), Anim.START), h.startAnim(Dir.LEFT))
	}

	@Test
	fun keyIgnoredWhileMoving() {
		val h = Hero(Actor(Cell(2, 2), Dir.LEFT), Anim.MIDDLE)
		assertEquals(h, h.startAnim(Dir.UP))
	}

	@Test
	fun animationEndsStopped() {
		val h = Hero(Actor(Cell(2, 2), Dir.LEFT), Anim.START)
		assertEquals(Anim.STAY, h.nextAnim().nextAnim().nextAnim().anim)
	}

	@Test
	fun pressCountsOnlyRealMoves() {
		val g = Game(Hero(Actor(Cell(0, 5), Dir.DOWN), Anim.STAY), 7)
		assertEquals(7, g.press(Dir.UP).moves)     // na borda: só se vira
		assertEquals(8, g.press(Dir.LEFT).moves)   // começa a andar
	}
}
