// Programação (PG) — Aula 16: Funções sobre listas
// Exemplo integrador: uma pauta na consola, com uma lista de alunos (números e nomes inventados).
// Demonstra: map, average, count, maxOrNull, firstOrNull com ?., mapIndexed, filter, sumOf; e o que dá cada
//            função quando a lista está vazia.
// Correr:  kotlinc pauta.kt   e depois   kotlin PautaKt

data class Student(val number: Int, val name: String, val grade: Int)

/** Escreve a pauta dos alunos na consola. */
fun showReport(students: List<Student>) {
	val grades = students.map { it.grade }
	println("Média: ${grades.average()}")
	println("Positivas: ${students.count { it.grade >= 10 }}")
	val best = grades.maxOrNull()                  // Int?: a lista pode estar vazia
	println("Melhor nota: $best")
	val top = students.firstOrNull { it.grade == best }
	println("Melhor aluno: ${top?.name}")
	val lines = students.mapIndexed { i, s -> "${i + 1}. ${s.number} ${s.name} ${s.grade}" }
	lines.forEach { println(it) }
}

fun main(){
	val students = listOf(
		Student(50101, "Ana", 14), Student(50102, "Rui", 8),
		Student(50103, "Eva", 17), Student(50104, "Tomás", 11),
		Student(50105, "Inês", 17))
	showReport(students)
	// Média: 13.4 · Positivas: 4 · Melhor nota: 17 · Melhor aluno: Eva · 1. 50101 Ana 14 … 5. 50105 Inês 17

	println(students.filter { it.grade == 17 }.map { it.name })   // [Eva, Inês] (todos os que têm a melhor nota)
	println(students.sumOf { it.grade })                           // 67

	println("--- pauta vazia ---")
	showReport(listOf())
	// Média: NaN · Positivas: 0 · Melhor nota: null · Melhor aluno: null (e nenhuma linha numerada)
}
