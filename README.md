# Gestao de Pedidos - Estrutura e Funcionamento

Projeto Java de console desenvolvido para demonstrar a estrutura e o funcionamento de um sistema simples de gestao de pedidos.

## Sobre o projeto

O sistema simula o cadastro de usuarios envolvidos em uma operacao de pedidos, como clientes, restaurantes e entregadores. A implementacao tambem demonstra conceitos de programacao orientada a objetos e uso de estruturas de dados.

## Funcionalidades

- Cadastro de clientes
- Cadastro de restaurantes
- Cadastro de entregadores
- Cadastro de itens de cardapio para restaurantes
- Listagem dos dados cadastrados
- Representacao de pedidos com itens e status

## Conceitos utilizados

- Classes e objetos
- Heranca
- Encapsulamento
- Polimorfismo
- Listas com `ArrayList`
- Fila com `Queue` e `LinkedList`
- Interacao pelo terminal com `Scanner`

## Estrutura

```text
seminario/
  Cliente.java
  Entregador.java
  ItemCardapio.java
  Main.java
  Pedido.java
  Restaurante.java
  Usuario.java
```

## Requisitos

- Java JDK 17 ou superior

## Como executar

Na raiz do projeto, compile os arquivos Java:

```bash
javac seminario/*.java
```

Depois execute a classe principal:

```bash
java seminario.Main
```

## Menu principal

Ao iniciar o programa, o menu permite cadastrar clientes, restaurantes e entregadores. Os dados ficam armazenados em memoria durante a execucao.

## Autor

CorreaDev04
