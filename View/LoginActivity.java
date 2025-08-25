package com.mariaeduarda.controleestoque.View;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mariaeduarda.controleestoque.Controller.UsuariosController;
import com.mariaeduarda.controleestoque.Controller.UsuariosController;
import com.mariaeduarda.controleestoque.R;
public class LoginActivity extends AppCompatActivity {

    private UsuariosController usuarioController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        usuarioController = new UsuariosController(this);

        EditText email = findViewById(R.id.editTextInputEmail);
        EditText password = findViewById(R.id.editTextInputPassword);
        Button loginButton = findViewById(R.id.buttonEnter);
        TextView linkRegister = findViewById(R.id.textViewLinkRegister);

        loginButton.setOnClickListener(v -> {
            String emailText = email.getText().toString().trim();
            String passwordText = password.getText().toString().trim();

            if (emailText.isEmpty()) {
                email.setError("Email não pode ser vazio");
                return;
            }

            if (passwordText.isEmpty()) {
                password.setError("Senha não pode ser vazia");
                return;
            }

            boolean autenticado = usuarioController.autenticar(emailText, passwordText);

            if (autenticado) {
                Toast.makeText(LoginActivity.this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "E-mail ou senha inválidos", Toast.LENGTH_SHORT).show();
            }
        });

        linkRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegistroActivity.class));
            finish();
        });
    }
}