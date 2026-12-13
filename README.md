# RangoJá – Entrega 1

**Disciplina:** 55PPR – Padrões de Projeto  
**Curso:** Engenharia de Software – UDESC CEAVI

## Autor

Marcelo Trindade Estrela

## Sobre o projeto

O RangoJá é um sistema de pedidos e delivery criado para simular o funcionamento de uma plataforma de pedidos para restaurantes. A ideia é permitir o cadastro de restaurantes e seus produtos, a criação de pedidos por diferentes canais de venda e a realização de pagamentos.

## Funcionamento do sistema

Nesta primeira etapa, o sistema permite cadastrar restaurantes e itens do cardápio, criar pedidos e calcular seus valores. Também é possível fazer pedidos pelo aplicativo, pelo balcão ou por telefone, respeitando as diferenças de cada canal.

A parte de pagamento foi desenvolvida com dois provedores diferentes, cada um com seus próprios componentes para processar o pagamento, gerar comprovantes e realizar a validação antifraude.

## Padrões de projeto

Durante o desenvolvimento, foram utilizados três padrões de projeto.

O Singleton foi utilizado na geração dos números dos pedidos, garantindo que exista uma única instância responsável por essa tarefa.

O Factory Method foi aplicado na criação dos pedidos, permitindo que cada canal de venda tenha sua própria forma de criar um pedido.

Já o Abstract Factory foi utilizado na parte de pagamentos, permitindo trabalhar com diferentes provedores e seus respectivos componentes.

Na pasta `docs` estão as explicações e os diagramas desses padrões.

## Como executar

O projeto foi desenvolvido em Java 17 ou superior e pode ser executado pelo Visual Studio Code ou pelo IntelliJ IDEA.

Para executar, basta abrir a pasta do projeto, localizar o arquivo `Main.java` e clicar em Run. O programa apresenta a demonstração pelo console.

## Uso de inteligência artificial

Utilizei o ChatGPT como apoio durante o desenvolvimento, principalmente para tirar dúvidas, organizar algumas partes do código e auxiliar na documentação. O código foi revisado e testado durante a preparação da entrega.