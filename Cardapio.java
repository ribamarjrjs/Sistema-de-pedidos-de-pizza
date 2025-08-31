import java.util.ArrayList;
import java.util.List;

public class Cardapio {
    private List<Pizza> pizzasDisponiveis;

    public Cardapio() {
        this.pizzasDisponiveis = new ArrayList<>();
        // Adicionando pizzas ao cardápio com preços fixos
        pizzasDisponiveis.add(new Pizza("Mussarela", "média", null, 30.00));
        pizzasDisponiveis.add(new Pizza("Calabresa", "média", null, 35.00));
        pizzasDisponiveis.add(new Pizza("Pepperoni", "média", null, 40.00));
        pizzasDisponiveis.add(new Pizza("Frango com Catupiry", "média", null, 45.00));
        pizzasDisponiveis.add(new Pizza("Portuguesa", "média", null, 42.00));
        pizzasDisponiveis.add(new Pizza("Vegetariana", "média", null, 38.00));
    }

    public void exibirCardapio() {
        System.out.println("\n--- Cardápio ---");
        for (int i = 0; i < pizzasDisponiveis.size(); i++) {
            Pizza pizza = pizzasDisponiveis.get(i);
            System.out.printf("%d. %s (R$ %.2f)\n", (i + 1), pizza.getSabor(), pizza.getPreco());
        }
    }

    public Pizza getPizzaPorIndice(int indice) {
        if (indice > 0 && indice <= pizzasDisponiveis.size()) {
            return pizzasDisponiveis.get(indice - 1);
        }
        return null;
    }
}