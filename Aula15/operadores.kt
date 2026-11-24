// Programação (PG) — Aula 15: Sobrecarga de operadores (texto de apoio, 7.2.2)
// Demonstra: a + b é a chamada a.plus(b); definir +, - e * para um tipo nosso com operator fun;
//            operandos de tipos diferentes; as prioridades dos operadores; um operador com um when
//            sobre um enumerado; o + e o += num var.
// Correr:  kotlinc operadores.kt   e depois   kotlin OperadoresKt

data class Point(val x: Int, val y: Int)

// No ecrã (e na CanvasLib), o y cresce para baixo: UP tem dy = -1.
enum class Dir(val dx: Int, val dy: Int) {
	UP(0, -1), RIGHT(1, 0), DOWN(0, 1), LEFT(-1, 0)
}

// As teclas que movem um ponto, uma casa de cada vez.
enum class Key { W, A, S, D }

// Na Aula 10: fun Point.add(p: Point) = Point(x + p.x, y + p.y), chamada com p1.add(p2).
// Com operator e o nome plus, passa a escrever-se p1 + p2.
operator fun Point.plus(p: Point) = Point(x + p.x, y + p.y)
operator fun Point.minus(p: Point) = Point(x - p.x, y - p.y)

// Sem operator, o p1 + p2 do main não compila:
// fun Point.plus(p: Point) = Point(x + p.x, y + p.y)
// O nome tem de ser o do operador (plus, minus, times, div, rem); com outro nome não compila:
// operator fun Point.add(p: Point) = Point(x + p.x, y + p.y)

// Tipos diferentes dos dois lados: o da esquerda é o recetor (this), o da direita é o parâmetro.
operator fun Point.times(n: Int) = Point(x * n, y * n)          // Point * Int
operator fun Int.times(p: Point) = p * this                      // Int * Point (usa o de cima)
operator fun Point.plus(d: Dir) = Point(x + d.dx, y + d.dy)      // Point + Dir: o move da Aula 15

// Um operador com um when sobre um enumerado: um ramo para cada valor, sem else.
operator fun Point.plus(k: Key): Point = when (k) {
	Key.W -> copy(y = y - 1)
	Key.A -> copy(x = x - 1)
	Key.S -> copy(y = y + 1)
	Key.D -> copy(x = x + 1)
}

fun main(){
	// 1. O + que já conhecem é uma chamada de função
	println(3 + 4)                          // 7
	println(3.plus(4))                      // 7
	println("PG" + "!")                     // PG!
	println("PG".plus("!"))                 // PG!
	println(listOf(1, 2) + 3)               // [1, 2, 3]
	println(listOf(1, 2).plus(3))           // [1, 2, 3]

	// 2. Os nossos operadores
	val p1 = Point(20, 15)
	val p2 = Point(15, 10)
	println(p1 + p2)                        // Point(x=35, y=25)
	println(p1.plus(p2))                    // Point(x=35, y=25)
	println(p1 - p2)                        // Point(x=5, y=5)
	println(p1)                             // Point(x=20, y=15): o + devolve um ponto novo
	println(p1 + p2 == Point(35, 25))       // true: o == já vem da data class

	// 3. Tipos diferentes e prioridades
	println(p2 * 2)                         // Point(x=30, y=20)
	println(3 * p1)                         // Point(x=60, y=45)
	println(p1 + p2 * 2)                    // Point(x=50, y=35): o * antes do +, como nos números
	println(Point(3, 10) + Dir.RIGHT)       // Point(x=4, y=10)
	println(Point(3, 10) + Dir.UP)          // Point(x=3, y=9)

	// 4. O operador com when
	println(Point(0, 0) + Key.D)                    // Point(x=1, y=0)
	println(Point(0, 0) + Key.D + Key.D + Key.S)    // Point(x=2, y=1): da esquerda para a direita

	// 5. Num var: p = p + ..., e o += que faz o mesmo
	var p = Point(0, 0)
	p = p + Dir.RIGHT
	p += Dir.DOWN                           // o mesmo que p = p + Dir.DOWN
	println(p)                              // Point(x=1, y=1)
	// val q = Point(0, 0)
	// q += Dir.RIGHT                       // não compila: um val não pode mudar
}
