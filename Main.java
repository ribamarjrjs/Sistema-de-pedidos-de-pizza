import java.util.*;

public class Main {
    private static Pizzaria pizzaria = new Pizzaria();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = 0;
        do {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha

                switch (opcao) {
                    case 1:
                        criarPedido();
                        break;
                    case 2:
                        removerPedido();
                        break;
                    case 3:
                        exibirPedidos();
                        break;
                    case 4:
                        System.out.println("Saindo do sistema.");
                        break;
                    case 5:
                        alterarPedido();
                        break;
                    case 6:
                        gerarRelatorio();
                        break;
                    case 7:
                        calcularFrete();
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // Limpa o buffer do scanner
                opcao = 0;
            }
        } while (opcao != 4);
    }

    private static void exibirMenu() {
        System.out.println("\n--- Sistema de Pedidos de Pizza ---");
        System.out.println("1. Criar pedido");
        System.out.println("2. Remover pedido");
        System.out.println("3. Exibir pedidos");
        System.out.println("4. Sair");
        System.out.println("5. Alterar pedido");
        System.out.println("6. Gerar relatório");
        System.out.println("7. Calcular frete");
    }

    private static void criarPedido() {
        System.out.println("--- Criar Novo Pedido ---");
        System.out.print("Nome do cliente: ");
        String nomeCliente = scanner.nextLine();
        System.out.print("Endereço do cliente: ");
        String enderecoCliente = scanner.nextLine();
        System.out.print("Telefone do cliente: ");
        String telefoneCliente = scanner.nextLine();

        Cliente cliente = new Cliente(nomeCliente, enderecoCliente, telefoneCliente);
        List<Pizza> pizzasDoPedido = new ArrayList<>();

        pizzaria.getCardapio().exibirCardapio();
        char continuar = 's';
        while (continuar == 's') {
            System.out.print("Digite o número da pizza que deseja adicionar: ");
            int numeroPizza = scanner.nextInt();
            Pizza pizzaEscolhida = pizzaria.getCardapio().getPizzaPorIndice(numeroPizza);
            if (pizzaEscolhida != null) {
                pizzasDoPedido.add(pizzaEscolhida);
                System.out.printf("Pizza de %s adicionada ao pedido.\n", pizzaEscolhida.getSabor());
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.print("Deseja adicionar mais uma pizza? (s/n): ");
            scanner.nextLine();
            continuar = scanner.nextLine().toLowerCase().charAt(0);
        }

        Pedido novoPedido = new Pedido(cliente, pizzasDoPedido);
        pizzaria.adicionarPedido(novoPedido);
        System.out.println("Pedido criado com sucesso! ID do pedido: " + novoPedido.getId());
    }

    private static void removerPedido() {
        System.out.print("Digite o ID do pedido que deseja remover: ");
        String idPedido = scanner.nextLine();
        boolean removido = pizzaria.getPedidos().removeIf(p -> p.getId().equals(idPedido));
        if (removido) {
            System.out.println("Pedido removido com sucesso.");
        } else {
            System.out.println("Pedido não encontrado.");
        }
    }

    private static void exibirPedidos() {
        if (pizzaria.getPedidos().isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }

        System.out.println("--- Todos os Pedidos ---");
        for (Pedido pedido : pizzaria.getPedidos()) {
            System.out.println("ID do Pedido: " + pedido.getId());
            System.out.println("Cliente: " + pedido.getCliente().getNome());
            System.out.println("Pizzas:");
            for (Pizza pizza : pedido.getPizzas()) {
                System.out.printf("  - %s (R$ %.2f)\n", pizza.getSabor(), pizza.getPreco());
            }
            System.out.printf("Valor Total: R$ %.2f\n", pedido.getValorTotal());
            System.out.println("-------------------------");
        }
    }

    private static void alterarPedido() {
        System.out.print("Digite o ID do pedido ou o nome do cliente para alterar: ");
        String identificador = scanner.nextLine();

        Pedido pedidoParaAlterar = null;
        for (Pedido p : pizzaria.getPedidos()) {
            if (p.getId().equals(identificador) || p.getCliente().getNome().equalsIgnoreCase(identificador)) {
                pedidoParaAlterar = p;
                break;
            }
        }

        if (pedidoParaAlterar != null) {
            System.out.println("Pedido encontrado. O que você deseja fazer?");
            System.out.println("1 - Adicionar pizza");
            System.out.println("2 - Remover pizza");
            System.out.println("3 - Alterar sabor de uma pizza");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    pizzaria.getCardapio().exibirCardapio();
                    System.out.print("Digite o número da pizza que deseja adicionar: ");
                    int numeroPizza = scanner.nextInt();
                    Pizza pizzaEscolhida = pizzaria.getCardapio().getPizzaPorIndice(numeroPizza);
                    if (pizzaEscolhida != null) {
                        pedidoParaAlterar.getPizzas().add(pizzaEscolhida);
                        System.out.printf("Pizza de %s adicionada com sucesso ao pedido.\n", pizzaEscolhida.getSabor());
                    } else {
                        System.out.println("Opção inválida. Tente novamente.");
                    }
                    break;
                case 2:
                    System.out.println("Pizzas no pedido:");
                    for (int i = 0; i < pedidoParaAlterar.getPizzas().size(); i++) {
                        System.out.println((i + 1) + " - " + pedidoParaAlterar.getPizzas().get(i).getSabor());
                    }
                    System.out.print("Digite o número da pizza a ser removida: ");
                    int indexRemover = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (indexRemover >= 0 && indexRemover < pedidoParaAlterar.getPizzas().size()) {
                        pedidoParaAlterar.getPizzas().remove(indexRemover);
                        System.out.println("Pizza removida com sucesso!");
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;
                case 3:
                    System.out.println("Pizzas no pedido:");
                    for (int i = 0; i < pedidoParaAlterar.getPizzas().size(); i++) {
                        System.out.println((i + 1) + " - " + pedidoParaAlterar.getPizzas().get(i).getSabor());
                    }
                    System.out.print("Digite o número da pizza para alterar o sabor: ");
                    int indexAlterar = scanner.nextInt() - 1;
                    scanner.nextLine();
                    if (indexAlterar >= 0 && indexAlterar < pedidoParaAlterar.getPizzas().size()) {
                        System.out.print("Digite o novo sabor: ");
                        String novoSaborPizza = scanner.nextLine();
                        pedidoParaAlterar.getPizzas().get(indexAlterar).setSabor(novoSaborPizza);
                        System.out.println("Sabor alterado com sucesso!");
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } else {
            System.out.println("Pedido não encontrado.");
        }
    }

    private static void gerarRelatorio() {
        double faturamentoTotal = 0.0;
        Map<String, Integer> saboresMaisPedidos = new HashMap<>();
        Map<String, Map<String, Integer>> conexoesSabores = new HashMap<>();

        for (Pedido pedido : pizzaria.getPedidos()) {
            faturamentoTotal += pedido.getValorTotal();

            List<String> saboresNoPedido = new ArrayList<>();
            for (Pizza pizza : pedido.getPizzas()) {
                String sabor = pizza.getSabor();
                saboresNoPedido.add(sabor);
                saboresMaisPedidos.put(sabor, saboresMaisPedidos.getOrDefault(sabor, 0) + 1);
            }

            for (int i = 0; i < saboresNoPedido.size(); i++) {
                for (int j = i + 1; j < saboresNoPedido.size(); j++) {
                    String sabor1 = saboresNoPedido.get(i);
                    String sabor2 = saboresNoPedido.get(j);

                    conexoesSabores.putIfAbsent(sabor1, new HashMap<>());
                    conexoesSabores.get(sabor1).put(sabor2, conexoesSabores.get(sabor1).getOrDefault(sabor2, 0) + 1);

                    conexoesSabores.putIfAbsent(sabor2, new HashMap<>());
                    conexoesSabores.get(sabor2).put(sabor1, conexoesSabores.get(sabor2).getOrDefault(sabor1, 0) + 1);
                }
            }
        }

        System.out.println("\n--- Relatório de Vendas ---");
        System.out.printf("Faturamento Total: R$ %.2f\n", faturamentoTotal);
        System.out.println("\nSabores Mais Pedidos:");
        saboresMaisPedidos.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(entry -> System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " vezes"));
        System.out.println("\n--- Conexões entre Sabores (Grafos) ---");
        conexoesSabores.forEach((sabor, conexoes) -> {
            conexoes.forEach((saborConectado, frequencia) -> {
                if (sabor.compareTo(saborConectado) < 0) {
                    System.out.println("- " + sabor + " e " + saborConectado + " foram pedidos juntos " + frequencia + " vezes.");
                }
            });
        });
    }

    private static void calcularFrete() {
        final double TAXA_POR_KM = 2.50;
        final double TAXA_POR_PIZZA = 0.75;
        
        System.out.print("Digite a distância do cliente em km: ");
        double distancia = scanner.nextDouble();
        
        System.out.print("Digite a quantidade de pizzas no pedido: ");
        int quantidadePizzas = scanner.nextInt();
        scanner.nextLine();

        double frete = (distancia * TAXA_POR_KM) + (quantidadePizzas * TAXA_POR_PIZZA);
        
        System.out.printf("O valor do frete é de: R$ %.2f\n", frete);
    }
}