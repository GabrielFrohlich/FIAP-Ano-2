import entity.financeiro.Ativo;
import entity.financeiro.Carteira;
import entity.relatorio.RelatorioFinanceiro;
import entity.relatorio.RelatorioService;
import entity.usuarios.PessoaFisica;
import entity.usuarios.PessoaJuridica;
import entity.usuarios.UserPortfolioMap;
import entity.usuarios.UserRepository;
import entity.usuarios.Usuario;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        File arquivoInput = new File("mock_input.txt");

        Scanner sc;
        try {
            sc = new Scanner(arquivoInput);
        } catch (FileNotFoundException e) {
            System.err.println("⚠ Arquivo mock_input.txt não encontrado!");
            return;
        }

        UserRepository repo = new UserRepository();
        UserPortfolioMap userCarteiras = new UserPortfolioMap();

        System.out.println("=== Cadastro de Usuários via Arquivo ===");

        while (sc.hasNextLine()) {

            try {
                if (!sc.hasNextLine()) break;
                String tipoStr = sc.nextLine().trim();
                if (tipoStr.isEmpty()) continue;

                int tipo = Integer.parseInt(tipoStr);

                if (!sc.hasNextLine()) break;
                String nome = sc.nextLine();

                if (!sc.hasNextLine()) break;
                String email = sc.nextLine();

                if (!sc.hasNextLine()) break;
                String senha = sc.nextLine();

                Usuario usuario = null;

                if (tipo == 1) {
                    if (!sc.hasNextLine()) break;
                    String cpf = sc.nextLine();
                    usuario = new PessoaFisica(1, nome, email, senha, cpf);

                } else if (tipo == 2) {
                    if (!sc.hasNextLine()) break;
                    String cnpj = sc.nextLine();

                    if (!sc.hasNextLine()) break;
                    String razao = sc.nextLine();

                    usuario = new PessoaJuridica(2, nome, email, senha, cnpj, razao);

                } else {
                    System.err.println("⚠ Tipo inválido. Pulando...");
                    continue;
                }

                repo.adicionarUsuario(usuario);

                Carteira carteira = new Carteira();
                carteira.adicionarAtivo(new Ativo(1, "Petrobras", "PETR4", 37.50));
                carteira.adicionarAtivo(new Ativo(2, "Vale", "VALE3", 62.80));
                userCarteiras.addCarteira(usuario, carteira);

                System.out.println("Usuário lido: " + nome);

            } catch (Exception e) {
                System.err.println("⚠ Erro ao processar usuário: " + e.getMessage());
            }
        }

        sc.close();

        try {
            RelatorioService service = new RelatorioService();
            var linhasRelatorio = service.gerarLinhasRelatorio(userCarteiras.getMapa());

            RelatorioFinanceiro rf = new RelatorioFinanceiro(
                    1,
                    LocalDate.now().minusDays(7),
                    LocalDate.now(),
                    "Relatório contendo carteiras e ativos."
            );

            rf.exportarTXT(linhasRelatorio);

            System.out.println("\nRelatório final gerado ✔");

        } catch (Exception e) {
            System.err.println("Erro ao gerar relatório: " + e.getMessage());
        }
    }
}