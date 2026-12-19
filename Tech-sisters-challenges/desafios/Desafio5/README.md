
<p align="center">
  <img src="https://img.shields.io/badge/comunidade-Tech%20Sisters-7c3aed?style=flat-square" alt="comunidade Tech Sisters">
  <img src="https://img.shields.io/badge/linguagem-Java-5b21b6?style=flat-square&logo=openjdk&logoColor=white" alt="linguagem Java">
  <img src="https://img.shields.io/badge/nivel-Intermediário-a78bfa?style=flat-square" alt="nivel Intermediário">
</p>

<p align="center">
  <sub><a href="../../README.md">← Voltar ao repositório</a></sub>
</p>

---

## Enunciado

> Desafio proposto pela comunidade **Tech Sisters** (Desafio #05 — Controle do Consumo de Energia).

Pratique laços de repetição, validação de dados, funções e estruturas condicionais.

Uma residência deseja acompanhar seu consumo diário de energia durante alguns dias. Solicite a quantidade de dias que serão analisados e o consumo de cada dia em kWh. Calcule o consumo total e a média diária. Use uma função para calcular a média e informe se o consumo médio ficou acima de um limite estabelecido pelo usuário (peça para o usuário informar o limite).

> **Obs.:** não aceite quantidades de dias inválidas nem consumos negativos.

**Critérios**

1. Solicitar a quantidade de dias (não aceitar números ≤ 0).
2. Solicitar o consumo de cada dia em kWh (não aceitar consumos negativos).
3. Utilizar uma função para calcular a média diária do consumo.
4. Comparar a média obtida com o limite definido pelo usuário e exibir se ficou acima ou dentro do limite.

**Casos de teste**

* **Caso 1**
    * Entrada: `Dias: 3 | Consumos: 10 kWh, 12 kWh, 14 kWh | Limite diário: 11 kWh`
    * Saída: `Consumo Total: 36 kWh | Média Diária: 12 kWh`
    * `Atenção: O consumo médio diário (12 kWh) ficou ACIMA do limite estipulado (11 kWh).`
* **Caso 2**
    * Entrada: `Dias: 2 | Consumos: 8, 10 kWh | Limite: 10 kWh`
    * Saída: `Consumo Total: 18 kWh | Média: 9.0 kWh - Parabéns: consumo médio DENTRO do limite.`
* **Caso 3**
    * Entrada: `Dias: -1 ou Consumo: -5 kWh`
    * Saída: `Entrada inválida! Informe dias maiores que 0 e consumos não negativos.`

