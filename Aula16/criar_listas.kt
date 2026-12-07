// Programação (PG) — Aula 16: Funções sobre listas
// Demonstra: criar uma lista com List(n) { } e com map sobre um intervalo; a nossa makeList;
//            outras funções úteis: reversed, joinToString, take e drop (não mudam a lista original).
// Correr:  kotlinc criar_listas.kt   e depois   kotlin Criar_listasKt

/** Como List(n) { }: uma lista com n elementos, em que o elemento da posição i é init(i). */
fun makeList(n: Int, init: (Int) -> Int): List<Int> {
	var result = listOf<Int>()
	for (i in 0..<n) result = result + init(i)
	return result
}

fun main(){
	// A lambda recebe a posição (it) e devolve o elemento dessa posição
	println(List(5) { it * it })              // [0, 1, 4, 9, 16]
	println(List(5) { 'A' + it })             // [A, B, C, D, E]
	println(List(3) { "?" })                  // [?, ?, ?]
	println(List(4) { (1..6).random() })      // aleatório, por exemplo [5, 2, 6, 2]
	println((0..<5).map { it * it })          // [0, 1, 4, 9, 16]
	println(makeList(5) { it * it })          // [0, 1, 4, 9, 16]

	val grades = listOf(12, 7, 15, 9, 18)
	val names = listOf("Ana", "Rui", "Eva", "Tomás")
	println(grades.reversed())                // [18, 9, 15, 7, 12]
	println("Kotlin".reversed())              // niltoK
	println(names.joinToString(", "))         // Ana, Rui, Eva, Tomás
	println(names.joinToString(" | "))        // Ana | Rui | Eva | Tomás
	println(names.joinToString())             // Ana, Rui, Eva, Tomás (por omissão, ", ")
	println(grades.take(2))                   // [12, 7]
	println(grades.drop(2))                   // [15, 9, 18]
	println(grades)                           // [12, 7, 15, 9, 18] (não mudou)
}
