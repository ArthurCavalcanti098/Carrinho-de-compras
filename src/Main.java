import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main() {
        ArrayList<Produto> produtos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
            System.out.println("Deseja Adicionar algum produto ao estoque? (s/n)");
            String addP = scanner.nextLine();
            addP = addP.toLowerCase();


                if (addP.equals("s")) {
                    System.out.println("Qual o nome do produto?");
                    String nomeProduto = scanner.nextLine();

                    System.out.println("Qual o valor do produto?");
                    double precoProduto = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("é um produto em liquidação, Importado ou Normal? (l/i/n)");
                    String pLOuI = scanner.nextLine();
                    pLOuI.toLowerCase();

                    if (pLOuI.equals("l")) {
                        System.out.println("Qual o valor de desconto ?");
                        double vD = scanner.nextDouble();
                        scanner.nextLine();

                        double valorDesconto = vD / 100.;

                        ProdutoLiquidacao novoProdutoLiquidado = new ProdutoLiquidacao(nomeProduto, precoProduto, valorDesconto);
                        if (!produtos.contains(novoProdutoLiquidado)) {
                            produtos.add(novoProdutoLiquidado);
                            continue;
                        } else {
                            System.out.println("Produto já existe!");
                            continue;
                        }
                    } else if (pLOuI.equals("i")) {
                        System.out.println("Qual o valor da taxa?");
                        double vT = scanner.nextDouble();
                        scanner.nextLine();

                        double valorTaxa = vT / 100.0;

                        ProdutoImportado novoProdutoImportado = new ProdutoImportado(nomeProduto, precoProduto, vT);
                        if (!produtos.contains(novoProdutoImportado)) {
                            produtos.add(novoProdutoImportado);
                            continue;
                        } else {
                            System.out.println("Produto já existe!");
                            continue;
                        }
                    } else if (pLOuI.equals("n")) {
                        Produto novoProduto = new Produto(nomeProduto, precoProduto) {
                            @Override
                            public double calcularPrecoFinal() {
                                return precoProduto;
                            }
                        };
                        if (!produtos.contains(novoProduto)) {
                            produtos.add(novoProduto);
                            continue;
                        } else {
                            System.out.println("Produto já existe!");
                            continue;
                        }
                    }else {
                        System.out.println("Resposta Inválida!");
                    }
                } else if (addP.equals("n")) {
                    break;
                }else {
                    System.out.println("Resposta inválida!");
                    continue;
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        for (Produto p : produtos) {
            System.out.println("Nome: " + p.getNome() + " | preço total: " + p.calcularPrecoFinal());
        }

        salvarProdutos(produtos, "produtos.txt");

}
    public static void salvarProdutos(ArrayList<Produto> produtos, String nomeArquivo) {
        try (FileWriter fw = new FileWriter(nomeArquivo, true);
             PrintWriter pw = new PrintWriter(fw)) {

            for (Produto p : produtos) {
                pw.println("Nome: " + p.getNome() + " | preço total: " + p.calcularPrecoFinal());
            }
            System.out.println("Produtos salvos em " + nomeArquivo);

        } catch (IOException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public static boolean existeNoArquivo(String nome, double preco, String arquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.contains("Nome: ") && linha.contains(" | preço total: ")) {
                    String[] partes = linha.split("\\|");
                    String nomeArq = partes[0].replace("Nome: ", "").trim();
                    double precoArq = Double.parseDouble(partes[1].replace("preço total: ", "").trim());
                    if (nomeArq.equals(nome) && precoArq == preco) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            // Arquivo pode não existir ainda
        }
        return false;
    }
}

