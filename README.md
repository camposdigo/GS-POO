# Mission Control AI - Modulo Java POO

Projeto Java desenvolvido para a Global Solution 2026 de Programacao Orientada a Objetos.

Esta entrega foi feita no mesmo universo do projeto principal `mission_control_ai`: a missao orbital experimental `Aquila-7`, com telemetria, alertas, propulsao e linguagem operacional inspirada no painel Mission Control AI.

## Requisitos atendidos

- Classe abstrata `ComponenteEspacial` com atributos comuns, metodos concretos e metodo abstrato.
- Interface `Sensor` implementada por sensores de temperatura, pressao e radiacao.
- Classe `DadosMissao` com atributos privados, validacoes e protecao de coordenadas por codigo.
- Classe abstrata `SistemaPropulsao` herdada por `PropulsaoQuimica` e `PropulsaoEletrica`.
- Menu interativo em `SistemaMonitoramento`, como um modulo de console do Mission Control AI.
- Alertas de sensores e combustivel com niveis ATENCAO, ALERTA e CRITICO.

## Universo usado

- Nave/missao: `Aquila-7`.
- Contexto: orbita baixa da Terra, passagem de solo, eclipse e transito SAA.
- Alertas: temperatura avionica, pressao do casco, radiacao orbital, combustivel e evento AGC 1202 simulado.
- Propulsao: motor quimico principal `P40` e motor ionico auxiliar.
- Estilo: briefing operacional de controle de missao.

## Sistema funcionando

![Sistema funcionando](screenshots/sistema-funcionando.png)

## Como executar

No terminal, dentro da pasta `projeto-espacial`:

```bash
javac *.java
java SistemaMonitoramento
```

Codigo padrao para acessar as coordenadas protegidas: `2026`.
