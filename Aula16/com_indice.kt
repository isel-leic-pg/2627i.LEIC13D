// Programação (PG) — Aula 16: Funções sobre listas
// Demonstra: funções que recebem também a posição (forEachIndexed, mapIndexed, filterIndexed);
//            o mesmo com um for sobre indices; as nossas myMapIndexed e myFilterIndexed.
// Correr:  kotlinc com_indice.kt   e depois   kotlin Com_indiceKt

/** Como a mapIndexed: a lambda recebe a posição e o elemento. */
fun List<String>.myMapIndexed(transform: (Int, String) -> String): List<String> {
	var result = listOf<String>()
	for (i in indices)
		result = result + transform(i, this[i])
	return result
}

/** Como a filterIndexed: ficam os elementos em que a lambda (posição, elemento) dá true. */
fun List<Int>.myFilterIndexed(keep: (Int, Int) -> Boolean): List<Int> {
	var result = listOf<Int>()
	for (i in indices)
		if (keep(i, this[i])) result = result + this[i]
	return result
}

fun main(){
	val grades = listOf(12, 7, 15, 9, 18)
	val names = listOf("Ana", "Rui", "Eva", "Tomás")

	names.forEachIndexed { i, n -> println("$i: $n") }                      // 0: Ana  1: Rui  2: Eva  3: Tomás
	println(names.mapIndexed { i, n -> "${i + 1}. $n" })                    // [1. Ana, 2. Rui, 3. Eva, 4. Tomás]
	println(grades.filterIndexed { i, g -> i > 0 && g > grades[i - 1] })   // [15, 18] (subiram em relação à anterior)

	// O mesmo que o forEachIndexed, com um for sobre os índices
	for (i in names.indices) println("$i: ${names[i]}")

	println(names.myMapIndexed { i, n -> "${i + 1}. $n" })                  // [1. Ana, 2. Rui, 3. Eva, 4. Tomás]
	println(grades.myFilterIndexed { i, g -> i > 0 && g > grades[i - 1] }) // [15, 18]

	// Tabela de estado da myFilterIndexed
	var result = listOf<Int>()
	for (i in grades.indices) {
		val keep = i > 0 && grades[i] > grades[i - 1]
		if (keep) result = result + grades[i]
		println("i=$i e=${grades[i]} keep=$keep result=$result")
	}
}
