# Aula 12 — CanvasLib: interação

Exemplos e exercícios para acompanhar a Aula 12: reagir ao rato (`onMouseDown`, `onMouseMove`, `mouse`),
ao teclado (`onKeyPressed`) e ao tempo (`onTime`, `onTimeProgress`), com o estado do programa num único `var`.

| Ficheiro | Demonstra |
|---|---|
| `rato.kt` | `onMouseDown` (um carimbo em cada clique e o `MouseEvent` na consola) e `onMouseMove` (arrastar com o botão premido desenha; mexer sem o botão não desenha). Sem estado |
| `teclado.kt` | `onKeyPressed` e o que chega em cada `KeyEvent` (na consola); as setas e o Esc pelo `code`, as letras pelo `char`; um quadrado guardado num único `var` (as setas mexem-no e, se sair por um lado, entra pelo outro) |
| `tempo.kt` | `onTimeProgress` (uma barra que cresce com o tempo decorrido `tm`), `onTime` (passados 5 segundos), `TimerCtrl.stop` e a propriedade `mouse` lida dentro do temporizador |
| `bola.kt` | O exemplo final dos slides: a bola anda sozinha e reflete nas paredes, vai para onde se clica e muda de raio com `r` e `R`. Um único `var`; só o temporizador desenha |
| `exercicios_estado.kt` | Exercícios para completar (marcados com `TODO`): as funções que dão o estado seguinte de um ponto com rasto. O `main` mostra o esperado e o obtido e depois abre a janela |
| `exercicios_seguir_refletir.kt` | Mais exercícios para completar (marcados com `TODO`): uma imagem que segue o rato sem sair da área e caixas que refletem nas paredes. O `main` mostra o esperado e o obtido e depois abre a janela |
| `face.png` | A imagem usada em `exercicios_seguir_refletir.kt` (64 × 64, a mesma da Aula 11) |

## Como correr
No IntelliJ, num projeto com a CanvasLib (como na Aula 11): copiar o conteúdo de um ficheiro para o ficheiro
que tem o `main` e correr. **Um ficheiro de cada vez:** todos têm um `main` e vários declaram valores com os
mesmos nomes (`WIDTH`, `HEIGHT`, …), por isso não podem estar juntos na pasta `src/` do mesmo projeto.
Para os exercícios `exercicios_seguir_refletir`, o `face.png` tem de estar na pasta `resources/` do projeto.

Na linha de comandos é preciso o ficheiro da biblioteca, `CanvasLib-jvm-1.0.2.jar`, na mesma pasta dos `.kt`
(no IntelliJ não, porque o `module.yaml` já o vai buscar). Descarrega-se do Maven Central:
<https://repo1.maven.org/maven2/io/github/palex65/CanvasLib-jvm/1.0.2/CanvasLib-jvm-1.0.2.jar>

Depois, compilar cada ficheiro para uma pasta diferente e correr a partir desta pasta, onde também está o `face.png`.
O nome da classe é o do ficheiro com a **1.ª letra em maiúscula** e `Kt` no fim:

```
kotlinc rato.kt -cp CanvasLib-jvm-1.0.2.jar -d rato
kotlin -cp "rato;CanvasLib-jvm-1.0.2.jar" RatoKt

kotlinc teclado.kt -cp CanvasLib-jvm-1.0.2.jar -d teclado
kotlin -cp "teclado;CanvasLib-jvm-1.0.2.jar" TecladoKt

kotlinc tempo.kt -cp CanvasLib-jvm-1.0.2.jar -d tempo
kotlin -cp "tempo;CanvasLib-jvm-1.0.2.jar" TempoKt

kotlinc bola.kt -cp CanvasLib-jvm-1.0.2.jar -d bola
kotlin -cp "bola;CanvasLib-jvm-1.0.2.jar" BolaKt

kotlinc exercicios_estado.kt -cp CanvasLib-jvm-1.0.2.jar -d exercicios
kotlin -cp "exercicios;CanvasLib-jvm-1.0.2.jar" Exercicios_estadoKt

kotlinc exercicios_seguir_refletir.kt -cp CanvasLib-jvm-1.0.2.jar -d seguir
kotlin -cp "seguir;CanvasLib-jvm-1.0.2.jar" Exercicios_seguir_refletirKt
```

(No macOS e no Linux, separar com `:` em vez de `;`.)

Para as teclas chegarem ao programa, a janela tem de estar selecionada: clicar nela antes de premir as teclas.

## Exercícios
As funções a completar não desenham: recebem um estado e devolvem outro, por isso testam-se na consola, sem janela.

### O ponto com rasto (`exercicios_estado.kt`)
O estado é um `World` com um ponto (`Dot`: posição e deslocamento) e o rasto (as últimas posições).
Ir completando uma função de cada vez e voltar a correr: cada linha passa de `ERRADO` a `certo`.
Quando estiverem todas certas, o ponto anda sozinho e ressalta nas paredes; as teclas `w`, `a`, `s`, `d` mudam
a direção, o espaço para-o e um clique aponta-o para o sítio do clique.

### Seguir o rato e refletir nas paredes (`exercicios_seguir_refletir.kt`)
O estado é uma `Scene` com o canto superior esquerdo da cara (`Point`) e as caixas (`Box`: canto, lado, cor e
deslocamento). Os exercícios 1 a 4 põem a cara a seguir o rato sem sair da área; os exercícios 5 a 7 põem as caixas
a andar na horizontal e a refletir nas paredes da esquerda e da direita, cada uma à sua velocidade.
Como nos outros exercícios, cada linha passa de `ERRADO` a `certo`. Quando estiverem todas certas, a cara segue
o rato e as caixas andam.

## Desafios
1. No `rato.kt`, ao arrastar depressa ficam falhas entre os pontos. Desenhar antes uma linha (`drawLine`) desde
   a posição anterior do rato até à atual. O que passa a ser preciso guardar?
2. No `bola.kt`, se clicarmos junto ao topo, a bola fica meio fora da área. Alterar o programa para que isso não aconteça
   (o `limitTo` dos exercícios de seguir o rato ajuda).
3. Nos exercícios do ponto com rasto (depois de resolvidos), pôr o espaço a alternar entre parar e continuar na mesma direção.
   Que informação tem de passar a fazer parte do estado?
4. Nos exercícios de seguir o rato e refletir (depois de resolvidos), pôr um clique a trocar o sentido de todas as caixas.
