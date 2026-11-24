// Os testes das regras do elevador. Correm sem o main: só chamam as funções e comparam os resultados.

import kotlin.test.Test
import kotlin.test.assertEquals

class ElevatorTest {
	@Test
	fun stepGoesUp() {
		val e = Elevator(3, 6)
		assertEquals(Elevator(4, 6), e.step())
	}

	@Test
	fun stepStaysWhenStopped() {
		val e = Elevator(5, 5)
		assertEquals(e, e.step())
	}

	@Test
	fun callAcceptsBottomFloor() {
		val e = Elevator(4, 4)
		assertEquals(Elevator(4, BOTTOM), e.call(BOTTOM))
	}

	@Test
	fun callAcceptsTopFloor() {
		val e = Elevator(2, 2)
		assertEquals(Elevator(2, TOP), e.call(TOP))
	}

	@Test
	fun callIgnoresFloorAboveTop() {
		val e = Elevator(2, 2)
		assertEquals(e, e.call(TOP + 1))
	}

	// Exercício 6: escrever aqui os testes que faltam.

	// Exercício 7: os testes do trip, já escritos. Falham até o trip estar feito.

	@Test
	fun tripWithoutCalls() {
		assertEquals(0, Elevator(0, 0).trip(listOf()))
	}

	@Test
	fun tripUpAndDown() {
		assertEquals(3 + 2, Elevator(0, 0).trip(listOf(3, 1)))
	}

	@Test
	fun tripIgnoresFloorsThatDoNotExist() {
		assertEquals(3 + 2, Elevator(0, 0).trip(listOf(3, 9, -1, 1)))
	}

	@Test
	fun tripStartsWhereTheElevatorIs() {
		assertEquals(0 + 5, Elevator(5, 5).trip(listOf(5, 0)))
	}
}
