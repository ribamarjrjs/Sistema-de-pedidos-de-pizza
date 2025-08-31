import java.util.List;

public class Pizza {
    private String sabor;
    private String tamanho;
    private List<String> ingredientesExtras;
    private double preco;

    public Pizza(String sabor, String tamanho, List<String> ingredientesExtras, double preco) {
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.ingredientesExtras = ingredientesExtras;
        this.preco = preco;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public double getPreco() {
        return preco;
    }
}