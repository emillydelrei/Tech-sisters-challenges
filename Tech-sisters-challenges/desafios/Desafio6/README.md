<p align="center">
  <img src="https://img.shields.io/badge/comunidade-Tech%20Sisters-7c3aed?style=flat-square" alt="comunidade Tech Sisters">
  <img src="https://img.shields.io/badge/linguagem-Java-5b21b6?style=flat-square&logo=openjdk&logoColor=white" alt="linguagem Java">
  <img src="https://img.shields.io/badge/nivel-Intermediário-a78bfa?style=flat-square" alt="nivel Intermediário">
</p>

<p align="center">
  <sub><a href="../../README.md">← Voltar ao repositório</a></sub>
</p>

---

## Desafio 6

> Desafio proposto pela comunidade **Tech Sisters** (Desafio #06 — Validador de Senha Forte).

Pratique manipulação de strings, laços de repetição, funções e estruturas condicionais.

Crie um algoritmo/função que receba uma senha (string) e valide se ela atende aos critérios de segurança recomendados, informando detalhadamente os erros caso não seja válida.

> **Obs.:** a senha só é considerada forte/válida se atender a **todos** os critérios simultaneamente.

**Critérios**

1. Ter no mínimo 8 caracteres.
2. Ter pelo menos uma letra maiúscula (A-Z).
3. Ter pelo menos uma letra minúscula (a-z).
4. Ter pelo menos um número (0-9).
5. Ter pelo menos um caractere especial (ex.: `@`, `#`, `$`, `%`, `&`, `!`, `*`).

**Casos de teste**

* **Caso 1**
    * Entrada: `"Senha123"`
    * Saída: `INVALIDA -> Motivo: Não contém caractere especial.`
* **Caso 2**
    * Entrada: `"techsisters"`
    * Saída: `INVALIDA -> Motivo: Faltam caracteres maiúsculos, números e caracteres especiais.`
* **Caso 3**
    * Entrada: `"Code#2026"`
    * Saída: `VALIDA -> A senha atende a todos os requisitos de segurança!`