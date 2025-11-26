package entity.usuarios;

class Autenticacao {
    private String token2FA;
    private java.util.Date validade;

    public String gerarToken() {
        this.token2FA = "TOKEN-" + Math.random();
        this.validade = new java.util.Date(System.currentTimeMillis() + 300000); // 5 min
        return token2FA;
    }

    public boolean validar2FA(String token) {
        return token.equals(this.token2FA) && new java.util.Date().before(this.validade);
    }

    public String getToken2FA() {
        return token2FA;
    }

    public void setToken2FA(String token2FA) {
        this.token2FA = token2FA;
    }
}
