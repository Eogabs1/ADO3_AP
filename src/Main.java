import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String opcao = null;
//
//            System.out.println("""
//                Escolha uma das opções abaixo
//
//                1- Total vendido a cada dia da semana
//                2- Média diaria
//                3- Dia com maior e menor venda
//                4- Custo de cada produto
//                5- Margem de lucro da semana
//                6- Sair
//
//                """);
//            opcao = sc.next();
//
//            switch (opcao){
//                case "1":
//                case "2":
//                case "3":
//                case "4":
//                case "5":
//                case "6":
//                default:
//            }
//
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de produtos");
        int qntp = sc.nextInt();
        Produtos.numeroProdutos(qntp);
        Produtos.cadastrarProdutos();
        Produtos.precoCompra();
        Produtos.precoVenda();


        }
    }

