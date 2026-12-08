package com.example.appclientessqlite;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CadastroActivity extends AppCompatActivity {

    private ClienteDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        // Inicializa o DAO do SQLite (Aula 5)
        dao = new ClienteDao(this);

        EditText etNome = findViewById(R.id.etNome);
        EditText etTelefone = findViewById(R.id.etTelefone);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        btnSalvar.setOnClickListener(v -> {
            String nome = etNome.getText().toString();
            String tel = etTelefone.getText().toString();

            try {
                // 1. Valida com exceção própria (Aula 4)
                ClienteValidador.validar(nome, tel);

                // 2. Grava no banco SQLite (Aula 5)
                dao.adicionar(nome.trim(), tel.trim());

                // 3. Devolve resultado OK para a Tela 1 e fecha a Tela 2 (Aula 3)
                Intent resposta = new Intent();
                resposta.putExtra("mensagem", "Cliente " + nome.trim() + " salvo!");
                setResult(RESULT_OK, resposta);
                finish();

            } catch (DadosInvalidosException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        // Botão cancelar apenas fecha a tela (retorna RESULT_CANCELED automaticamente)
        btnVoltar.setOnClickListener(v -> finish());
    }
}