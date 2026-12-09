import java.util.Scanner;

public class ProcessadorDeDadosCSV {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite produtos seguindo um padrão com ; ou , no final de cada palavra.");
        String linhaDigitada = sc.nextLine();
        processarProdutos(linhaDigitada);
        sc.close();

    }
    public static void processarProdutos(String linha) {
        String[] dados = linha.split(";");
        String nome = dados[0].trim().toUpperCase();
        String preco = dados[1].trim();
        String categoria = dados[2].trim().toUpperCase();
        String status = dados[3].trim().toLowerCase();

        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$" + preco);
        System.out.println("Categoria: " + categoria);
        System.out.println("Status: " + status);
    }
}
