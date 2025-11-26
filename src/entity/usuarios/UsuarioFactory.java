package entity.usuarios;

import entity.usuarios.Usuario;

public class UsuarioFactory {

    public static Usuario criarUsuario(int id, String nome, String email, String senhaHash, String cpf) {
        return new PessoaFisica(id, nome, email, senhaHash, cpf);
    }

    public static Usuario criarUsuario(int id, String nome, String email, String senhaHash, String cnpj, String razaoSocial) {
        return new PessoaJuridica(id, nome, email, senhaHash, cnpj, razaoSocial);
    }
}