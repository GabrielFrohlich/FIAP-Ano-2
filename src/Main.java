import entity.usuarios.PessoaFisica;
import entity.usuarios.PessoaJuridica;
import entity.usuarios.Usuario;
import exception.NotValidIdentityException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cadastro de Usuário ===");
        System.out.println("1 - Pessoa Física");
        System.out.println("2 - Pessoa Jurídica");
        System.out.print("Escolha o tipo de usuário: ");
        int tipo = sc.nextInt();

        sc.nextLine();

        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            Usuario usuario = null;

            if (tipo == 1) {
                System.out.print("CPF (###.###.###-## ou apenas números): ");
                String cpf = sc.nextLine();
                usuario = new PessoaFisica(1, nome, email, senha, cpf);

            } else if (tipo == 2) {
                System.out.print("CNPJ (##.###.###/####-## ou apenas números): ");
                String cnpj = sc.nextLine();
                System.out.print("Razão Social: ");
                String razao = sc.nextLine();
                usuario = new PessoaJuridica(2, nome, email, senha, cnpj, razao);
            } else {
                System.out.println("Opção inválida.");
                return;
            }

            System.out.println("\n✅ Usuário criado com sucesso: " + usuario.getNome());

            System.out.print("\nDigite novamente a identidade para autenticação: ");
            String identidade = sc.nextLine();
            System.out.print("Digite a senha: ");
            String senhaTeste = sc.nextLine();

            if (usuario.autenticar(identidade, senhaTeste)) {
                System.out.println("🔐 Autenticação bem-sucedida!");
            } else {
                System.out.println("❌ Falha na autenticação.");
            }

        } catch (NotValidIdentityException e) {
            System.err.println("⚠️ Erro: " + e.getMessage());
        }

        sc.close();
    }
}