package com.mariaeduarda.controleestoque.View;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mariaeduarda.controleestoque.Controller.UsuariosController;
import com.mariaeduarda.controleestoque.Model.Usuario;
import com.mariaeduarda.controleestoque.R;

public class RegistroActivity extends AppCompatActivity {

    private UsuariosController usuarioController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        usuarioController = new UsuariosController(this);

        EditText name = findViewById(R.id.editTextNameRegister);
        EditText email = findViewById(R.id.editTextEmailRegister);
        EditText password = findViewById(R.id.editTextPasswordRegister);
        EditText confirmPassword = findViewById(R.id.editTextConfirmRegister);
        Button registerButton = findViewById(R.id.buttonRegister);
        TextView linkLogin = findViewById(R.id.textViewLinkLogin);

        registerButton.setOnClickListener(v -> {
            String nameText = name.getText().toString().trim();
            String emailText = email.getText().toString().trim();
            String passwordText = password.getText().toString().trim();
            String confirmPasswordText = confirmPassword.getText().toString().trim();

            if (nameText.isEmpty()) {
                name.setError("Nome é obrigatório");
                return;
            }
            if (emailText.isEmpty()) {
                email.setError("Email é obrigatório");
                return;
            }
            if (passwordText.isEmpty()) {
                password.setError("Senha é obrigatória");
                return;
            }
            if (confirmPasswordText.isEmpty()) {
                confirmPassword.setError("Confirme sua senha");
                return;
            }
            if (!passwordText.equals(confirmPasswordText)) {
                confirmPassword.setError("As senhas não coincidem");
                return;
            }

            Usuario usuario = new Usuario(0, nameText, emailText, passwordText);
            boolean sucesso = usuarioController.inserir(usuario);

            if (sucesso) {
                Toast.makeText(RegistroActivity.this, "Usuário registrado com sucesso!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(RegistroActivity.this, LoginActivity.class));
                finish();
            } else {
                Toast.makeText(RegistroActivity.this, "Erro ao registrar usuário", Toast.LENGTH_SHORT).show();
            }
        });

        linkLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegistroActivity.this, LoginActivity.class));
            finish();
        });
    }
}