# Aula 13 — Organização de código e testes

Exercícios para acompanhar a Aula 13: dividir um programa por vários ficheiros, declarações `private`,
comentários de documentação (`/** … */`) e testes automáticos (`@Test` e `assertEquals`).

| Pasta / ficheiro | Contém |
|---|---|
| `elevador/` | Um projeto do Kotlin Toolchain com o elevador de um prédio. Para já, o código está todo num ficheiro, para organizar; tem testes que falham, para corrigir, e testes por escrever. Os exercícios e a forma de abrir o projeto estão no `README.md` da pasta |
| `perguntas_organizacao_testes.md` | 8 perguntas para responder no papel, sem computador, sobre um projeto com dois ficheiros (um depósito de água): `private`, testes que passam ou falham, casos-limite, juntar valores numa `data class`, top-down e bottom-up |

## Como abrir o elevador
No IntelliJ: `File → Open` e escolher a pasta `elevador` (a pasta que tem o `module.yaml`).
Os botões ▶ junto ao `fun main` e junto a `class ElevatorTest` correm o programa e os testes.

**Atenção:** o projeto tem de estar numa pasta **sem acentos** no caminho (por exemplo, não dentro de uma pasta
`Programação`). Com acentos, o programa compila mas não arranca.
