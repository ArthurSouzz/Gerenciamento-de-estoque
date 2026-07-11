import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Funcionario responsavel:");
        System.out.println("Digite o nome do Funcionario :");
        String nomef = sc.nextLine();
        System.out.println("Digite a idade do Funcionario :");
        int idade = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite o cargo do Funcionario :");
        String cargo = sc.nextLine();
        System.out.println("Digite o salario do Funcionario :");
        double salario = sc.nextDouble();
        sc.nextLine();
        Funcionario f1 = new Funcionario(nomef, idade, cargo, salario);

        System.out.println("===Registro de Produtos===");
        System.out.println("digite a quantidade de produtos que deseja cadastrar:");
        int q = sc.nextInt();
        sc.nextLine();
        Produto[] produtos = new Produto[q];
        for (int i = 0; i < produtos.length; i++) {
            System.out.println("===Cadastro do produto " + (i + 1) + "===");
            System.out.println("Digite o nome do produto :");
            String nome = sc.nextLine();
            System.out.println("Digite o preço do produto :");
            double preco = sc.nextDouble();
            System.out.println("Digite a quantidade do produto :");
            int quantidade = sc.nextInt();
            sc.nextLine();
            System.out.println("Digite a categoria do produto :");
            String categoria = sc.nextLine();
            produtos[i] = new Produto(nome, preco, quantidade, categoria);
        }
        int opc = -1;
        while (opc != 0) {
            System.out.println("==============================");
            System.out.println("SISTEMA DA LOJA");
            System.out.println("==============================");
            System.out.println("1 - Listar produtos");
            System.out.println("2 - Pesquisar produto pelo nome");
            System.out.println("3 - Mostrar quantidade de produtos cadastrados");
            System.out.println("4 - Exibir dados do funcionário responsável");
            System.out.println("5 - Mostrar produto com maior preço");
            System.out.println("6 - Mostrar quantos produtos pertencem a determinada categoria");
            System.out.println("7 - Alterar preço de um produto Pesquisando pelo nome");
            System.out.println("0 - Encerrar");
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc) {
                case 1:
                    System.out.println("===LISTA DE PRODUTOS===");
                    for (Produto p : produtos) {
                        p.exibirDados();
                        System.out.println("--------------------");
                    }
                    break;
                case 2:
                    System.out.println("Digite o nome do produto que deseja pesquisar:");
                    String pesquisaProduto = sc.nextLine();
                    System.out.println("===RESULTADO DA PESQUISA===");
                    boolean encontrado = false;
                    int count = 1;
                    for (int i = 0; i < produtos.length; i++) {
                        Produto p = produtos[i];
                        if (count == produtos.length && !p.getNome().equals(pesquisaProduto) && encontrado == false) {
                            System.out.println("Produto não encontrado");
                            
                        } else if (p.getNome().equals(pesquisaProduto)) {
                            p.exibirDados();
                            encontrado = true;
                        }
                        count++;
                    }

                    break;
                case 3:
                    System.out.println("===QUANTIDADE DE PRODUTOS CADASTRADOS===");
                    System.out.println("Total de produtos cadastrados: " + produtos.length);
                    break;
                case 4:
                    System.out.println("===DADOS DO FUNCIONÁRIO RESPONSÁVEL===");
                    f1.exibirDados();
                    break;
                case 5:
                    System.out.println("===PRODUTO COM MAIOR PREÇO===");
                    Produto produtoMaiorPreco = produtos[0];
                    for (Produto p : produtos) {
                        if (p.getPreco() > produtoMaiorPreco.getPreco()) {
                            produtoMaiorPreco = p;
                        }
                    }
                    produtoMaiorPreco.exibirDados();
                    break;
                case 6:
                    System.out.println("Digite a categoria que deseja pesquisar:");
                    String pesquisaCategoria = sc.nextLine();
                    System.out.println("===RESULTADO DA PESQUISA POR CATEGORIA===");
                    int countCategoria = 1;
                    boolean encontra = false;
                    int countencontrado = 0;
                    for (int i = 0; i < produtos.length; i++) {
                        Produto p = produtos[i];
                        if (countCategoria == produtos.length && !p.getCategoria().equals(pesquisaCategoria)
                                && encontra == false) {
                            System.out.println("Nenhum produto encontrado nessa categoria");

                        } else if (p.getCategoria().equals(pesquisaCategoria)) {
                            p.exibirDados();
                            countencontrado ++;
                            encontra = true;
                        }
                        countCategoria++;

                    }
                    System.out.println(
                            "quantidae de de produtos na categoria " + pesquisaCategoria + ": " + countencontrado);
                    break;
                case 7:
                    System.out.println("Digite o nome do produto que deseja mudar o preço:");
                    String pesquisaPreco = sc.nextLine();
                    System.out.println("Digite o novo preço do produto:");
                    double novoPreco = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("===RESULTADO DA PESQUISA===");
                    int countpreco = 1;
                    boolean encontrar = false;
                    for (int i = 0; i < produtos.length; i++) {
                        Produto p = produtos[i];
                        if (countpreco == produtos.length && !p.getNome().equals(pesquisaPreco) && encontrar == false) {
                            System.out.println("Produto não encontrado");
                        } else if (p.getNome().equals(pesquisaPreco)) {
                            p.setPreco(novoPreco);
                            System.out.println("Preço atualizado com sucesso");
                            p.exibirDados();
                            encontrar = true;

                        }
                        countpreco++;
                    }
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }

        sc.close();
    }
}