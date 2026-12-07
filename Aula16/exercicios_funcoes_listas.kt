// Programação (PG) — Aula 16: Funções sobre listas  (exercícios)
// Um treino de corrida: os tempos de cada volta à pista, em segundos, pela ordem em que foram feitas.
// Completar as funções marcadas com TODO. Cada uma devolve, para já, um valor fixo para o ficheiro compilar.
// O main mostra, para cada exercício, o valor esperado e o valor obtido.
// Alguns testes podem dar certo por acaso antes de a função estar feita: o objetivo é ficarem todos certos.
// Regras: nos exercícios 1 a 11, usar as funções da biblioteca indicadas (sem ciclos);
//         nos exercícios 12 a 17, usar um for e não usar a função da biblioteca que faz o mesmo. Os exercícios 16 e 17 são extra.
// Correr:  kotlinc exercicios_funcoes_listas.kt   e depois   kotlin Exercicios_funcoes_listasKt

// O treino de um atleta: o nome e os tempos das voltas, em segundos.
data class Run(val name: String, val laps: List<Int>)

// ---------- Com as funções da biblioteca ----------

// 1. O tempo total do treino. Usar sum.
fun List<Int>.totalTime(): Int {
	return 0 // TODO
}

// 2. O tempo médio de uma volta. Usar average.
fun List<Int>.averageLap(): Double {
	return 0.0 // TODO
}

// 3. Quantas voltas demoraram menos do que limit. Usar count.
fun List<Int>.lapsUnder(limit: Int): Int {
	return 0 // TODO
}

// 4. true se todas as voltas demoraram menos do que limit. Usar all.
fun List<Int>.allUnder(limit: Int): Boolean {
	return false // TODO
}

// 5. O número da volta mais rápida (a 1.ª volta é a número 1), ou null se não houver voltas.
//    Usar minOrNull com ?: return null, e indexOf.
fun List<Int>.fastestLapNumber(): Int? {
	return 0 // TODO
}

// 6. O tempo da primeira volta que demorou mais do que limit, ou null se nenhuma demorou. Usar firstOrNull.
fun List<Int>.firstSlowerThan(limit: Int): Int? {
	return 0 // TODO
}

// 7. Uma linha por volta: "Volta 1: 95 s", "Volta 2: 92 s", ... Usar mapIndexed.
fun List<Int>.lapLines(): List<String> {
	return listOf() // TODO
}

// 8. Os tempos das voltas que foram mais rápidas do que a anterior. Usar filterIndexed.
fun List<Int>.improvements(): List<Int> {
	return listOf() // TODO
}

// 9. Os tempos num só texto: "95 s, 92 s, 98 s". Usar map e joinToString.
fun List<Int>.summary(): String {
	return "" // TODO
}

// 10. O plano de um treino com n voltas: a 1.ª em first segundos e cada uma 2 segundos mais rápida
//     do que a anterior. Por exemplo, plan(100, 4) é [100, 98, 96, 94]. Usar List(n) { }.
fun plan(first: Int, n: Int): List<Int> {
	return listOf() // TODO
}

// 11. O nome do atleta com o menor tempo total, ou null se a lista estiver vazia.
//     Usar map, minOrNull, firstOrNull e ?. (e a função do exercício 1).
fun List<Run>.bestRunner(): String? {
	return "" // TODO
}

// ---------- À mão, com um for (sem a função da biblioteca) ----------

// 12. true se todos os elementos passarem no teste (como a all). Numa lista vazia, dá true.
fun List<Int>.myAll(test: (Int) -> Boolean): Boolean {
	return false // TODO
}

// 13. O primeiro elemento que passa no teste, ou null se nenhum passar (como a firstOrNull com um teste).
fun List<Int>.myFirstOrNull(test: (Int) -> Boolean): Int? {
	return 0 // TODO
}

// 14. Os primeiros n elementos, ou todos se a lista tiver menos de n (como a take).
fun List<Int>.myTake(n: Int): List<Int> {
	return listOf() // TODO
}

// 15. Os textos num só, com separator entre eles (como a joinToString).
fun List<String>.myJoinToString(separator: String): String {
	return "" // TODO
}

// ---------- Extra ----------

// 16. A lista sem os primeiros n elementos, ou vazia se a lista tiver menos de n (como a drop).
fun List<Int>.myDrop(n: Int): List<Int> {
	return listOf() // TODO
}

// 17. A lista pela ordem inversa (como a reversed). Dica: um for com downTo.
fun List<Int>.myReversed(): List<Int> {
	return listOf() // TODO
}

// Any?: um valor de qualquer tipo (Int, Boolean, String, List<Int>, ...) ou null.
fun check(name: String, expected: Any?, obtained: Any?) {
	val mark = if (expected == obtained) "certo" else "ERRADO"
	println("$name: esperado $expected, obtido $obtained -> $mark")
}

fun main(){
	val laps = listOf(95, 92, 98, 90, 91, 86)
	val none = listOf<Int>()
	val runs = listOf(
		Run("Ana", laps),
		Run("Rui", listOf(93, 93, 94, 92, 90, 89)),
		Run("Eva", listOf(97, 96, 95, 94, 93, 92))
	)

	check("1. laps.totalTime()", 552, laps.totalTime())
	check("1. none.totalTime()", 0, none.totalTime())
	check("2. laps.averageLap()", 92.0, laps.averageLap())
	check("3. laps.lapsUnder(92)", 3, laps.lapsUnder(92))
	check("4. laps.allUnder(100)", true, laps.allUnder(100))
	check("4. laps.allUnder(95)", false, laps.allUnder(95))
	check("5. laps.fastestLapNumber()", 6, laps.fastestLapNumber())
	check("5. none.fastestLapNumber()", null, none.fastestLapNumber())
	check("6. laps.firstSlowerThan(94)", 95, laps.firstSlowerThan(94))
	check("6. laps.firstSlowerThan(100)", null, laps.firstSlowerThan(100))
	check("7. listOf(95, 92).lapLines()", listOf("Volta 1: 95 s", "Volta 2: 92 s"), listOf(95, 92).lapLines())
	check("8. laps.improvements()", listOf(92, 90, 86), laps.improvements())
	check("9. listOf(95, 92, 98).summary()", "95 s, 92 s, 98 s", listOf(95, 92, 98).summary())
	check("10. plan(100, 4)", listOf(100, 98, 96, 94), plan(100, 4))
	check("10. plan(100, 0)", listOf<Int>(), plan(100, 0))
	check("11. runs.bestRunner()", "Rui", runs.bestRunner())
	check("11. listOf<Run>().bestRunner()", null, listOf<Run>().bestRunner())
	check("12. laps.myAll { it < 100 }", true, laps.myAll { it < 100 })
	check("12. laps.myAll { it < 95 }", false, laps.myAll { it < 95 })
	check("12. none.myAll { it < 95 }", true, none.myAll { it < 95 })
	check("13. laps.myFirstOrNull { it < 91 }", 90, laps.myFirstOrNull { it < 91 })
	check("13. laps.myFirstOrNull { it > 99 }", null, laps.myFirstOrNull { it > 99 })
	check("14. laps.myTake(2)", listOf(95, 92), laps.myTake(2))
	check("14. laps.myTake(10)", laps, laps.myTake(10))
	check("15. myJoinToString(\" - \")", "Ana - Rui - Eva", listOf("Ana", "Rui", "Eva").myJoinToString(" - "))
	check("15. lista vazia", "", listOf<String>().myJoinToString(" - "))
	check("16. laps.myDrop(4)", listOf(91, 86), laps.myDrop(4))
	check("16. laps.myDrop(10)", listOf<Int>(), laps.myDrop(10))
	check("17. laps.myReversed()", listOf(86, 91, 90, 98, 92, 95), laps.myReversed())
}
