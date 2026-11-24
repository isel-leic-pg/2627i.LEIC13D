# Aula 13 — Organização de código e testes: o elevador

Um projeto do Kotlin Toolchain com o elevador de um prédio com os andares 0 a 8.
O estado do elevador é uma `data class Elevator(val floor: Int, val target: Int)`: o andar onde está e o andar
para onde vai (igual ao andar onde está quando está parado). Uma chamada só é aceite com o elevador parado e para um
andar que exista; a cada passo, o elevador anda um andar na direção do destino.

| Pasta / ficheiro | Contém |
|---|---|
| `src/Main.kt` | Para já, tudo: as constantes, o `Elevator`, as regras (`up`, `down`, `isStopped`, `call`, `step`, `trip`), o `text` e o `main` |
| `test/ElevatorTest.kt` | 9 testes das regras; há um sítio marcado para os testes do exercício 6 |
| `module.yaml`, `kotlin`, `kotlin.bat` | A configuração do projeto e os scripts do Kotlin Toolchain (não é preciso mexer) |

## Como abrir e correr

No IntelliJ: `File → Open` e escolher a pasta `elevador` (a pasta que tem o `module.yaml`).

- **O programa:** botão ▶ junto ao `fun main` (no `Main.kt`).
- **Os testes:** botão ▶ junto a `class ElevatorTest` (corre todos) ou junto a cada `@Test` (corre só esse).

**Atenção:** guardar o projeto numa pasta **sem acentos** no caminho (por exemplo, não dentro de uma pasta `Programação`).
Com acentos, o programa compila mas não arranca: `Could not find or load main class MainKt`.

Da linha de comandos, dentro da pasta do projeto: `.\kotlin.bat run` e `.\kotlin.bat test`.

## Exercícios

Ao início, o programa corre, mas a chamada para o andar 8 é ignorada; dos 9 testes, passam 4 e falham 5.

### Organizar o código

1. **Um ficheiro por responsabilidade.** Passar para um ficheiro novo, `src/Elevator.kt`, as constantes, o `Elevator`
   e as regras (`up`, `down`, `isStopped`, `call`, `step` e `trip`). No `Main.kt` ficam o `text` e o `main`.
   Correr outra vez o programa e os testes: continua tudo como antes, sem mudar nada nos testes. Porquê?
2. **Uma frase no início de cada ficheiro** a dizer a responsabilidade desse ficheiro (como se pede no Trabalho 2).
3. **`private`.** Marcar como `private` as funções que só são usadas dentro do `Elevator.kt`.
   Confirmar que o programa e os testes continuam a compilar.
   Depois, experimentar pôr `private` também no `isStopped`: que erros aparecem e em que ficheiro? Tirar outra vez o `private`.
4. **Comentários de documentação.** Escrever um comentário `/** … */` antes do `Elevator` e antes de cada função
   pública do `Elevator.kt`, a dizer o que representa ou o que devolve. Nas funções `private` basta um `//` ao lado.

### Testes

5. **Um teste que falha.** Correr os testes. O `callAcceptsTopFloor` falha: ler o esperado e o obtido na mensagem,
   encontrar o erro na função `call` e corrigi-lo. Correr outra vez os testes e o programa.
6. **Os testes que faltam.** No sítio marcado do `ElevatorTest.kt`, escrever um teste (com `@Test` e um nome que diga
   o que verifica) para cada caso:
   - o `step` com o elevador a descer;
   - o `step` que chega ao destino (o elevador fica parado);
   - uma chamada para um andar abaixo do `BOTTOM`;
   - uma chamada com o elevador em andamento (é ignorada);
   - uma chamada para o andar onde o elevador já está;
   - o `text` com o elevador parado e com o elevador em andamento.
7. **Fazer o `trip`.** O `trip` devolve quantos andares o elevador percorre a atender as chamadas da lista, pela ordem;
   o elevador começa parado e as chamadas para andares que não existem são ignoradas.
   Os testes já estão escritos: substituir o `TODO()` até os 4 testes do `trip` passarem.
   Sugestão: compor o `call` e o `step`, como no `main`.

### Extra

8. **Primeiro o uso, depois a função.** No fim do `main`, mostrar quantos andares o elevador percorreu (com o `trip`)
   e por que andares passou, numa lista como `[0, 1, 2, 3, 2, 1]` (a começar no andar onde estava).
   Para a segunda parte, escrever primeiro a linha do `main` que chama uma função `visited(calls)`, que ainda não existe;
   criá-la com `TODO()` (o programa compila, mas termina com `NotImplementedError` ao chegar lá); escrever um teste
   para ela; e só depois fazê-la.
