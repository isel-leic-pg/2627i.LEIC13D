// Programação (PG) — Aula 17: Pesquisa e recursividade
// Demonstra: funções recursivas (que se chamam a si próprias), com um caso base e um caso recursivo:
//            o fatorial, a soma de uma lista a partir de uma posição e a pesquisa sequencial recursiva;
//            as chamadas encadeadas do fatorial; o que acontece sem caso base.
// Correr:  kotlinc recursividade.kt   e depois   kotlin RecursividadeKt

/** n! = n * (n - 1)!  e  0! = 1 */
fun factorial(n: Int): Int =
	if (n == 0) 1              // caso base
	else n * factorial(n - 1)  // caso recursivo

/** A soma dos elementos a partir da posição i. */
fun List<Int>.sumFrom(i: Int = 0): Int =
	if (i == size) 0                 // caso base: já não há elementos
	else this[i] + sumFrom(i + 1)    // caso recursivo

/** A pesquisa sequencial, recursiva: a posição de value a partir da posição i, ou null. */
fun List<Int>.findFrom(value: Int, i: Int = 0): Int? =
	if (i == size) null
	else if (this[i] == value) i
	else findFrom(value, i + 1)

/** O fatorial, a escrever cada chamada e o que ela devolve (indent marca a profundidade). */
fun showFactorial(n: Int, indent: String = ""): Int {
	println("${indent}factorial($n)")
	val result = if (n == 0) 1 else n * showFactorial(n - 1, "$indent  ")
	println("${indent}factorial($n) devolve $result")
	return result
}

fun main(){
	println(factorial(0))                    // 1
	println(factorial(4))                    // 24
	println(factorial(5))                    // 120
	println(factorial(12))                   // 479001600
	println(factorial(13))                   // 1932053504: errado, passa o maior Int

	showFactorial(3)                         // factorial(3) chama factorial(2), que chama factorial(1), ... até factorial(0)

	val list = listOf(4, 7, 1)
	println(list.sumFrom())                  // 12
	println(list.sumFrom(1))                 // 8
	println(listOf<Int>().sumFrom())         // 0

	val nums = listOf(4, 9, 13, 18, 21, 27, 30, 35, 42, 47, 51, 56, 63, 70, 78)
	println(nums.findFrom(47))               // 9
	println(nums.findFrom(20))               // null

	// println(factorial(-1))                // termina com StackOverflowError: o n nunca chega a 0
}
