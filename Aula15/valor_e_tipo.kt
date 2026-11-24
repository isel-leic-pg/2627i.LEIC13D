// Programação (PG) — Aula 15: exercícios de valor e tipo de expressões (sem computador)
// Para cada linha do main, escrever no papel o valor que aparece na consola e o tipo da expressão
// (por exemplo Int, Int?, String, List<Int>, Size). Só depois correr o programa e confirmar os valores.
// Para confirmar um tipo, declarar um val com esse tipo e ver se compila:
//     val a: Int? = "12".toIntOrNull()     // compila
//     val b: Int = "12".toIntOrNull()      // não compila: o tipo é Int?, não Int
// Correr:  kotlinc valor_e_tipo.kt   e depois   kotlin Valor_e_tipoKt

enum class Size { S, M, L, XL }

val temps = listOf(18, 21, 17, 25, 23)
val words = listOf("sol", "chuva", "nevoeiro")
val city: String? = null

fun main(){
	println(Size.L.ordinal)                                         //  1. valor:              tipo:
	println(Size.entries.size)                                      //  2. valor:              tipo:
	println(Size.XL > Size.M)                                       //  3. valor:              tipo:
	println(Size.entries[1].name)                                   //  4. valor:              tipo:
	println(Size.valueOf("S"))                                      //  5. valor:              tipo:
	println("12".toIntOrNull())                                     //  6. valor:              tipo:
	println("1 2".toIntOrNull() ?: 0)                               //  7. valor:              tipo:
	println(city?.length)                                           //  8. valor:              tipo:
	println(words.firstOrNull { it.length > 5 })                    //  9. valor:              tipo:
	println(temps.indexOf(25))                                      // 10. valor:              tipo:
	println(temps.count { it > 20 })                                // 11. valor:              tipo:
	println(temps.filterIndexed { i, t -> i % 2 == 0 && t > 17 })   // 12. valor:              tipo:
	println(temps.mapIndexed { i, t -> t - i })                     // 13. valor:              tipo:
	println(words.map { it.length }.maxOrNull())                    // 14. valor:              tipo:
	println(temps.take(2) + temps.drop(4))                          // 15. valor:              tipo:
	println(words.joinToString("-"))                                // 16. valor:              tipo:
	println(temps.average())                                        // 17. valor:              tipo:
}
