# Socket-Cliente-Servidor — Estudo de Conexões e Funcionamento do Spring

Este projeto é uma **simulação de uma API REST** usando **Java puro**, com o objetivo de estudar:

- Conexões via **Socket**
- Dispatcher e roteamento de requisições
- Uso de **anotações customizadas** (@MiniController, @MiniGet, @MiniPost)
- Comportamento interno de frameworks como **Spring**

> ⚠️ Este projeto **não usa Spring nem banco de dados**. Todos os dados são mantidos em memória durante a execução do servidor.

---

## Estrutura do Projeto

### Como Funciona

1. **Servidor (Servidor.java)**:
    - Abre uma porta (8080) para receber conexões via Socket
    - Recebe requisições no formato:  
      
      `<MÉTODO>;<ROTA>;<DADOS_OPCIONAIS>`
      Ex: `POST;/clientes/criar;{"nome":"Ana"}`
      
    - Envia a requisição para o **MiniDispatcher**, que descobre o método certo através de **Reflection** e **anotações customizadas**
    - Retorna a resposta para o cliente

2. **Cliente (ClienteApp.java)**:
    - Conecta no servidor via Socket
    - Envia requisições e recebe respostas
    - Simula chamadas de API REST de forma simples

3. **Controllers e Anotações**:
    - @MiniController("/clientes") → define a rota base da classe
    - @MiniPost("/criar") → define método que atende POST
    - @MiniGet("/listar") → define método que atende GET
    - Dispatcher usa clazz.getAnnotation(...) e Method.invoke(...) para executar métodos dinamicamente

4. **Serviço e Model**:
    - ClienteService mantém os dados **em memória**, simulando um banco
    - Cliente é a classe modelo com id e nome

---

## O que este projeto mostra

- Como **Sockets** funcionam para comunicação entre cliente e servidor
- Como **Spring descobre e chama métodos** usando **anotações + Reflection**
- Como implementar um **dispatcher simples** que mapeia rotas e métodos
- Como manter **estado em memória** para simular dados sem banco
- Conceito de **API REST** de forma prática
