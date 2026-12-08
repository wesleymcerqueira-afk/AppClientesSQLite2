package com.example.appclientessqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class ClienteDao {
    private final DbHelper helper;

    public ClienteDao(Context context) {
        this.helper = new DbHelper(context);
    }

    public void adicionar(String nome, String telefone) {
        ContentValues v = new ContentValues();
        v.put("nome", nome);
        v.put("telefone", telefone);

        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("cliente", null, v);
        db.close();
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT id, nome, telefone FROM cliente ORDER BY nome", null);

        while (c.moveToNext()) {
            lista.add(new Cliente(c.getInt(0), c.getString(1), c.getString(2)));
        }

        c.close();
        db.close();
        return lista;
    }
    public List<Cliente> buscarPorNome(String busca) {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT id, nome, telefone FROM cliente WHERE nome LIKE ? ORDER BY nome",
                new String[]{"%" + busca + "%"});

        while (c.moveToNext()) {
            lista.add(new Cliente(c.getInt(0), c.getString(1), c.getString(2)));
        }

        c.close();
        db.close();
        return lista;
    }
}
