# 🏦 SimpleBank

O **SimpleBank** é um sistema bancário em **Java** executado via linha de comando (terminal). O projeto foi desenvolvido com foco em **Programação Orientada a Objetos (POO)**, validação de regras de negócio e boas práticas de documentação em **Javadoc**.

---

## 🚀 Funcionalidades

- 👤 **Cadastro de Usuário:** Criação de conta com nome, CPF e definição de senha.
- 💰 **Consulta de Saldo:** Exibição do saldo disponível após validação de senha.
- 💸 **Transferências via PIX:** Envio de valores para chaves PIX com verificação de saldo.
- 💵 **Saque:** Operação de retirada de valores atualizando o saldo disponível.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java
- **Paradigma:** Orientação a Objetos
- **Documentação:** Javadoc
- **Entrada/Saída:** `java.util.Scanner` e `System.out.printf`

---

## 📂 Estrutura do Projeto

```text
SimpleBank/
├── Banco.java     # Regras de negócio das operações (PIX e Saque)
├── Conta.java     # Entidade que armazena saldo e senha
├── Usuario.java   # Dados cadastrais do cliente
└── Main.java      # Ponto de entrada e menu interativo no terminal
⚙️ Como Executar
Clone o repositório:

Bash
git clone [https://github.com/ValcyrJunio/SimpleBank](https://github.com/ValcyrJunio/SimpleBank)
Navegue até a pasta do projeto:

Bash
cd SimpleBank
Compile os arquivos Java:

Bash
javac SimpleBank/*.java
Execute a aplicação:

Bash
java SimpleBank.Main