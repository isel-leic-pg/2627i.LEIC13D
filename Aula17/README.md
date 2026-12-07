# Aula 17 — Pesquisa e recursividade

Exemplos e exercícios para acompanhar a Aula 17: procurar um valor numa lista (pesquisa sequencial e pesquisa
binária, que só funciona em listas ordenadas) e funções recursivas, que se chamam a si próprias.

| Ficheiro | Demonstra |
|---|---|
| `pesquisa.kt` | `indexOf` e `in`; pesquisa sequencial numa lista qualquer e numa lista ordenada; pesquisa binária com `while` e recursiva; o estado de cada volta da pesquisa binária; a binária numa lista desordenada |
| `recursividade.kt` | Caso base e caso recursivo: o fatorial, a soma de uma lista a partir de uma posição e a pesquisa sequencial recursiva; as chamadas encadeadas do fatorial; o que acontece sem caso base |
| `exercicios_pesquisa_recursividade.kt` | Exercícios para completar (marcados com `TODO`) sobre uma biblioteca: o catálogo (códigos por ordem crescente) e as requisições da semana; 9 exercícios e 2 extra; o `main` mostra o esperado e o obtido |

## Como correr
Compilar com `kotlinc` e depois executar com `kotlin`. O nome da classe é o do
ficheiro com a **1.ª letra em maiúscula** e `Kt` no fim (sensível a maiúsculas):

```
kotlinc pesquisa.kt
kotlin PesquisaKt

kotlinc recursividade.kt
kotlin RecursividadeKt

kotlinc exercicios_pesquisa_recursividade.kt
kotlin Exercicios_pesquisa_recursividadeKt
```

No IntelliJ, um ficheiro de cada vez: todos têm um `main`.

Nos exemplos, as linhas comentadas que acabam em «não compila» ou «termina com …» mostram os erros: tirar o `//`,
correr, ver a mensagem e voltar a pôr o `//`.

## Exercícios
Os exercícios 1 a 3 são de pesquisa sequencial (nas requisições), os 4 a 6 de pesquisa binária (no catálogo,
que está ordenado) e os 7 a 9 de recursividade; o 10 e o 11 são extra.
Nos exercícios 7 a 11, as funções são recursivas: começar pelo caso base e não usar ciclos.
Ir completando uma função de cada vez e voltar a correr: cada linha passa de `ERRADO` a `certo`.
O exercício 3 usa a função do exercício 2; o 11 é o 5 escrito de forma recursiva.
