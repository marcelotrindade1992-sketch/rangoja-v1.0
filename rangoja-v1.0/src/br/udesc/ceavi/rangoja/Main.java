package br.udesc.ceavi.rangoja;

import br.udesc.ceavi.rangoja.aplicacao.ServicoPagamento;
import br.udesc.ceavi.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.rangoja.dominio.CategoriaItem;
import br.udesc.ceavi.rangoja.dominio.CatalogoRestaurantes;
import br.udesc.ceavi.rangoja.dominio.Cliente;
import br.udesc.ceavi.rangoja.dominio.ItemCardapio;
import br.udesc.ceavi.rangoja.dominio.Pedido;
import br.udesc.ceavi.rangoja.dominio.Restaurante;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.BancoDoValeFactory;
import br.udesc.ceavi.rangoja.padroes.abstractfactory.PagFacilFactory;
import br.udesc.ceavi.rangoja.padroes.factorymethod.CriadorPedido;
import br.udesc.ceavi.rangoja.padroes.factorymethod.CriadorPedidoAplicativo;
import br.udesc.ceavi.rangoja.padroes.factorymethod.CriadorPedidoBalcao;
import br.udesc.ceavi.rangoja.padroes.factorymethod.CriadorPedidoTelefone;
import br.udesc.ceavi.rangoja.padroes.singleton.GeradorIdentificadoresPedido;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Main {
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public static void main(String[] args) {
        ConfiguracaoPlataforma configuracao = ConfiguracaoPlataforma.padrao();
        GeradorIdentificadoresPedido gerador = GeradorIdentificadoresPedido.getInstance();

        CatalogoRestaurantes catalogo = new CatalogoRestaurantes();
        Restaurante restaurante = new Restaurante("Lanchonete Alto Vale", "Centro, Ibirama/SC");
        catalogo.cadastrar(restaurante);

        ItemCardapio hamburguer = new ItemCardapio("L001", "Hambúrguer", "Hambúrguer com queijo",
                new BigDecimal("28.90"), CategoriaItem.LANCHE, 18);
        ItemCardapio suco = new ItemCardapio("B001", "Suco natural", "Suco de laranja",
                new BigDecimal("9.50"), CategoriaItem.BEBIDA, 5);
        ItemCardapio batata = new ItemCardapio("A001", "Batata frita", "Porção individual",
                new BigDecimal("14.00"), CategoriaItem.ACOMPANHAMENTO, 12);

        restaurante.adicionarItem(hamburguer);
        restaurante.adicionarItem(suco);
        restaurante.adicionarItem(batata);

        System.out.println("RangoJá - Entrega 1");
        System.out.println("Restaurantes cadastrados: " + catalogo.listarTodos().size());
        System.out.println("Restaurante: " + restaurante.getNome());
        System.out.println("Cardápio:");
        for (ItemCardapio item : restaurante.getCardapio()) {
            System.out.println(item);
        }

        Cliente cliente = new Cliente("Ana Souza", "ana@email.com");

        CriadorPedido criadorApp = new CriadorPedidoAplicativo(gerador, configuracao);
        CriadorPedido criadorBalcao = new CriadorPedidoBalcao(gerador, configuracao);
        CriadorPedido criadorTelefone = new CriadorPedidoTelefone(gerador, configuracao);

        Pedido pedidoApp = criadorApp.criarPedido(cliente, restaurante);
        pedidoApp.adicionarItem(hamburguer, 1);
        pedidoApp.adicionarItem(suco, 2);

        Pedido pedidoBalcao = criadorBalcao.criarPedido(cliente, restaurante);
        pedidoBalcao.adicionarItem(batata, 1);

        Pedido pedidoTelefone = criadorTelefone.criarPedido(cliente, restaurante);
        pedidoTelefone.adicionarItem(hamburguer, 1);
        pedidoTelefone.adicionarItem(batata, 1);

        System.out.println("\nPedidos:");
        exibirPedido(pedidoApp);
        exibirPedido(pedidoBalcao);
        exibirPedido(pedidoTelefone);

        ServicoPagamento pagFacil = new ServicoPagamento(new PagFacilFactory());
        ServicoPagamento bancoDoVale = new ServicoPagamento(new BancoDoValeFactory());

        System.out.println("\nPagamentos:");
        System.out.println(pagFacil.pagar(pedidoApp));
        System.out.println(bancoDoVale.pagar(pedidoBalcao));
        System.out.println(pagFacil.pagar(pedidoTelefone));
    }

    private static void exibirPedido(Pedido pedido) {
        System.out.println("\nPedido: " + pedido.getIdentificador());
        System.out.println("Canal: " + pedido.getCanalVenda());
        System.out.println("Cliente: " + pedido.getCliente().getNome());
        for (var item : pedido.getItens()) {
            System.out.println(item.getQuantidade() + " x " + item.getItem().getNome());
        }
        System.out.println("Subtotal: " + MOEDA.format(pedido.calcularSubtotal()));
        System.out.println("Taxa de serviço: " + MOEDA.format(pedido.calcularTaxaServico()));
        System.out.println("Taxa de atendimento: " + MOEDA.format(pedido.getTaxaAtendimento()));
        System.out.println("Total: " + MOEDA.format(pedido.calcularTotal()));
        System.out.println("Tem entrega: " + (pedido.possuiEntrega() ? "Sim" : "Não"));
    }
}
