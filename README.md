# Sistema de Folha de Pagamento em Java

## Descrição

Este projeto é um **sistema simples de folha de pagamento**, desenvolvido na linguagem **Java**, com o objetivo de cadastrar funcionários e calcular informações relacionadas ao salário de acordo com o cargo.

O sistema utiliza **Programação Orientada a Objetos (POO)** para organizar o código, separando regras gerais de funcionários e regras específicas de cada cargo.

---

## Funcionalidades

O sistema permite:

* Cadastrar **Gerente**
* Cadastrar **Assistente**
* Exibir **informações do funcionário**
* Aplicar **regras de cálculo diferentes para cada cargo**
* Encerrar o programa através do menu

---

## Menu do Sistema

Ao iniciar o programa, o usuário verá o seguinte menu:

```
1 - Gerente
2 - Assistente
3 - Opção vazia
4 - Sair
```

Cada opção executa uma funcionalidade específica.

---

## Regras de Negócio

### Gerente

O gerente possui:

* Salário base
* Percentual de bônus

O sistema calcula automaticamente o **valor do bônus** e o **salário total**.

---

### Assistente

O assistente possui uma regra baseada em:

* Horas trabalhadas
* Cálculo de salário baseado nas horas

---

### Opção 3

Esta vazio para caso outro cargo seja colocado.

---

### Opção 4

Encerra o sistema.

---

## Estrutura do Projeto

O projeto é dividido nas seguintes classes:

### Main

Classe responsável por:

* Iniciar o sistema
* Exibir o menu
* Controlar a execução do programa

---

### Funcionarios

Classe base que contém informações comuns dos funcionários, como:

* Nome
* Dados do funcionário
* Métodos gerais de cadastro

---

### Gerente

Classe que **herda de Funcionarios** e implementa:

* Cadastro de salário
* Cálculo de bônus
* Exibição das informações completas do gerente

---

### Assistente

Classe que **herda de Funcionarios** e implementa:

* Cadastro de salário
* Cálculo baseado em horas trabalhadas

---

## Tratamento de Erros

O sistema utiliza **tratamento de exceções (`try-catch`)** para evitar falhas quando o usuário digita dados inválidos.

Caso seja digitado um valor que não seja numérico no menu, o sistema exibirá uma mensagem solicitando a entrada correta.

---

## Conceitos Utilizados

Este projeto utiliza diversos conceitos de programação, como:

* Programação Orientada a Objetos
* Herança
* Encapsulamento
* Uso de Scanner para entrada de dados
* Estruturas de repetição (`while`)
* Estruturas condicionais (`switch`)
* Tratamento de exceções
