import java.util.Scanner;

public class Produtos {

    private static int quantidadeProduto;

    private static Scanner sc = new Scanner(System.in);


    public static void numeroProdutos(int qntp) {
        quantidadeProduto = qntp;
    }

    public static void cadastrarProdutos() {


        String[] p = new String[quantidadeProduto];
        for (int i = 0; i < p.length; i++) {
            System.out.println("Digite o nome do produto " + (i + 1));
            p[i] = sc.nextLine();
        }

        System.out.println("Produtos cadastrados:");
        for (String produto : p) {
            System.out.println(produto);
        }
    }

    public static void precoCompra() {

        double[] p = new double[quantidadeProduto];
        for (int i = 0; i < p.length; i++) {
            System.out.println("Digite o preço de compra do produto " + (i + 1));
            p[i] = sc.nextDouble();
        }

        System.out.println("Valor cadastrados:");
        for (double valor : p) {
            System.out.println(valor);
        }
    }

    public static void precoVenda() {

        double[] p = new double[quantidadeProduto];
        for (int i = 0; i < p.length; i++) {
            System.out.println("Digite o preço de venda do produto " + (i + 1));
            p[i] = sc.nextDouble();
        }

        System.out.println("Valor cadastrados:");
        for (double valor : p) {
            System.out.println(valor);
        }
    }
}
