package com.mariaeduarda.controleestoque.Adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mariaeduarda.controleestoque.Model.Produto;
import com.mariaeduarda.controleestoque.R;

import java.util.List;

public class ProdutoAdapter extends RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder> {

    private final List<Produto> produtos;
    private final OnProdutoClickListener listener;

    // Construtor correto
    public ProdutoAdapter(List<Produto> produtos, OnProdutoClickListener listener) {
        this.produtos = produtos;
        this.listener = listener;
    }

    // Interface para os eventos de clique
    public interface OnProdutoClickListener {
        void onEditar(Produto produto);
        void onRemover(Produto produto);
    }

    public static class ProdutoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvPreco, tvQuantidade;
        Button btnEditar, btnRemover;

        public ProdutoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvPreco = itemView.findViewById(R.id.tvPreco);
            tvQuantidade = itemView.findViewById(R.id.tvQuantidade);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnRemover = itemView.findViewById(R.id.btnRemover);
        }
    }

    @NonNull
    @Override
    public ProdutoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produto, parent, false);
        return new ProdutoViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ProdutoViewHolder holder, int position) {
        Produto produto = produtos.get(position);
        holder.tvNome.setText(produto.getNome());
        holder.tvPreco.setText("Preço: R$ " + produto.getPreco());
        holder.tvQuantidade.setText("Qtd: " + produto.getQuantidade());

        holder.btnEditar.setOnClickListener(v -> listener.onEditar(produto));
        holder.btnRemover.setOnClickListener(v -> listener.onRemover(produto));
    }

    @Override
    public int getItemCount() {
        return produtos.size();
    }
}
