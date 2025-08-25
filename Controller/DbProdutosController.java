package com.mariaeduarda.controleestoque.Controller;

import android.content.Context;

import com.mariaeduarda.controleestoque.DB.DbProdutos;
import com.mariaeduarda.controleestoque.Model.Produto;

import java.util.List;

public class DbProdutosController {

    private final DbProdutos db;

    public DbProdutosController(Context context) {
        this.db= new DbProdutos(context);
    }

    // Inserir produto
    public boolean inserir(Produto produto) {
        long id = db.inserirProduto(produto);
        return id != -1L;
    }

    // Obter todos os produtos
    public List<Produto> listarTodos() {
        return db.getTodosProdutos();
    }

    // Atualizar produto
    public boolean atualizar(Produto produto) {
        return db.atualizarProduto(produto) > 0;
    }

    // Deletar produto
    public boolean deletar(int id) {
        return db.deletarProduto(id) >= 1;
    }
}