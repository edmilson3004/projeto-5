import java.util.Scanner;

public class ValidadorDeSenhaBugado {

    public static void main(String[] args) {
        // A senha correta que está "salva" no sistema.
        String senhaCorreta = "java123";

        // Usamos o Scanner para simular a entrada do usuário.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a senha: ");
        String senhaDigitada = scanner.nextLine();

        System.out.println("\n--- Verificando a senha ---");

        // BUG: Usar o operador '==' para comparar o conteúdo de Strings.
        // Em Java, '==' compara se as duas variáveis apontam para o MESMO objeto na memória,
        // e não se o conteúdo delas é o mesmo.
        if (senhaDigitada == senhaCorreta) {
            System.out.println("Resultado: ACESSO CONCEDIDO!");
        } else {
            System.out.println("Resultado: ACESSO NEGADO!");
        }

        scanner.close();
    }
}