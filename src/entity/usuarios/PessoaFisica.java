package entity.usuarios;

import exception.NotValidIdentityException;

public class PessoaFisica extends Usuario {
    private String cpf;

    public PessoaFisica(int id, String nome, String email, String senhaHash, String cpf) {
        super(id, nome, email, senhaHash);

        if (!validarCpf(cpf)) {
            throw new NotValidIdentityException("CPF inválido: " + cpf);
        }

        this.cpf = cpf;
    }

    @Override
    public boolean autenticar(String identidade, String senhaHash) {
        return this.cpf.equals(identidade) && this.senhaHash.equals(senhaHash);
    }

    private boolean validarCpf(String cpf) {
        if (cpf == null) return false;

        String regex = "^(\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}|\\d{11})$";

        return cpf.matches(regex);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (!validarCpf(cpf)) {
            throw new NotValidIdentityException("CPF inválido: " + cpf);
        }
        this.cpf = cpf;
    }
}
