// Programação (PG) — Aula 16: Funções sobre listas
// Demonstra: procurar a posição (indexOf, indexOfFirst) e o elemento (firstOrNull, find, maxOrNull, minOrNull);
//            o ?: para dar um valor quando não há resultado; a nossa myMaxOrNull e a tabela de estado dela.
// Correr:  kotlinc procurar.kt   e depois   kotlin ProcurarKt

/** O maior elemento, ou null se a lista estiver vazia (como a maxOrNull da biblioteca). */
fun List<Int>.myMaxOrNull(): Int? {
	if (size == 0) return null    // lista vazia: não há maior
	var max = this[0]
	for (e in this)
		if (e > max) max = e
	return max
}

fun main(){
	val grades = listOf(12, 7, 15, 9, 18)

	// A posição: -1 quando não existe
	println(grades.indexOf(15))               // 2
	println(grades.indexOf(20))               // -1
	println(grades.indexOfFirst { it < 10 })  // 1 (a posição da primeira negativa)

	// O elemento: null quando não existe
	println(grades.firstOrNull { it > 13 })   // 15
	println(grades.firstOrNull { it > 18 })   // null
	println(grades.find { it > 13 })          // 15 (o mesmo que firstOrNull)
	println(grades.maxOrNull())               // 18
	println(grades.minOrNull())               // 7
	println(listOf<Int>().maxOrNull())        // null
	println(grades.myMaxOrNull())             // 18
	println(listOf<Int>().myMaxOrNull())      // null

	// Com ?: o resultado deixa de ser anulável
	val best: Int = grades.maxOrNull() ?: 0
	println(best)                             // 18

	// Tabela de estado da myMaxOrNull
	var max = grades[0]
	for (e in grades) {
		print("e=$e e>max=${e > max} ")
		if (e > max) max = e
		println("max=$max")
	}

	// As versões sem OrNull terminam o programa quando não há resultado:
	// println(grades.first { it > 18 })      // termina com NoSuchElementException: Collection contains no element matching the predicate.
	// println(listOf<Int>().first())         // termina com NoSuchElementException: List is empty.
	// println(listOf<Int>().max())           // termina com NoSuchElementException
}
