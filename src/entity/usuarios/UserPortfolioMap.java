package entity.usuarios;

import entity.financeiro.Carteira;
import entity.usuarios.Usuario;

import java.util.HashMap;
import java.util.Map;

public class UserPortfolioMap {

    private Map<Usuario, Carteira> mapa = new HashMap<>();

    public void addCarteira(Usuario u, Carteira c) {
        mapa.put(u, c);
    }

    public Carteira getCarteira(Usuario u) {
        return mapa.get(u);
    }

    public Map<Usuario, Carteira> getMapa() {
        return mapa;
    }
}