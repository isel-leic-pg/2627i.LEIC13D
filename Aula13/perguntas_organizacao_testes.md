# Aula 13 — Organização de código e testes: perguntas sem computador

Responder no papel, como numa ficha. Todas as perguntas são sobre o projeto abaixo, que tem dois ficheiros em `src/`.

`src/Tank.kt`

```kotlin
// O depósito de água de uma casa: quantos litros tem e como muda.

const val CAPACITY = 50    // litros

/** Um depósito com liters litros de água. */
data class Tank(val liters: Int)

private fun Tank.isFull() = liters == CAPACITY

/** O depósito depois de receber l litros, sem passar da capacidade. */
fun Tank.fill(l: Int) = if (liters + l > CAPACITY) Tank(CAPACITY) else Tank(liters + l)

/** O depósito depois de gastar l litros; se não houver água suficiente, fica igual. */
fun Tank.use(l: Int) = if (l <= liters) Tank(liters - l) else this

/** O depósito como texto. */
fun Tank.text() = if (isFull()) "cheio" else "$liters litros"
```

`src/Main.kt`

```kotlin
fun main(){
	val t = Tank(20).fill(5)
	println(t.isFull())
	println(t.text())
	println(CAPACITY - t.liters)
}
```

1. Uma das linhas do `main` não compila. Qual, e porquê? Sem ela, o que escreve o programa?

2. Porque é que faz sentido o `isFull` ser `private` e o `text` não? Como se pode testar o `isFull` num teste em `test/`?

3. Os testes seguintes estão numa classe `TankTest`, em `test/TankTest.kt`. Para cada um, diga se passa.
   Se falhar, escreva o esperado e o obtido que aparecem na mensagem.

   | | Teste |
   |---|---|
   | a) | `assertEquals(Tank(30), Tank(10).fill(20))` |
   | b) | `assertEquals(Tank(55), Tank(40).fill(15))` |
   | c) | `assertEquals(Tank(0), Tank(10).use(20))` |
   | d) | `assertEquals("cheio", Tank(45).fill(10).text())` |
   | e) | `assertEquals(Tank(10).use(10), Tank(0))` |

4. Escreva um teste completo, com `@Test`, chamado `useAllTheWater`, que verifique que gastar toda a água de um
   depósito com 30 litros o deixa vazio.

5. Indique dois casos-limite do `fill` que valha a pena testar e, para cada um, o resultado esperado.

6. Um programa sobre a mesma casa guarda o estado em três variáveis:

   ```kotlin
   var liters = 0         // a água no depósito
   var tapOpen = false    // se a torneira está aberta
   var days = 0           // os dias que passaram
   ```

   Defina uma `data class House` que junte este estado (aproveitando o `Tank`) e escreva a declaração de uma só
   variável `house` com o mesmo estado inicial.

7. Dois grupos fizeram o mesmo jogo.
   - O grupo A escreveu primeiro o `main`, com chamadas a `newGame`, `step` e `drawGame`, que ainda não existiam;
     criou-as com `TODO()`, e só depois as foi fazendo.
   - O grupo B fez primeiro funções pequenas, como `fill` e `use`, testou-as, e depois escreveu funções maiores
     que as usam, até chegar ao `main`.

   Que abordagem seguiu cada grupo? O que acontece se o grupo A correr o programa antes de fazer o `step`?

8. Em que pasta do projeto ficam os testes? Porque é que não se costuma escrever um teste para uma função que desenha
   na `Canvas`, como o `drawGame`?
