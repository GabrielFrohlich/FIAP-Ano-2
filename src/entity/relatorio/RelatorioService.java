package entity.relatorio;

import entity.financeiro.Ativo;
import entity.financeiro.Carteira;
import entity.usuarios.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RelatorioService {

    public List<String> gerarLinhasRelatorio(Map<Usuario, Carteira> mapa) {

        List<String> linhas = new ArrayList<>();

        linhas.add("=== RELATÓRIO DE USUÁRIOS E CARTEIRAS ===\n");

        for (Map.Entry<Usuario, Carteira> entry : mapa.entrySet()) {
            Usuario u = entry.getKey();
            Carteira c = entry.getValue();

            linhas.add("\n------------------------------------");
            linhas.add("Usuário: " + u.getNome());
            linhas.add("Email: " + u.getEmail());
            linhas.add("Carteira ID: " + c.getId());
            linhas.add("Ativos:");

            for (Ativo ativo : c.getAtivos()) {
                linhas.add("  - " + ativo.getSigla() + " | Preço: " + ativo.getPrecoAtual());
            }
        }

        return linhas;
    }
}