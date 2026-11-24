# Aula 15 — Enumerados

Exemplos e exercícios para acompanhar a Aula 15: declarar um tipo com um conjunto fixo de valores (`enum class`),
usá-lo num `when` sem `else`, as propriedades `name` e `ordinal`, a lista `entries`, converter texto num enumerado,
enumerados com propriedades e com funções extensão, e enumerados dentro de uma `data class`.
Tem também exercícios de revisão das Aulas 13 a 15 (os da preparação da Ficha 3) e um exemplo de sobrecarga de
operadores (`operator fun`), que não está nos slides: a matéria está no texto de apoio, secção 7.2.2.

| Ficheiro | Demonstra |
|---|---|
| `direcoes.kt` | `enum class Dir`; `when` com um ramo por valor, sem `else`; `name`, `ordinal` e comparar pela ordem da declaração; `entries` (percorrer, indexar, `filter`, `random`); `valueOf` e a nossa `dirOf`, que devolve `Dir?` |
| `direcoes_propriedades.kt` | `Dir` com propriedades (`dx`, `dy`) e `Point.move`; funções extensão de enumerados (`reverse`, `turnRight`, `Signal.next`); um robô (`data class Robot`) com a posição e a direção |
| `pedra_papel_tesoura.kt` | O exemplo final dos slides: pedra, papel, tesoura contra o computador (lê da consola) |
| `exercicios_enumerados.kt` | Exercícios para completar (marcados com `TODO`) sobre as cartas de um baralho de sueca: os naipes (`Suit`), os valores (`Rank`, com os pontos) e as cartas (`Card`); 8 exercícios e 2 extra; o `main` mostra o esperado e o obtido |
| `valor_e_tipo.kt` | 17 expressões para resolver **sem computador**: escrever no papel o valor e o tipo de cada uma e só depois correr o programa para confirmar |
| `exercicios_meteorologia.kt` | Exercícios para completar (marcados com `TODO`) sobre os registos de uma estação meteorológica: o céu (`Sky`), os avisos de calor (`Warning`) e os dias (`Day`, com uma temperatura que pode faltar); 16 exercícios e 3 extra; o `main` mostra o esperado e o obtido |
| `operadores.kt` | Sobrecarga de operadores: `a + b` é a chamada `a.plus(b)`; os operadores `+`, `-` e `*` definidos para um `Point` com `operator fun`, com um `Int`, com um `Dir` e com um `when` sobre um enumerado; o `+` e o `+=` num `var` |

## Como correr
Compilar cada ficheiro **para uma pasta diferente** (`-d`) e correr a partir dessa pasta (`-cp`). Três ficheiros
declaram um `Dir` (o `direcoes.kt` sem propriedades; o `direcoes_propriedades.kt` e o `operadores.kt` com elas), e
dois declaram um `Point`: se fossem compilados para a mesma pasta, o último substituía os do primeiro, e o primeiro
podia deixar de correr.
O nome da classe é o do ficheiro com a **1.ª letra em maiúscula** e `Kt` no fim (sensível a maiúsculas):

```
kotlinc direcoes.kt -d direcoes
kotlin -cp direcoes DirecoesKt

kotlinc direcoes_propriedades.kt -d propriedades
kotlin -cp propriedades Direcoes_propriedadesKt

kotlinc pedra_papel_tesoura.kt -d jogo
kotlin -cp jogo Pedra_papel_tesouraKt

kotlinc exercicios_enumerados.kt -d exercicios
kotlin -cp exercicios Exercicios_enumeradosKt

kotlinc valor_e_tipo.kt -d valor_e_tipo
kotlin -cp valor_e_tipo Valor_e_tipoKt

kotlinc exercicios_meteorologia.kt -d meteorologia
kotlin -cp meteorologia Exercicios_meteorologiaKt

kotlinc operadores.kt -d operadores
kotlin -cp operadores OperadoresKt
```

No IntelliJ, um ficheiro de cada vez: todos têm um `main`, e três deles declaram um `Dir` cada um.

Nos exemplos, as linhas comentadas que acabam em «não compila» ou «termina com …» mostram os erros: tirar o `//`,
correr, ver a mensagem e voltar a pôr o `//`.

## Exercícios
### O baralho de sueca (`exercicios_enumerados.kt`)
Na sueca, os valores, do mais fraco para o mais forte, são 2, 3, 4, 5, 6, Dama, Valete, Rei, 7 e Ás, e é por esta ordem
que estão declarados em `Rank`. Os exercícios 1 a 5 são sobre um naipe, uma carta ou um valor; os 6 a 8 sobre listas
de cartas; o 9 e o 10 são extra.
Ir completando uma função de cada vez e voltar a correr: cada linha passa de `ERRADO` a `certo`.
Alguns exercícios usam funções feitas antes (o último teste do 8 usa o 6; o 9 usa o 5; o 10 usa o 3).

### Valor e tipo (`valor_e_tipo.kt`)
O programa só mostra os valores. Para confirmar um tipo, declarar um `val` com esse tipo e ver se compila:
`val a: Int? = "12".toIntOrNull()` compila; `val b: Int = "12".toIntOrNull()` não compila.
As expressões 9 a 14, 16 e 17 usam funções sobre listas (`firstOrNull`, `indexOf`, `count`, `mapIndexed`…),
que são matéria da Aula 16.

### A estação meteorológica (`exercicios_meteorologia.kt`)
Os exercícios 1 a 4 são sobre enumerados e os 5 a 7 sobre anuláveis. Os 8 a 13 usam funções sobre listas, que são
matéria da Aula 16. Nos exercícios 14 a 16 faz-se à mão o que a biblioteca já faz, sem usar a função da biblioteca.
Ir completando uma função de cada vez e voltar a correr: cada linha passa de `ERRADO` a `certo`.
Alguns exercícios usam funções feitas antes (o 6 usa o 3; o 11 usa o 2 e o 5; nos extra, o 17 pode usar o 6 e o 18 o 1).
