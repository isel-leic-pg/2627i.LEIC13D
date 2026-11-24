// Programação (PG) — Aula 15: exercícios de anuláveis, enumerados e funções sobre listas
// Os registos de uma pequena estação meteorológica: o céu e a temperatura máxima de cada dia.
// Completar as funções marcadas com TODO. Cada uma devolve, para já, um valor fixo para o ficheiro compilar.
// O main mostra, para cada exercício, o valor esperado e o valor obtido.
// Alguns testes podem dar certo por acaso antes de a função estar feita: o objetivo é ficarem todos certos.
// Nos exercícios 14 a 16 faz-se à mão o que a biblioteca já faz: aí não usar count, indexOfFirst nem lastOrNull.
// Os exercícios 17 a 19 são extra.
// Correr:  kotlinc exercicios_meteorologia.kt   e depois   kotlin Exercicios_meteorologiaKt

// O céu num dia, com a letra usada nos registos.
enum class Sky(val letter: Char) { SUN('S'), CLOUDS('N'), RAIN('C') }

// Os avisos de calor, do menos grave para o mais grave.
enum class Warning { GREEN, YELLOW, ORANGE, RED }

// O registo de um dia: o céu e a temperatura máxima em graus (null se o sensor falhou nesse dia).
data class Day(val sky: Sky, val temp: Int?)

// ---------- Enumerados ----------

// 1. O céu com esta letra, ou null se nenhum a tiver: skyOf('C') é Sky.RAIN.
fun skyOf(letter: Char): Sky? {
	return null // TODO
}

// 2. O céu por extenso: "sol", "nuvens" ou "chuva". Usar um when sem else.
fun Sky.text(): String {
	return "" // TODO
}

// 3. O aviso para esta temperatura: até 32 GREEN, de 33 a 36 YELLOW, de 37 a 40 ORANGE, 41 ou mais RED.
//    (Limites inventados para o exercício.)
fun Int.toWarning(): Warning {
	return Warning.GREEN // TODO
}

// 4. O aviso um nível mais grave. O RED continua RED. Usar ordinal e entries.
fun Warning.raise(): Warning {
	return this // TODO
}

// ---------- Anuláveis ----------

// 5. A temperatura do dia como texto: "24 graus", ou "sem leitura" se o sensor falhou.
fun Day.tempText(): String {
	return "" // TODO
}

// 6. O aviso do dia, ou null se o sensor falhou. Numa só expressão, com ?. e a função do exercício 3.
fun Day.warning(): Warning? {
	return null // TODO
}

// 7. true se o dia tiver leitura e a temperatura for pelo menos limit.
fun Day.isHot(limit: Int = 30): Boolean {
	return false // TODO
}

// ---------- Funções sobre listas ----------
// Os dias da lista numeram-se a partir de 1: o primeiro dia da lista é o dia 1.

// 8. Quantos dias têm leitura. Usar count.
fun List<Day>.readings(): Int {
	return 0 // TODO
}

// 9. O número do primeiro dia de chuva, ou null se não choveu. Usar indexOfFirst.
fun List<Day>.firstRain(): Int? {
	return null // TODO
}

// 10. As letras dos dias, todas juntas: "SSNC". Usar map e joinToString.
fun List<Day>.letters(): String {
	return "" // TODO
}

// 11. Uma linha por dia, com o número do dia: "1: sol, 24 graus". Usar mapIndexed e as funções dos exercícios 2 e 5.
fun List<Day>.report(): List<String> {
	return listOf() // TODO
}

// 12. Os dias de sol ao fim de semana. A lista começa numa segunda-feira: os índices 5 e 6 são o sábado
//     e o domingo da 1.ª semana, os índices 12 e 13 os da 2.ª, e assim por diante. Usar filterIndexed.
fun List<Day>.sunnyWeekends(): List<Day> {
	return listOf() // TODO
}

// 13. A média das temperaturas dos dias com leitura, ou null se nenhum tiver leitura.
//     Dica: um ciclo com uma soma e uma contagem.
fun List<Day>.averageTemp(): Double? {
	return null // TODO
}

// ---------- À mão, sem a função da biblioteca ----------

// 14. Quantos elementos passam no teste (como o count).
fun List<Int>.myCount(test: (Int) -> Boolean): Int {
	return 0 // TODO
}

// 15. O índice do primeiro elemento que passa no teste, ou -1 se nenhum passar (como o indexOfFirst).
fun List<Int>.myIndexOfFirst(test: (Int) -> Boolean): Int {
	return 0 // TODO
}

// 16. O último elemento, ou null se a lista estiver vazia (como o lastOrNull).
fun List<Int>.myLastOrNull(): Int? {
	return null // TODO
}

// ---------- Extra ----------

// 17. O aviso mais grave dos dias com leitura, ou null se nenhum tiver leitura.
//     Os valores de um enumerado comparam-se pela ordem da declaração: Warning.GREEN < Warning.YELLOW.
fun List<Day>.worstWarning(): Warning? {
	return null // TODO
}

// 18. O dia descrito num texto com a letra do céu, um espaço e a temperatura: "C 12" é Day(Sky.RAIN, 12).
//     Se a temperatura não for um número ("S ?"), o sensor falhou: Day(Sky.SUN, null).
//     Se o texto tiver menos de 3 carateres ou a letra não for de nenhum céu, null.
fun dayOf(text: String): Day? {
	return null // TODO
}

// 19. O maior número de dias seguidos sem chuva.
fun List<Day>.longestDryRun(): Int {
	return 0 // TODO
}

// Any?: um valor de qualquer tipo (Int, String, Sky, List<Day>, ...) ou null.
fun check(name: String, expected: Any?, obtained: Any?) {
	val mark = if (expected == obtained) "certo" else "ERRADO"
	println("$name: esperado $expected, obtido $obtained -> $mark")
}

fun main(){
	// Duas semanas de registos, a começar numa segunda-feira.
	val days = listOf(
		Day(Sky.SUN, 24), Day(Sky.SUN, 27), Day(Sky.CLOUDS, null), Day(Sky.RAIN, 19),
		Day(Sky.CLOUDS, 21), Day(Sky.SUN, 33), Day(Sky.RAIN, 22),
		Day(Sky.SUN, 38), Day(Sky.SUN, 41), Day(Sky.CLOUDS, null), Day(Sky.SUN, 30),
		Day(Sky.SUN, 29), Day(Sky.SUN, 31), Day(Sky.CLOUDS, 21))
	val noReadings = listOf(Day(Sky.RAIN, null), Day(Sky.CLOUDS, null))
	val temps = listOf(24, 27, 19, 21, 33)

	check("1. skyOf('C')", Sky.RAIN, skyOf('C'))
	check("1. skyOf('S')", Sky.SUN, skyOf('S'))
	check("1. skyOf('c')", null, skyOf('c'))
	check("2. Sky.RAIN.text()", "chuva", Sky.RAIN.text())
	check("2. todos", listOf("sol", "nuvens", "chuva"), Sky.entries.map { it.text() })
	check("3. 30.toWarning()", Warning.GREEN, 30.toWarning())
	check("3. 33.toWarning()", Warning.YELLOW, 33.toWarning())
	check("3. 40.toWarning()", Warning.ORANGE, 40.toWarning())
	check("3. 41.toWarning()", Warning.RED, 41.toWarning())
	check("4. Warning.GREEN.raise()", Warning.YELLOW, Warning.GREEN.raise())
	check("4. Warning.ORANGE.raise()", Warning.RED, Warning.ORANGE.raise())
	check("4. Warning.RED.raise()", Warning.RED, Warning.RED.raise())
	check("5. Day(Sky.SUN, 24).tempText()", "24 graus", Day(Sky.SUN, 24).tempText())
	check("5. Day(Sky.SUN, -2).tempText()", "-2 graus", Day(Sky.SUN, -2).tempText())
	check("5. Day(Sky.CLOUDS, null).tempText()", "sem leitura", Day(Sky.CLOUDS, null).tempText())
	check("6. Day(Sky.SUN, 38).warning()", Warning.ORANGE, Day(Sky.SUN, 38).warning())
	check("6. Day(Sky.CLOUDS, null).warning()", null, Day(Sky.CLOUDS, null).warning())
	check("7. Day(Sky.SUN, 33).isHot()", true, Day(Sky.SUN, 33).isHot())
	check("7. Day(Sky.SUN, 27).isHot()", false, Day(Sky.SUN, 27).isHot())
	check("7. Day(Sky.SUN, 27).isHot(25)", true, Day(Sky.SUN, 27).isHot(25))
	check("7. Day(Sky.CLOUDS, null).isHot()", false, Day(Sky.CLOUDS, null).isHot())
	check("8. days.readings()", 12, days.readings())
	check("8. noReadings.readings()", 0, noReadings.readings())
	check("9. days.firstRain()", 4, days.firstRain())
	check("9. days.take(3).firstRain()", null, days.take(3).firstRain())
	check("10. days.letters()", "SSNCNSCSSNSSSN", days.letters())
	check("11. days.take(3).report()", listOf("1: sol, 24 graus", "2: sol, 27 graus", "3: nuvens, sem leitura"),
		days.take(3).report())
	check("12. days.sunnyWeekends()", listOf(Day(Sky.SUN, 33), Day(Sky.SUN, 31)), days.sunnyWeekends())
	check("13. days.averageTemp()", 28.0, days.averageTemp())
	check("13. noReadings.averageTemp()", null, noReadings.averageTemp())
	check("14. temps.myCount { it > 22 }", 3, temps.myCount { it > 22 })
	check("14. lista vazia", 0, listOf<Int>().myCount { it > 22 })
	check("15. temps.myIndexOfFirst { it < 20 }", 2, temps.myIndexOfFirst { it < 20 })
	check("15. temps.myIndexOfFirst { it > 40 }", -1, temps.myIndexOfFirst { it > 40 })
	check("16. temps.myLastOrNull()", 33, temps.myLastOrNull())
	check("16. lista vazia", null, listOf<Int>().myLastOrNull())
	check("17. days.worstWarning()", Warning.RED, days.worstWarning())
	check("17. days.take(7).worstWarning()", Warning.YELLOW, days.take(7).worstWarning())
	check("17. noReadings.worstWarning()", null, noReadings.worstWarning())
	check("18. dayOf(\"C 12\")", Day(Sky.RAIN, 12), dayOf("C 12"))
	check("18. dayOf(\"N -3\")", Day(Sky.CLOUDS, -3), dayOf("N -3"))
	check("18. dayOf(\"S ?\")", Day(Sky.SUN, null), dayOf("S ?"))
	check("18. dayOf(\"X 3\")", null, dayOf("X 3"))
	check("18. dayOf(\"S\")", null, dayOf("S"))
	check("19. days.longestDryRun()", 7, days.longestDryRun())
	check("19. só chuva", 0, listOf(Day(Sky.RAIN, 15)).longestDryRun())
}
