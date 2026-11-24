# Imagens e texto na CanvasLib: o herói

Um projeto do Kotlin Toolchain, adaptado do projeto Hero do Prof. Pedro Pereira: um herói anda numa grelha de
8 × 6 células, comandado pelas setas. Serve para ver duas funções da CanvasLib: desenhar **uma parte** de uma imagem
e escrever **texto** na área de desenho. No Trabalho 3, os aliens e a nave também são partes de um ficheiro de
imagens, e a pontuação é texto.

Esta matéria não tem slides. O projeto usa a CanvasLib das Aulas 11 e 12 e o que foi dado até à Aula 15:
organização em vários ficheiros e testes (Aula 13), anuláveis (Aula 14) e enumerados (Aula 15).

| Pasta / ficheiro | Contém |
|---|---|
| `src/Grid.kt` | As dimensões da grelha e o desenho das linhas |
| `src/Cell.kt` | `Cell` (linha e coluna), o enumerado `Dir` (as 4 direções e as suas setas), `dirOf` e `moveTo` |
| `src/Actor.kt` | `Actor` (célula e direção), `spriteOf` (o nome da parte do `hero.png`) e o desenho da personagem parada |
| `src/Hero.kt` | `Hero` (personagem e passo da animação), o enumerado `Anim`, a animação e o desenho do herói a andar |
| `src/Game.kt` | `Game` (o herói e os passos que já deu) e o desenho com a contagem em texto |
| `src/main1.kt` … `src/main5.kt` | Um programa por etapa (ver «As etapas») |
| `test/HeroTest.kt` | 11 testes das regras (setas, movimento, partes da imagem, animação, contagem) |
| `resources/hero.png` | As imagens do herói |
| `module.yaml`, `kotlin`, `kotlin.bat` | A configuração do projeto, com a CanvasLib, e os scripts do Kotlin Toolchain |

## Uma parte de uma imagem

O `hero.png` tem 144 × 192 píxeis: 12 imagens de 48 × 48, em 4 linhas e 3 colunas.

| Linha | y no ficheiro | O herói virado para |
|---|---|---|
| 0 | 0 | baixo |
| 1 | 48 | a esquerda |
| 2 | 96 | a direita |
| 3 | 144 | cima |

As colunas 0, 1 e 2 (x = 0, 48 e 96) têm os três passos de andar; a coluna 1 é também a do herói parado.

Para desenhar só uma parte, junta-se ao nome do ficheiro uma barra vertical e o x, o y, a largura e a altura dessa
parte, contados dentro do ficheiro:

```kotlin
arena.drawImage("hero|48,0,48,48", x, y, CELL_SIDE, CELL_SIDE)
```

- `hero` é o nome do ficheiro sem a extensão (a CanvasLib acrescenta `.png`). O ficheiro está na pasta `resources/`.
- `48,0,48,48` escolhe a imagem da coluna 1 e da linha 0: o herói parado, virado para baixo.
- `x` e `y` são o canto superior esquerdo onde se desenha, na área de desenho.
- Os dois últimos argumentos são o tamanho com que se desenha: a imagem de 48 × 48 fica ampliada para a célula de 64 × 64.

O nome é uma `String`, por isso pode ser calculado. A função `spriteOf`, no `Actor.kt`, calcula-o a partir da coluna
e da linha:

```kotlin
fun spriteOf(col: Int, row: Int) =
	"hero|${col * SPRITE_SIDE},${row * SPRITE_SIDE},$SPRITE_SIDE,$SPRITE_SIDE"
```

A linha é o `ordinal` da direção: o enumerado `Dir` está declarado pela ordem das linhas do `hero.png`
(`DOWN`, `LEFT`, `RIGHT`, `UP`). A coluna é o passo da animação: a propriedade `frame` do enumerado `Anim`.

## Escrever texto

```kotlin
fun drawText(x: Int, y: Int, txt: String, color: Int = BLACK, fontSize: Int? = null)
```

- `x` e `y` são o canto **inferior** esquerdo do texto: o `y` é a linha onde assentam as letras, e não o topo.
- Sem `fontSize`, a CanvasLib usa o último tamanho que foi usado (32 na primeira vez).

No `Game.kt`, a contagem fica numa faixa por baixo da grelha:

```kotlin
drawText(TEXT_X, TEXT_Y, "Passos: ${g.moves}", WHITE, FONT_SIZE)
```

## As etapas

Cada etapa é um programa com o seu `main` e acrescenta uma coisa à anterior. Em todas há um só `var`.

| Programa | O que acrescenta |
|---|---|
| `main1.kt` | A grelha e uma parte do `hero.png`, ampliada para o tamanho de uma célula |
| `main2.kt` | `Cell` e as setas: `dirOf` devolve a direção da seta, ou `null` se a tecla não for uma seta; o herói não sai da grelha |
| `main3.kt` | `Actor`: a imagem muda com a direção (`spriteOf` com o `ordinal`); na borda, o herói só se vira |
| `main4.kt` | `Hero`: o herói anda de célula em célula em 3 imagens, uma a cada `ANIM_PERIOD` ms (`onTimeProgress`); enquanto anda, ignora as setas |
| `main5.kt` | `Game`: o herói e a contagem dos passos, escrita com `drawText` |

## Como abrir e correr

No IntelliJ: `File → Open` e escolher a pasta `Aula15-Hero` (a pasta que tem o `module.yaml`).

- **Cada etapa:** botão ▶ junto ao `fun main` do `mainN.kt` dessa etapa. Clicar na janela antes de usar as setas.
- **Os testes:** botão ▶ junto a `class HeroTest` (corre todos) ou junto a cada `@Test` (corre só esse).

**Atenção:** guardar o projeto numa pasta **sem acentos** no caminho (por exemplo, não dentro de uma pasta `Programação`).
Com acentos, o programa compila mas não arranca.

Da linha de comandos, dentro da pasta do projeto, indica-se a etapa pelo nome do ficheiro com maiúscula e `Kt`:
`.\kotlin.bat run --main-class=Main3Kt`. Só `.\kotlin.bat run` não serve, porque há 5 `main` e nenhum ficheiro
`main.kt`. Os testes: `.\kotlin.bat test`.

## Desafios

1. **Sem valores mágicos.** Mudar o `CELL_SIDE` para 48 e o `COLS` para 10 e correr outra vez a etapa 5.
   A grelha, o herói e o texto ajustam-se sem mudar mais nada? E os testes, continuam a passar?
2. **A direção em texto.** Na etapa 5, escrever também a direção do herói (`DOWN`, `LEFT`…) à direita da contagem,
   noutra cor e com letras mais pequenas. Depois, tirar o `FONT_SIZE` da chamada que escreve a contagem:
   com que tamanho fica a contagem, e porquê?
3. **Dar a volta.** Mudar o `Cell.moveTo` para que o herói, ao sair por um lado da grelha, entre pelo outro
   (como o quadrado do `teclado.kt` da Aula 12). Que testes deixam de passar? Corrigi-los.
4. **Respirar.** Parado, o herói alterna entre as imagens das colunas 0 e 2 a cada segundo, sem sair da célula.
   Que informação tem de passar a fazer parte do estado?
