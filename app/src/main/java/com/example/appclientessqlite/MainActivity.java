package com.example.appclientessqlite;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private ClienteDao dao;
    private ClienteAdapter adapter;

    // Launcher registrado como campo da classe (Aula 3)
    private final ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            // Atualiza a lista puxando do SQLite (Aula 5)
                            adapter.atualizar(dao.listar());

                            if (result.getData() != null) {
                                String msg = result.getData().getStringExtra("mensagem");
                                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializa o DAO (Aula 5)
        dao = new ClienteDao(this);

        // Configura RecyclerView e Adapter (Aula 4)
        RecyclerView rv = findViewById(R.id.rvClientes);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(dao.listar());
        rv.setAdapter(adapter);

        // Abre a segunda tela usando Intent explícita via launcher (Aula 3)
        Button btnNovo = findViewById(R.id.btnNovoCliente);
        btnNovo.setOnClickListener(v -> {
            Intent intent = new Intent(this, CadastroActivity.class);
            launcher.launch(intent);
        });

        EditText etBusca = findViewById(R.id.etBusca);
        etBusca.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.atualizar(dao.buscarPorNome(s.toString()));
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}