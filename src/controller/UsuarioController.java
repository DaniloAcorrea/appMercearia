package controller;

import dao.UsuarioDAO;
import model.Usuario;

public class UsuarioController {
    private final UsuarioDAO usuarioDAO;

    public UsuarioController() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public boolean autenticar(String usuario, String senha) {
        return usuarioDAO.autenticar(usuario, senha);
    }
}
