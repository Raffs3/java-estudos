import java.util.Scanner;

public class AnalisadorDeMensagem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva sua mensagem: ");
        String mensagemUsuario = sc.nextLine();

        int quantidadeCaracteresMsg = mensagemUsuario.length();
        System.out.println("Quantidade de caracteres: " + quantidadeCaracteresMsg);

        boolean analisarMensagem = validarMensagem(mensagemUsuario);
        if (!analisarMensagem) {
            System.out.println("Mensagem limpa");
        }
        else {
            System.out.println("\nErro!\n");
        }

        sc.close();
    }

    public static boolean validarMensagem(String mensagemChecada) {
        String textoMinusculo = mensagemChecada.toLowerCase();
        boolean contemUrgente = textoMinusculo.contains("urgente");
        boolean contemSpam = textoMinusculo.contains("spam");


        if (contemSpam || contemUrgente) {
            System.out.println("Mensagem censurada por violar diretrizes de nossa plataforma.");
            String mensagemCensurada = textoMinusculo.replace("urgente", "***").replace("spam", "***");
            System.out.println(mensagemCensurada);
            return true;
        }
        return false;
    }
}