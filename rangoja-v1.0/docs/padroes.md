# Padrões de Projeto - RangoJá

## 1. Singleton

**Problema:** o sistema precisa gerar números únicos para os pedidos. Se cada classe tivesse seu próprio contador, poderia repetir números.

**Como foi usado:** a classe `GeradorIdentificadoresPedido` possui construtor privado e uma única instância. O método `getInstance()` retorna essa instância. O contador gera códigos como `PED-000001`.

**Classes participantes:**
- `GeradorIdentificadoresPedido`: mantém a instância e gera os códigos.
- `IdentificadorPedido`: interface usada para pedir um novo código.
- `CriadorPedido`: recebe o gerador pelo construtor.
- `Main`: obtém a instância e entrega aos criadores.

**Risco e cuidado:** Singleton pode criar uma dependência global difícil de testar. Para evitar isso, somente a classe `Main` chama `getInstance()`. As outras classes recebem a interface `IdentificadorPedido` pelo construtor.

**Alternativa descartada:** criar um contador separado em cada fábrica. Isso poderia gerar números repetidos entre os canais.

Diagrama: `diagrama-singleton.puml`.

## 2. Factory Method

**Problema:** pedidos feitos pelo aplicativo, balcão e telefone têm regras diferentes. No balcão não existe entrega e no telefone existe uma taxa de atendimento.

**Como foi usado:** `CriadorPedido` possui o método `criarPedido()`. Cada classe filha define como o pedido daquele canal será criado.

**Classes participantes:**
- `CriadorPedido`: classe base.
- `CriadorPedidoAplicativo`: cria pedido do aplicativo.
- `CriadorPedidoBalcao`: cria pedido do balcão sem entrega.
- `CriadorPedidoTelefone`: cria pedido por telefone com taxa de atendimento.
- `Pedido`: objeto criado pelas fábricas.

**Alternativa descartada:** usar um `switch` em uma única classe para escolher o tipo de pedido. Com as subclasses, cada canal fica responsável por sua própria regra.

Diagrama: `diagrama-factory-method.puml`.

## 3. Abstract Factory

**Problema:** cada provedor de pagamento precisa ter seu processador, comprovante e validador antifraude. Os componentes de um provedor devem ser usados juntos.

**Como foi usado:** a interface `FabricaPagamento` define a criação dos três componentes. `PagFacilFactory` e `BancoDoValeFactory` criam suas próprias famílias.

**Classes participantes:**
- `FabricaPagamento`: interface das fábricas.
- `PagFacilFactory` e `BancoDoValeFactory`: fábricas concretas.
- `ProcessadorPagamento`, `GeradorComprovante` e `ValidadorAntifraude`: interfaces dos componentes.
- Classes `PagFacil...` e `BancoDoVale...`: implementações dos componentes de cada provedor.
- `ServicoPagamento`: usa os componentes criados pela fábrica.

**Alternativa descartada:** criar os componentes diretamente dentro de `ServicoPagamento` usando condicionais. Isso deixaria o serviço dependente dos provedores e poderia misturar componentes diferentes.

Os pagamentos e as validações são apenas simulações para o trabalho.

Diagrama: `diagrama-abstract-factory.puml`.

## Diagrama geral

O arquivo `diagrama-classes.puml` mostra as classes principais do projeto.

## Escopo

Esta entrega implementa RF01 a RF05 e os três padrões criacionais solicitados: Singleton, Factory Method e Abstract Factory. Os padrões das próximas entregas não fazem parte desta etapa.
