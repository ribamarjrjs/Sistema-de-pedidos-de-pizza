import java.util.List;
import java.util.UUID;

public class Pedido {
    private String id;
    private Cliente cliente;
    private List<Pizza> pizzas;
    private boolean statusEntrega;

    public Pedido(Cliente cliente, List<Pizza> pizzas) {
        this.id = UUID.randomUUID().toString();
        this.cliente = cliente;
        this.pizzas = pizzas;
        this.statusEntrega = false;
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }
    
    // Método adicionado para facilitar o cálculo do faturamento
    public double getValorTotal() {
        double total = 0.0;
        for (Pizza pizza : pizzas) {
            total += pizza.getPreco();
        }
        return total;
    }
}