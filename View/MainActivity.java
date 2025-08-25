package com.mariaeduarda.controleestoque.View;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mariaeduarda.controleestoque.Adapter.ProdutoAdapter;
import com.mariaeduarda.controleestoque.Controller.DbProdutosController;
import com.mariaeduarda.controleestoque.Model.Produto;
import com.mariaeduarda.controleestoque.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DbProdutosController dbController;
    private ProdutoAdapter adapter;
    private final List<Produto> produtos = new ArrayList<>();
    private Produto produtoEditando = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbController = new DbProdutosController(this);

        Button btnSalvar = findViewById(R.id.btnSalvar);
        EditText etNome = findViewById(R.id.etNome);
        EditText etPreco = findViewById(R.id.etPreco);
        EditText etQuantidade = findViewById(R.id.etQuantidade);
        RecyclerView rvProdutos = findViewById(R.id.rvProdutos);

        // Carrega produtos do banco
        produtos.addAll(dbController.listarTodos());

        // Configura adapter
        adapter = new ProdutoAdapter(produtos, new ProdutoAdapter.OnProdutoClickListener() {
            @Override
            public void onEditar(Produto produto) {
                editarProduto(produto);
            }

            @Override
            public void onRemover(Produto produto) {
                removerProduto(produto);
            }
        });
        rvProdutos.setLayoutManager(new LinearLayoutManager(this));
        rvProdutos.setAdapter(adapter);

        btnSalvar.setOnClickListener(v -> {
            String nome = etNome.getText().toString();
            Double preco = null;
            Integer quantidade = null;

            try {
                preco = Double.parseDouble(etPreco.getText().toString());
            } catch (NumberFormatException ignored) {}

            try {
                quantidade = Integer.parseInt(etQuantidade.getText().toString());
            } catch (NumberFormatException ignored) {}

            if (nome.isEmpty() || preco == null || quantidade == null) {
                Toast.makeText(MainActivity.this, "Preencha todos os campos corretamente", Toast.LENGTH_SHORT).show();
                return;
            }

            if (produtoEditando == null) {
                // Inserir novo produto
                Produto novoProduto = new Produto(0, nome, preco, quantidade);
                boolean sucesso = dbController.inserir(novoProduto);
                if (sucesso) {
                    produtos.add(novoProduto);
                    adapter.notifyItemInserted(produtos.size() - 1);
                }
            } else {
                // Atualizar produto existente
                produtoEditando.setNome(nome);
                produtoEditando.setPreco(preco);
                produtoEditando.setQuantidade(quantidade);

                boolean sucesso = dbController.atualizar(produtoEditando);
                if (sucesso) {
                    int index = produtos.indexOf(produtoEditando);
                    adapter.notifyItemChanged(index);
                }
                produtoEditando = null;
                btnSalvar.setText("Salvar");
            }

            limparCampos();
        });
    }

    private void editarProduto(Produto produto) {
        Button btnSalvar = findViewById(R.id.btnSalvar);
        EditText etNome = findViewById(R.id.etNome);
        EditText etPreco = findViewById(R.id.etPreco);
        EditText etQuantidade = findViewById(R.id.etQuantidade);

        produtoEditando = produto;
        etNome.setText(produto.getNome());
        etPreco.setText(String.valueOf(produto.getPreco()));
        etQuantidade.setText(String.valueOf(produto.getQuantidade()));
        btnSalvar.setText("Atualizar");
    }

    private void removerProduto(Produto produto) {
        boolean remove = dbController.deletar(produto.getId());
        if (remove) {
            int index = produtos.indexOf(produto);
            produtos.remove(produto);
            adapter.notifyItemRemoved(index);
        }
    }

    private void limparCampos() {
        EditText etNome = findViewById(R.id.etNome);
        EditText etPreco = findViewById(R.id.etPreco);
        EditText etQuantidade = findViewById(R.id.etQuantidade);

        etNome.getText().clear();
        etPreco.getText().clear();
        etQuantidade.getText().clear();
    }

}