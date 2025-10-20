package Questao07;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

   
    class ItemPedido {
        private String nomeProduto;
        private int quantidade;
        private double precoUnitario;

        public ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double getSubtotal() {
            return quantidade * precoUnitario;
        }

        public String getNomeProduto() {
            return nomeProduto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public double getPrecoUnitario() {
            return precoUnitario;
        }
    }

    private List<ItemPedido> itens;

    public Pedido() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(String nomeProduto, int quantidade, double precoUnitario) {
        ItemPedido item = new ItemPedido(nomeProduto, quantidade, precoUnitario);
        itens.add(item);
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void mostrarResumo() {
        System.out.println("Itens do pedido:");
        for (ItemPedido item : itens) {
            System.out.println("- " + item.getNomeProduto() +
                               " | Quantidade: " + item.getQuantidade() +
                               " | Preço: R$ " + item.getPrecoUnitario() +
                               " | Subtotal: R$ " + item.getSubtotal());
        }
        System.out.println("----------------------------------");
        System.out.println("Valor total do pedido: R$ " + valorTotal());
    }

    public static void main(String[] args) {
    
        Pedido pedido = new Pedido();

        pedido.adicionarItem("Teclado", 2, 150.0);
        pedido.adicionarItem("Mouse", 1, 80.0);

        pedido.mostrarResumo();
    }
}
