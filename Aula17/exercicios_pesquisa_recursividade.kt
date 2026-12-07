// Programação (PG) — Aula 17: Pesquisa e recursividade  (exercícios)
// Uma biblioteca: os códigos dos livros do catálogo, por ordem crescente, e as requisições da semana,
// pela ordem em que foram feitas (o mesmo livro pode ser requisitado várias vezes).
// Completar as funções marcadas com TODO. Cada uma devolve, para já, um valor fixo para o ficheiro compilar.
// O main mostra, para cada exercício, o valor esperado e o valor obtido.
// Alguns testes podem dar certo por acaso antes de a função estar feita: o objetivo é ficarem todos certos.
// Regras: não usar o operador !! nem funções da biblioteca que já resolvam o exercício (indexOf, lastIndexOf,
//         count, contains, binarySearch, ...). Nos exercícios 7 a 11, as funções são recursivas: sem ciclos.
//         Os exercícios 10 e 11 são extra.
// Correr:  kotlinc exercicios_pesquisa_recursividade.kt   e depois   kotlin Exercicios_pesquisa_recursividadeKt

// ---------- Pesquisa sequencial (numa lista qualquer) ----------

// 1. A última posição de value, ou null se value não estiver na lista. Procurar do fim para o início.
fun List<Int>.lastPositionOf(value: Int): Int? {
	return 0 // TODO
}

// 2. A primeira posição de value depois da posição from, ou null se value não aparecer mais à frente.
fun List<Int>.nextPositionOf(value: Int, from: Int): Int? {
	return 0 // TODO
}

// 3. O primeiro elemento que volta a aparecer mais à frente na lista, ou null se não houver repetidos.
//    Por exemplo, em [5, 7, 2, 7, 5] é o 5 (está na posição 0 e volta a aparecer na 4). Usar a função do exercício 2.
fun List<Int>.firstRepeated(): Int? {
	return 0 // TODO
}

// ---------- Pesquisa binária (numa lista ordenada) ----------

// 4. Quantas voltas dá a pesquisa binária (com while) até encontrar value ou até ver que não está.
fun List<Int>.binarySteps(value: Int): Int {
	return 0 // TODO
}

// 5. A posição onde value deve ficar para a lista continuar ordenada: a posição de value, se estiver na lista,
//    ou a posição do primeiro elemento maior do que value (ou size, se não houver nenhum maior).
//    Com uma pesquisa binária: quando o ciclo acaba sem encontrar, a resposta é o low.
fun List<Int>.insertPosition(value: Int): Int {
	return -1 // TODO
}

// 6. A pesquisa binária numa lista ordenada ao contrário (do maior para o menor):
//    a posição de value, ou null se não estiver na lista.
fun List<Int>.findBinaryDesc(value: Int): Int? {
	return -1 // TODO
}

// ---------- Recursividade ----------

// 7. 1 + 2 + ... + n (e 0 se n for 0).
fun triangular(n: Int): Int {
	return -1 // TODO
}

// 8. A lista [n, n - 1, ..., 1] (vazia se n for 0).
fun countdown(n: Int): List<Int> {
	return listOf() // TODO
}

// 9. Quantas vezes value aparece na lista a partir da posição i.
fun List<Int>.countFrom(value: Int, i: Int = 0): Int {
	return -1 // TODO
}

// ---------- Extra ----------

// 10. O máximo divisor comum de a e b, pelo algoritmo de Euclides: mdc(a, 0) = a e mdc(a, b) = mdc(b, a % b).
fun gcd(a: Int, b: Int): Int {
	return 0 // TODO
}

// 11. O exercício 5, mas recursivo (como a findBinaryRec da aula).
fun List<Int>.insertPositionRec(value: Int, low: Int = 0, high: Int = size - 1): Int {
	return -1 // TODO
}

// Any?: um valor de qualquer tipo (Int, Boolean, String, List<Int>, ...) ou null.
fun check(name: String, expected: Any?, obtained: Any?) {
	val mark = if (expected == obtained) "certo" else "ERRADO"
	println("$name: esperado $expected, obtido $obtained -> $mark")
}

fun main(){
	val catalog = listOf(1004, 1017, 1023, 1038, 1042, 1056, 1061, 1079, 1085, 1093)
	val requests = listOf(1042, 1017, 1093, 1042, 1004, 1061, 1042, 1017)
	val desc = listOf(1093, 1085, 1079, 1061, 1056, 1042, 1038, 1023, 1017, 1004)

	check("1. requests.lastPositionOf(1042)", 6, requests.lastPositionOf(1042))
	check("1. requests.lastPositionOf(1017)", 7, requests.lastPositionOf(1017))
	check("1. requests.lastPositionOf(1023)", null, requests.lastPositionOf(1023))
	check("2. requests.nextPositionOf(1042, 0)", 3, requests.nextPositionOf(1042, 0))
	check("2. requests.nextPositionOf(1042, 3)", 6, requests.nextPositionOf(1042, 3))
	check("2. requests.nextPositionOf(1042, 6)", null, requests.nextPositionOf(1042, 6))
	check("3. requests.firstRepeated()", 1042, requests.firstRepeated())
	check("3. listOf(5, 7, 2, 7, 5).firstRepeated()", 5, listOf(5, 7, 2, 7, 5).firstRepeated())
	check("3. catalog.firstRepeated()", null, catalog.firstRepeated())
	check("4. catalog.binarySteps(1042)", 1, catalog.binarySteps(1042))
	check("4. catalog.binarySteps(1093)", 4, catalog.binarySteps(1093))
	check("4. catalog.binarySteps(1000)", 3, catalog.binarySteps(1000))
	check("5. catalog.insertPosition(1050)", 5, catalog.insertPosition(1050))
	check("5. catalog.insertPosition(1061)", 6, catalog.insertPosition(1061))
	check("5. catalog.insertPosition(1000)", 0, catalog.insertPosition(1000))
	check("5. catalog.insertPosition(2000)", 10, catalog.insertPosition(2000))
	check("6. desc.findBinaryDesc(1023)", 7, desc.findBinaryDesc(1023))
	check("6. desc.findBinaryDesc(1093)", 0, desc.findBinaryDesc(1093))
	check("6. desc.findBinaryDesc(1050)", null, desc.findBinaryDesc(1050))
	check("7. triangular(4)", 10, triangular(4))
	check("7. triangular(0)", 0, triangular(0))
	check("8. countdown(3)", listOf(3, 2, 1), countdown(3))
	check("8. countdown(0)", listOf<Int>(), countdown(0))
	check("9. requests.countFrom(1042)", 3, requests.countFrom(1042))
	check("9. requests.countFrom(1017, 2)", 1, requests.countFrom(1017, 2))
	check("9. requests.countFrom(1023)", 0, requests.countFrom(1023))
	check("10. gcd(48, 18)", 6, gcd(48, 18))
	check("10. gcd(17, 5)", 1, gcd(17, 5))
	check("10. gcd(7, 0)", 7, gcd(7, 0))
	check("11. catalog.insertPositionRec(1050)", 5, catalog.insertPositionRec(1050))
	check("11. catalog.insertPositionRec(1000)", 0, catalog.insertPositionRec(1000))
	check("11. catalog.insertPositionRec(2000)", 10, catalog.insertPositionRec(2000))
}
