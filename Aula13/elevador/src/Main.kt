// Programação (PG) — Aula 13: Organização de código e testes  (exercícios)
// O elevador de um prédio com os andares 0 a 8. Para já, está tudo neste ficheiro.
// Os exercícios estão no README.md do projeto.

const val BOTTOM = 0    // o andar mais baixo
const val TOP = 8       // o andar mais alto

data class Elevator(val floor: Int, val target: Int)

fun Elevator.up() = copy(floor = floor + 1)
fun Elevator.down() = copy(floor = floor - 1)

fun Elevator.isStopped() = floor == target

fun Elevator.call(to: Int): Elevator =
	if (isStopped() && to in BOTTOM..<TOP) copy(target = to) else this

fun Elevator.step(): Elevator = when {
	floor < target -> up()
	floor > target -> down()
	else -> this
}

fun Elevator.trip(calls: List<Int>): Int = TODO()

fun Elevator.text() =
	if (isStopped()) "parado no andar $floor" else "no andar $floor, a caminho do $target"

fun main(){
	var elevator = Elevator(BOTTOM, BOTTOM)
	println(elevator.text())
	for (to in listOf(3, 9, 8, 1)) {
		println("chamada para o andar $to")
		elevator = elevator.call(to)
		while (!elevator.isStopped()) {
			elevator = elevator.step()
			println(elevator.text())
		}
	}
}
