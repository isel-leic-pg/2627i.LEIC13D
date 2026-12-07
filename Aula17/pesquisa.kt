// Programação (PG) — Aula 17: Pesquisa e recursividade
// Demonstra: indexOf e in; pesquisa sequencial (numa lista qualquer e numa lista ordenada); pesquisa binária
//            com while e recursiva; o estado de cada volta da pesquisa binária; a binária numa lista desordenada.
// As pesquisas devolvem a posição ou null se o valor não estiver na lista.
// Correr:  kotlinc pesquisa.kt   e depois   kotlin PesquisaKt

val nums = listOf(4, 9, 13, 18, 21, 27, 30, 35, 42, 47, 51, 56, 63, 70, 78)   // ordenada

/** Pesquisa sequencial: do início ao fim. */
fun List<Int>.findSequential(value: Int): Int? {
	for (i in indices)
		if (this[i] == value) return i
	return null           // chegou ao fim: não está
}

/** Pesquisa sequencial numa lista ordenada: pode parar quando passa o valor. */
fun List<Int>.findSorted(value: Int): Int? {
	for (i in indices) {
		if (this[i] == value) return i
		if (this[i] > value) return null  // já passou
	}
	return null
}

/** Pesquisa binária (a lista tem de estar ordenada): olha para o meio e fica com a metade onde o valor pode estar. */
fun List<Int>.findBinary(value: Int): Int? {
	var low = 0
	var high = size - 1
	while (low <= high) {
		val mid = (low + high) / 2
		when {
			this[mid] == value -> return mid
			this[mid] < value -> low = mid + 1
			else -> high = mid - 1
		}
	}
	return null    // low > high: não está
}

/** A mesma pesquisa binária, recursiva: procura entre as posições low e high. */
fun List<Int>.findBinaryRec(value: Int, low: Int = 0, high: Int = size - 1): Int? {
	if (low > high) return null            // não está
	val mid = (low + high) / 2
	return when {
		this[mid] == value -> mid          // encontrado
		this[mid] < value -> findBinaryRec(value, mid + 1, high)
		else -> findBinaryRec(value, low, mid - 1)
	}
}

/** A pesquisa binária com while, a escrever o estado de cada volta (a tabela de estado do slide). */
fun List<Int>.showBinary(value: Int): Int? {
	var low = 0
	var high = size - 1
	while (low <= high) {
		val mid = (low + high) / 2
		println("  low=$low high=$high mid=$mid this[mid]=${this[mid]}")
		when {
			this[mid] == value -> return mid
			this[mid] < value -> low = mid + 1
			else -> high = mid - 1
		}
	}
	println("  low=$low high=$high: low > high, não está")
	return null
}

fun main(){
	println(nums.indexOf(47))              // 9
	println(nums.indexOf(20))              // -1
	println(47 in nums)                    // true

	println(nums.findSequential(47))       // 9
	println(nums.findSequential(20))       // null
	println(nums.findSorted(47))           // 9
	println(nums.findSorted(20))           // null (para no 21, sem ver o resto)
	println(nums.findBinary(47))           // 9
	println(nums.findBinary(20))           // null
	println(nums.findBinaryRec(47))        // 9
	println(nums.findBinaryRec(20))        // null

	println("findBinary(47):")
	println(nums.showBinary(47))           // 3 voltas: mid 7 (35), 11 (56), 9 (47) -> 9
	println("findBinary(20):")
	println(nums.showBinary(20))           // 4 voltas: mid 7, 3, 5, 4 e depois low > high -> null

	// Com ?: o resultado deixa de ser anulável
	val pos: Int = nums.findBinary(20) ?: -1
	println(pos)                           // -1

	// A pesquisa binária só funciona numa lista ordenada
	println(listOf(30, 4, 18, 9, 21).findBinary(4))    // null, mas o 4 está na posição 1
	println(listOf(30, 4, 18, 9, 21).indexOf(4))       // 1

	// val p = nums.findBinary(47)
	// println(nums[p])                    // não compila: argument type mismatch: actual type is 'Int?', but 'Int' was expected.
	// println(nums[nums.indexOf(20)])     // termina com ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 15
}
