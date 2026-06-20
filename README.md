# 📝 TaskManager – Gerenciador de Tarefas (Console)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)

O **TaskManager** é um sistema de gerenciamento de tarefas executado diretamente no terminal. Desenvolvido em Java, o projeto foi criado para consolidar os pilares fundamentais da **Programação Orientada a Objetos (POO)**.

---

## 🚀 Funcionalidades

- **Criar Tarefas:** Adicione novas tarefas com título e descrição.
- **Tarefas Prioritárias:** Opção de categorizar tarefas por nível de prioridade.
- **Listar Tarefas:** Exibição organizada de todas as tarefas cadastradas, mostrando IDs e status.
- **Concluir Tarefas:** Altere o status de uma tarefa de *Pendente* para *Concluída* utilizando o ID.
- **Remover Tarefas:** Exclua tarefas do sistema.

---

## 🧠 Conceitos de POO Aplicados

- **Encapsulamento:** Uso de atributos `private` protegidos por métodos `getters` e `setters`.
- **Herança:** A classe `TarefaPrioritaria` herda as características da classe base `Tarefa`.
- **Polimorfismo:** Sobrescrita do método `toString()` para renderizar de forma personalizada as tarefas comuns e prioritárias dentro da mesma lista.
---

## 📁 Estrutura do Projeto

O código está organizado seguindo o padrão de pacotes para melhor separação de responsabilidades:

```text
src/
├── app/
│   └── Main.java               # Interface de texto e menu interativo
├── controller/
│   └── TaskManager.java        # Regras de negócio e gerenciamento da lista
└── model/
    ├── Tarefa.java            # Classe base da entidade
    └── TarefaPrioritaria.java # Subclasse com regras de prioridade

```

---

## 🛠️ Como Executar o Projeto

### Pré-requisitos

Você vai precisar de:

* **JDK 17** ou superior instalado.
* Uma IDE de sua preferência (como o **NetBeans**, IntelliJ ou VS Code).

### Passo a Passo

1. Clone este repositório na sua máquina:
```bash
git clone https://github.com/saraferreira10/TaskManager.git

```


2. Abra o projeto na sua IDE.
3. Execute o arquivo `Main.java` localizado no pacote `app`.

---

## ⚙️ Exemplo de Uso (Menu)

```text
===== GERENCIADOR DE TAREFAS =====
1. Criar nova tarefa
2. Listar tarefas
3. Marcar tarefa como concluída
4. Remover tarefa
5. Sair
Escolha uma opção: 

```

---

Desenvolvido com ☕ por [Sara Ferreira](https://github.com/saraferreira10/)

```
