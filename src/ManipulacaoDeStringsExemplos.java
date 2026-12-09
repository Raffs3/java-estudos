import java.util.Arrays;

public class ManipulacaoDeStringsExemplos {
    public static void main(String[] args) {

            // Criação e Concatenação
            String texto = "  Aprendendo Java na Prática!  ";
            String nome = "Maria";
            String saudacao = "Olá, " + nome + "!"; // Concatenação com '+'
            String saudacaoFormat = String.format("Olá, %s! Bem-vinda.", nome); // Formatação

            // Tamanho da string
            int tamanho = texto.length(); // Conta todos os caracteres (incluindo espaços)

            // Acesso a caracteres e Fatiamento (Substring)
            String palavra = "Programação";
            char primeiraLetra = palavra.charAt(0); // 'P'
            char ultimaLetra = palavra.charAt(palavra.length() - 1); // 'o'
            String fatia = palavra.substring(0, 7); // "Program" (do índice 0 até o 6)

            // Invertendo uma string usando StringBuilder
            String invertida = new StringBuilder(palavra).reverse().toString(); // "oãçamargorP"

            // Remoção de espaços extras
            String limpo = texto.trim(); // Remove espaços do início e do fim (strip() também funciona no Java 11+)
            String limpoEsq = texto.stripLeading(); // Remove espaços apenas da esquerda (Java 11+)
            String limpoDir = texto.stripTrailing(); // Remove espaços apenas da direita (Java 11+)

            // 5. Alteração de Caixa (Maiúsculas e Minúsculas)
            String maiusculo = limpo.toUpperCase();
            String minusculo = limpo.toLowerCase();

            // 6. Busca e Comparação
            int posicao = limpo.indexOf("Java"); // Retorna o índice onde começa (11) ou -1 se não achar
            boolean existe = limpo.contains("Java"); // Retorna true ou false
            boolean saoIguais = "Java".equals("java"); // false (diferencia maiúsculas)
            boolean iguaisIgnorandoCaixa = "Java".equalsIgnoreCase("java"); // true

            // 7. Substituição
            String novoTexto = limpo.replace("Java", "Python"); // Troca uma palavra/caractere por outro

            // 8. Divisão e Junção (Split e Join)
            String[] listaPalavras = limpo.split(" "); // Quebra a string em um Array usando o espaço
            String textoUnido = String.join("-", listaPalavras); // Une o array usando '-' como separador

            // 9. Verificações (Retornam true ou false)
            boolean comecaCom = limpo.startsWith("Aprendendo"); // Verifica o início
            boolean terminaCom = limpo.endsWith("!"); // Verifica o fim
            boolean estaVazia = "".isEmpty(); // Verifica se tem tamanho 0
            boolean soEspacos = "   ".isBlank(); // Verifica se está vazia ou só tem espaços (Java 11+)

            // Exibindo os resultados no console
            System.out.println("Original: '" + texto + "'");
            System.out.println("Limpo: '" + limpo + "'");
            System.out.println("Maiúsculo: " + maiusculo);
            System.out.println("Invertido: " + invertida);
            System.out.println("Substituído: " + novoTexto);
            System.out.println("Array (split): " + Arrays.toString(listaPalavras));
            System.out.println("Unido (join): " + textoUnido);
        }
    }