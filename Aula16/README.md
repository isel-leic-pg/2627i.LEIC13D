# Aula 16 — Funções sobre listas

Exemplos e exercícios para acompanhar a Aula 16: as funções da biblioteca para agregar, perguntar, procurar,
trabalhar com a posição e criar listas, e como se fazem algumas delas à mão, com um `for`.

| Ficheiro | Demonstra |
|---|---|
| `agregar_perguntar.kt` | Contar com um ciclo e com `count { }`; `sum`, `average`, `count`, `sumOf`; `any`, `all`, `none`, `in`, `contains`; as nossas `mySum` e `myAny` |
| `procurar.kt` | `indexOf`, `indexOfFirst`, `firstOrNull`, `find`, `maxOrNull`, `minOrNull`; o `?:`; a nossa `myMaxOrNull` e a tabela de estado dela; as versões sem `OrNull`, que terminam o programa |
| `com_indice.kt` | `forEachIndexed`, `mapIndexed`, `filterIndexed`; o mesmo com um `for` sobre `indices`; as nossas `myMapIndexed` e `myFilterIndexed` |
| `criar_listas.kt` | `List(n) { }`, `map` sobre um intervalo, a nossa `makeList`; `reversed`, `joinToString`, `take` e `drop` |
| `pauta.kt` | Exemplo integrador: uma pauta na consola, com uma lista de alunos, e a mesma pauta com a lista vazia |
| `exercicios_funcoes_listas.kt` | Exercícios para completar (marcados com `TODO`) sobre um treino de corrida: os tempos de cada volta, em segundos; 15 exercícios e 2 extra; o `main` mostra o esperado e o obtido |

## Como correr
Compilar com `kotlinc` e depois executar com `kotlin`. O nome da classe é o do
ficheiro com a **1.ª letra em maiúscula** e `Kt` no fim (sensível a maiúsculas):

```
kotlinc agregar_perguntar.kt
kotlin Agregar_perguntarKt

kotlinc procurar.kt
kotlin ProcurarKt

kotlinc com_indice.kt
kotlin Com_indiceKt

kotlinc criar_listas.kt
kotlin Criar_listasKt

kotlinc pauta.kt
kotlin PautaKt

kotlinc exercicios_funcoes_listas.kt
kotlin Exercicios_funcoes_listasKt
```

No IntelliJ, um ficheiro de cada vez: todos têm um `main`.

Nos exemplos, as linhas comentadas que acabam em «não compila» ou «termina com …» mostram os erros: tirar o `//`,
correr, ver a mensagem e voltar a pôr o `//`.

## Exercícios
Os tempos estão numa `List<Int>`, pela ordem das voltas: a volta 1 está no índice 0.
Nos exercícios 1 a 11 usam-se as funções da biblioteca indicadas em cada um, sem ciclos.
Nos exercícios 12 a 17 faz-se à mão, com um `for`, o que uma função da biblioteca já faz (sem a usar); o 16 e o 17 são extra.
Ir completando uma função de cada vez e voltar a correr: cada linha passa de `ERRADO` a `certo`.
O exercício 11 usa a função do exercício 1.
