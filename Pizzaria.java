import java.util.ArrayList;
import java.util.List;

public class Pizzaria {
    private List<Pedido> pedidos;
    private Cardapio cardapio;

    public Pizzaria() {
        this.pedidos = new ArrayList<>();
        this.cardapio = new Cardapio();
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public Cardapio getCardapio() {
        return cardapio;
    }

    public void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }
}