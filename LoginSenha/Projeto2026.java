package LoginSenha;

import java.util.Scanner;

public class Projeto2026 {
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String usuario;
        int senha;
        int tentativas = 3;

        do {
            System.out.print("Digite o usuário: ");
            usuario = sc.nextLine();

            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
            sc.nextLine();

            tentativas--;

            if (!usuario.equals("admin") || senha != 1234) {
                System.out.println("Login incorreto!");
                System.out.println("Tentativas restantes: " + tentativas);
            }

        } while ((!usuario.equals("admin") || senha != 1234) && tentativas > 0);

        if (usuario.equals("admin") && senha == 1234) {
            System.out.println("Login efetuado com sucesso!");
        } else {
            System.out.println("Bloqueado! Contate a administração.");
        }

        sc.close();
    }
} 
