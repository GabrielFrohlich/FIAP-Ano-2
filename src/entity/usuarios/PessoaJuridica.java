package entity.usuarios;

import entity.usuarios.Usuario;

import exception.NotValidIdentityException;

public class PessoaJuridica extends Usuario {
    private String cnpj;
    private String razaoSocial;

    public PessoaJuridica(int id, String nome, String email, String senhaHash, String cnpj, String razaoSocial) {
        super(id, nome, email, senhaHash);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    @Override
    public boolean autenticar(String identidade, String senhaHash) {
        return this.cnpj.equals(identidade) && this.senhaHash.equals(senhaHash);
    }

    private boolean validarCnpj(String cnpj) {
        if (cnpj == null) return false;

        String regex = "^(\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}|\\d{14})$";

        return cnpj.matches(regex);
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }


    public void setCnpj(String cnpj) {
        if (!validarCnpj(cnpj)) {
            throw new NotValidIdentityException("CNPJ inválido: " + cnpj);
        }
        this.cnpj = cnpj;
    }


    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
}
