<div align="center">

# Novo Começo

**Espaço para novos projetos e evolução em programação**

![Status](https://img.shields.io/badge/Status-Prot%C3%B3tipo-2563EB?style=flat-square) ![Foco](https://img.shields.io/badge/Foco-Aprendizado-2563EB?style=flat-square)

</div>

---

## Visão geral

Repositório reservado para uma nova etapa de aprendizado e desenvolvimento. A proposta é organizar ideias, registrar decisões e construir projetos progressivamente, com atenção à qualidade do código e à documentação.

> **Estado atual:** primeiro protótipo de console em Java: [Gerenciador de tarefas](GerenciadorTarefas.java).

## Objetivos propostos

| Área | Direção |
| :--- | :--- |
| Fundamentos | Consolidar conhecimentos de programação e lógica. |
| Prática | Transformar conceitos em pequenos projetos. |
| Qualidade | Adotar organização, documentação e boas práticas. |
| Evolução | Registrar melhorias de forma incremental com Git. |

## Primeiro projeto: gerenciador de tarefas

O objetivo é praticar coleções, menus de console e validação de entradas. A primeira versão permite adicionar tarefas, listar as tarefas numeradas e encerrar o programa. Descrições vazias e opções inválidas são rejeitadas.

As tarefas ficam somente na memória durante a execução. Não há banco de dados nem persistência em arquivo nesta etapa.

A opção `3` marca uma tarefa como concluída; a listagem exibe `[x]` para concluídas e `[ ]` para pendentes.

## Roteiro inicial

- [x] Definir o primeiro projeto e seu objetivo.
- [x] Escolher Java, sem dependências externas.
- [x] Organizar a estrutura inicial e ignorar arquivos compilados.
- [x] Desenvolver uma primeira versão funcional.
- [x] Documentar a execução.
- [x] Permitir marcar tarefas como concluídas.
- [x] Adicionar testes automatizados dos fluxos de console.
- [ ] Implementar persistência local.

## Como executar

Com um JDK instalado, execute na raiz do repositório:

```bash
javac -encoding UTF-8 GerenciadorTarefas.java
java GerenciadorTarefas
```

Escolha `1` para adicionar, `2` para listar todas, `3` para concluir pelo número, `4` para listar apenas pendentes ou `0` para sair. A opção `4` mantém os números da lista completa: se a tarefa 1 estiver concluída e a 2 pendente, a lista filtrada continuará mostrando `2. [ ]` para a segunda tarefa.

### Como rodar os testes de console

```bash
javac -encoding UTF-8 GerenciadorTarefas.java TesteGerenciadorTarefas.java
java TesteGerenciadorTarefas
```

Os dez testes automatizados cobrem lista vazia, descrição em branco, inclusão e conclusão de tarefa, entradas inválidas, filtro sem pendências, preservação da numeração no filtro, tentativa de concluir a mesma tarefa duas vezes entrada interrompida ao concluir recuperação após selecionar números fora da lista e comandos com espaços nas bordas. O programa imprime `10 fluxos de console aprovados.` quando todos passam.

## Outros projetos

| Repositório | Conteúdo |
| :--- | :--- |
| [Java — Primeiros passos](https://github.com/paulocdsrju/aprendendo_java) | Exercícios iniciais e calculadora de IMC. |
| [Java — Laboratório de exercícios](https://github.com/paulocdsrju/Aprendendo-Java) | Algoritmos e programas de console. |
| [Dino Game](https://github.com/paulocdsrju/jogo_dino) | Protótipo de corrida infinita. |

---

<div align="center">

Desenvolvido por [Paulo César](https://github.com/paulocdsrju) · Portfólio de estudos e projetos

</div>
