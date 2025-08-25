package com.mariaeduarda.controleestoque.Controller;

import android.content.Context;

import com.mariaeduarda.controleestoque.DB.DbUsuario;
import com.mariaeduarda.controleestoque.Model.Usuario;

import java.util.List;

public class UsuariosController {

       private final DbUsuario db;
    public UsuariosController(Context context) {
        this.db = new DbUsuario(context);
    }

    // Inserir usuário
    public boolean inserir(Usuario usuario) {
        long id = db.inserirUsuario(usuario);
        return id != -1L;
    }

    // Listar todos os usuários
    public List<Usuario> listarTodos() {
        return db.getTodosUsuarios();
    }

    // Atualizar usuário
    public boolean atualizar(Usuario usuario) {
        return db.atualizarUsuario(usuario) > 0;
    }

    // Deletar usuário pelo ID
    public boolean deletar(int id) {
        return db.deletarUsuario(id) > 0;
    }

    // Autenticar usuário
    public boolean autenticar(String email, String senha) {
        return db.autenticar(email, senha);
    }
}