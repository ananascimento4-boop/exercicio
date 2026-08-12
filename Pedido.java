package atividade;

public class Pedido {
    private int numeroPedido;
    private Cliente comprador;
    private Produto item;

    public Pedido(int numeroPedido, Cliente comprador, Produto item) {
        this.numeroPedido = numeroPedido;
        this.comprador = comprador;
        this.item = item;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Cliente getComprador() {
        return comprador;
    }

    public void setComprador(Cliente comprador) {
        this.comprador = comprador;
    }

    public Produto getItem() {
        return item;
    }

    public void setItem(Produto item) {
        this.item = item;
    }

    public void imprimirRecibo() {
        System.out.println("=================================");
        System.out.println("       PEDIDO REALIZADO!");
        System.out.println("=================================");
        System.out.println("Número do pedido: " + numeroPedido);
        System.out.println("Cliente: " + comprador.getNickname());
        System.out.println("Nível VIP: " + comprador.getNivelVip());
        System.out.println("---------------------------------");
        System.out.println("Produto: " + item.getDescricao());
        System.out.println("Tamanho: " + item.getTamanho());
        System.out.printf("Preço: R$ %.2f%n", item.getPreco());
        System.out.println("=================================");
    }
}

