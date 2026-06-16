# Sistema de Gestão de Chamados - Princípios GRASP

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Conceito](https://img.shields.io/badge/Design_Patterns-GRASP-blue?style=for-the-badge)

Este repositório contém uma aplicação prática em Java desenvolvida para consolidar o entendimento dos princípios de design de software **GRASP** (*General Responsibility Assignment Software Patterns*).

---

# Informações do Aluno
* **Autor:** Isaac Barbosa da Silva  
* **Instituição:** Universidade Católica de Brasília (UCB)  
* **Contexto:** Atividade prática de Programação Orientada a Objetos 

---

#Objetivo do Projeto

O sistema simula uma **Gestão de Chamados Técnicos** (abertura de tickets de manutenção para infraestrutura ou sistemas), focado em aplicar a correta delegação de responsabilidades arquiteturais, priorizando o **Baixo Acoplamento** e a **Alta Coesão**.

---

# Padrões GRASP Aplicados

O projeto foi estruturado utilizando dois padrões essenciais estudados em aula:

# 1. Padrão Controller (Controlador)
* **Onde está no código:** Classe `SistemaChamadosController`.
* **Justificativa:** A interface que interage com o usuário (simulada na classe `Main`) não conversa diretamente com a lógica de negócio ou com a entidade `Chamado`. Ela delega todas as ações para o `SistemaChamadosController`. Esse isolamento impede que o sistema fique acoplado e garante que cada classe cuide apenas do que lhe cabe.

# 2. Padrão Creator (Criador)
* **Onde está no código:** Método `abrirNovoChamado()` na classe `SistemaChamadosController`.
* **Justificativa:** O princípio *Creator* determina que uma classe deve criar outra se ela a "contém ou agrega". Como o controlador é o responsável por armazenar e gerenciar a lista de chamados ativos, faz total sentido que ele próprio instancie o objeto `Chamado`, em vez de receber uma instância pronta de fora.

---

# Organização do Código

Toda a lógica está centralizada de forma simples para fins de avaliação:
* `src/Main.java`: Contém a classe de domínio (`Chamado`), o controlador do sistema (`SistemaChamadosController`) e o ponto de entrada principal (`Main`) para simulação das chamadas.
