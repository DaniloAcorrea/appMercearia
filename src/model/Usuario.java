package model;

import java.util.Objects;

public class Usuario {
    private Integer id;
    private String Usuario;
    private String Senha;

    public Usuario(Integer id, String Usuario, String Senha) {
        this.id = id;
        this.Usuario = Usuario;
        this.Senha = Senha;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String username) {
        this.Usuario = username;
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String Senha) {
        this.Senha = Senha;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id) &&
                Objects.equals(Usuario, usuario.Usuario) &&
                Objects.equals(Senha, usuario.Senha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, Usuario, Senha);
    }
}
