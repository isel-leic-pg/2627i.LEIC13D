// Programação (PG) — Aula 16: Funções sobre listas
// Demonstra: contar com um ciclo e com count { }; agregar (sum, average, count, sumOf); perguntar (any, all, none,
//            in, contains); as nossas mySum e myAny, feitas com um for.
// Correr:  kotlinc agregar_perguntar.kt   e depois   kotlin Agregar_perguntarKt

/** A soma dos elementos (como a sum da biblioteca). */
fun List<Int>.mySum(): Int {
	var total = 0
	for (e in this) total += e
	return total
}

/** true se algum elemento passar no teste (como a any da biblioteca). */
fun List<Int>.myAny(test: (Int) -> Boolean): Boolean {
	for (e in this)
		if (test(e)) return true   // encontrou: não precisa de ver o resto
	return false                   // viu todos e nenhum passou
}

fun main(){
	val grades = listOf(12, 7, 15, 9, 18)
	val names = listOf("Ana", "Rui", "Eva", "Tomás")

	// Contar as notas positivas: com um ciclo e com uma função da biblioteca
	var positives = 0
	for (g in grades)
		if (g >= 10) positives++
	println(positives)                    // 3
	println(grades.count { it >= 10 })    // 3 (o teste vai numa lambda, como na filter)

	// Agregar: muitos valores dão um só
	println(grades.sum())                 // 61
	println(grades.average())             // 12.2 (um Double)
	println(grades.count())               // 5 (o mesmo que size)
	println(names.sumOf { it.length })    // 14 (soma o que a lambda devolve)
	println(grades.mySum())               // 61
	println(listOf<Int>().mySum())        // 0
	// println(names.sum())               // não compila: só há sum para listas de números

	// Perguntar: a resposta é um Boolean
	println(grades.any { it < 10 })       // true  (há alguma negativa?)
	println(grades.all { it >= 10 })      // false (são todas positivas?)
	println(grades.none { it > 20 })      // true  (nenhuma passa de 20?)
	println(15 in grades)                 // true
	println(grades.contains(20))          // false
	println(grades.myAny { it < 10 })     // true
	println(grades.myAny { it > 20 })     // false

	// A any para no primeiro que passa: só testa o 12 e o 7
	var tested = 0
	println(grades.any { tested++; it < 10 })   // true
	println(tested)                             // 2
}
