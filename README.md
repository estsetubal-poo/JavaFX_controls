### exemplo de JavaFX usando containers and controls
Estude o código disponibilizado e execute a aplicação explorando o seu funcionamento.

## Exercício — Melhorar o menu `Edit`

Pretende-se melhorar a aplicação JavaFX, acrescentando funcionalidades ao menu **Edit**.

O menu deverá permitir limpar campos específicos do formulário, repor o formulário completo e remover o último registo criado.

---

## 1 — Representar a nova árvore do menu

Represente a estrutura completa do `MenuBar`, incluindo o novo menu **Edit**.
---

## 2 — Construir o menu `Edit`

Na classe `MainWindow`, altere o método responsável por criar o `MenuBar`.

Crie os seguintes objetos:

```java


MenuItem clearNameItem = new MenuItem("Clear Name");
MenuItem clearMessageItem = new MenuItem("Clear Message");
MenuItem resetFormItem = new MenuItem("Reset Form");
MenuItem deleteLastItem = new MenuItem("Delete Last Registration");
```

Depois, adicione os `MenuItem` ao menu `Edit`.

---


## 3 — Associar eventos aos `MenuItem`

Cada opção do menu `Edit` deve chamar um método privado da classe `MainWindow`.

Associe os eventos da seguinte forma:

```java
clearNameItem.setOnAction(event -> handleClearName());
clearMessageItem.setOnAction(event -> handleClearMessage());
resetFormItem.setOnAction(event -> handleClear());
deleteLastItem.setOnAction(event -> handleDeleteLastRegistration());
```

---

## 4- Implementar os métodos privados

Implemente os seguintes métodos na classe `MainWindow`:

```java
private void handleClearName()
```

Deve limpar apenas o campo do nome.

```java
private void handleClearMessage()
```

Deve limpar apenas a área da mensagem.

```java
private void handleClear()
```

Deve limpar todos os campos do formulário.

```java
private void handleDeleteLastRegistration()
```

Deve remover o último registo da coleção de registos, caso exista pelo menos um registo.

Depois de remover o registo, deve atualizar o `Label` que apresenta o número total de registos.

---

## Resultado esperado

Ao terminar o exercício:

* o menu **Edit** aparece na barra de menus;
* cada opção do menu executa uma ação diferente;
* os eventos dos `MenuItem` chamam métodos privados;
* a coleção de registos é atualizada corretamente;
* o número total de registos apresentado na interface é atualizado.


