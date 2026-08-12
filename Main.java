package atividade;

public class Main {

	    public static void main(String[] args) {

	        // 1. Criando um produto
	        Produto produto = new Produto(
	            "sueter rosa",
	            "M",
	            89.90
	        );

	        // 2. Criando um cliente
	        Cliente cliente = new Cliente(
	            "rebecca",
	            "rebecca",
	            "Ouro"
	        );

	        // 3. Criando um pedido associando cliente e produto
	        Pedido pedido = new Pedido(
	            99123,
	            cliente,
	            produto
	        );

	        // 4. Imprimindo o recibo
	        pedido.imprimirRecibo();
	    }
	}

