import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaProduto {
    public static void main(String[] args) {
        Scanner s = new Scanner (System.in);
        ArrayList <Produto> produtos = new ArrayList<>();
        Produto produto;
        Produto maisCaro;


        int opcao = -1 ;
        while(opcao != 6){
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto pelo nome");
            System.out.println("4 - mostrar produto mais caro");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Sair");
            opcao = s.nextInt();
            s.nextLine();

            switch (opcao){
                case 1:
                    try{
                        System.out.println("Digite o nome do produto");
                        String nome = s.nextLine();
                        System.out.println("Digite o preço do produto");
                        double preco = s.nextDouble();
                        System.out.println("Digite a quantidade do produto");
                        int quantidade = s.nextInt();

                        produto = new Produto(nome,preco,quantidade);

                        produtos.add(produto);
                    } catch (InputMismatchException e) {
                        System.out.println("Digite apenas números!");
                        s.nextLine();
                    }

                    break;

                case 2:
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                        break;
                    }

                    for (Produto p : produtos) {
                        System.out.println(p);
                    }

                case 3:
                    boolean encontrado = false;

                    System.out.print("Digite o nome do produto: ");
                    String nomeBusca = s.nextLine();

                    for (Produto p : produtos) {

                        if (nomeBusca.equalsIgnoreCase(p.getNome())) {
                            System.out.println(p);
                            encontrado = true;
                            break;
                        }

                    }

                    if (!encontrado) {
                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 4:

                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                        break;
                    }

                    try{
                        maisCaro = produtos.get(0);

                        for(int j = 0; j <produtos.size();j++){
                            if(produtos.get(j).getPreco() > maisCaro.getPreco()){
                                maisCaro = produtos.get(j);
                            }
                        }

                        System.out.println("Produto mais caro:");
                        System.out.println(maisCaro);

                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Nenhum produto cadastrado.");
                    }

                    break;

                case 5:
                    boolean remover = false;
                    System.out.println("Digite o nome do produto que queira remover");
                    String produtoRemover = s.nextLine();

                    for(int l = 0; l < produtos.size();l++){
                        if(produtoRemover.equals(produtos.get(l).getNome())){
                            produtos.remove(l);
                            remover = true;
                            System.out.println("Produto removido com sucesso!");

                        }
                        break;
                    }

                    if (!remover) {
                        System.out.println("Produto não encontrado.");
                    }


                case 6:
                    System.out.println("Saindo do programa");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }
        }
    }
}
