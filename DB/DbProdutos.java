package com.mariaeduarda.controleestoque.DB;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.mariaeduarda.controleestoque.Model.Produto;

import java.util.ArrayList;
import java.util.List;

public class DbProdutos extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "produtos.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "produtos";
    private static final String COL_ID = "id";
    private static final String COL_NOME = "nome";
    private static final String COL_PRECO = "preco";
    private static final String COL_QUANTIDADE = "quantidade";

    public DbProdutos(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOME + " TEXT NOT NULL, "
                + COL_PRECO + " REAL NOT NULL, "
                + COL_QUANTIDADE + " INTEGER NOT NULL"
                + ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long inserirProduto(Produto produto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOME, produto.getNome());
        values.put(COL_PRECO, produto.getPreco());
        values.put(COL_QUANTIDADE, produto.getQuantidade());
        return db.insert(TABLE_NAME, null, values);
    }

    public List<Produto> getTodosProdutos() {
        List<Produto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                Produto produto = new Produto(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NOME)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRECO)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUANTIDADE))
                );
                lista.add(produto);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return lista;
    }

    public int atualizarProduto(Produto produto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOME, produto.getNome());
        values.put(COL_PRECO, produto.getPreco());
        values.put(COL_QUANTIDADE, produto.getQuantidade());

        return db.update(TABLE_NAME, values, COL_ID + " = ?", new String[]{String.valueOf(produto.getId())});
    }

    public int deletarProduto(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
