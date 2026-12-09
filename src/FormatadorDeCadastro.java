import java.util.Scanner;

public class FormatadorDeCadastro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome completo: ");
        String nomeCompleto = sc.nextLine().trim();
        int tamanhoNome = nomeCompleto.length();
        System.out.println("Tamanho do nome completo: " + tamanhoNome);
        System.out.println("Digite o seu email: ");
        String email = sc.nextLine().trim().toLowerCase();
        int tamanhoEmail = email.length();
        System.out.println("Tamanho do email: " + tamanhoEmail);

        boolean nomeCompletoValido = validarNomeCompleto(nomeCompleto);
        if (nomeCompletoValido) {
            System.out.println("Nome validado!");
        }
        else {
            System.out.println("Nome inválido!");
        }

        boolean emailValido = validarEmail(email);
        if (emailValido) {
            System.out.println("Email validado!");
        }
        else {
            System.out.println("Email inválido!");
        }
        sc.close();

    }
    public static boolean validarEmail(String emailChecado) {
        boolean contemArroba = emailChecado.contains("@");
        boolean contemPonto = emailChecado.contains(".");

        return contemArroba && contemPonto;
    }
    public static boolean validarNomeCompleto(String nomeCompletoChecado) {
        String[] palavras = nomeCompletoChecado.trim().split(" ");
        for (String palavra : palavras) {
            String primeiraLetra = palavra.substring(0,1);
            String letraMaiuscula = primeiraLetra.toUpperCase();
            if (!primeiraLetra.equals(letraMaiuscula)) {
                System.out.println("Nome ou Sobrenome do usuário sem letra maiúscula");
                return false;
            }
        }
        return true;
    }
}