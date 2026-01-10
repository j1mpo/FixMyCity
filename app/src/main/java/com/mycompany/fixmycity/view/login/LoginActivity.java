package com.mycompany.fixmycity.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.User;
import com.mycompany.fixmycity.domain.Citizen;
import com.mycompany.fixmycity.domain.Employee;
import com.mycompany.fixmycity.domain.UserControl;
import com.mycompany.fixmycity.view.citizenUI.citizenUI_activity;
import com.mycompany.fixmycity.view.employeeUI.employeeUI_activity;
import com.mycompany.fixmycity.view.register.RegisterActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        UserControl userControl = UserControl.getInstance();

        EditText emailField = findViewById(R.id.LoginEmailAddress);
        EditText passwordField = findViewById(R.id.LoginTextPassword);
        Button loginBtn = findViewById(R.id.buttonLogin);
        TextView registerText = findViewById(R.id.textRegister);

        loginBtn.setOnClickListener(v -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            User user = userControl.login(email, password);

            if (user != null) {
                if (user instanceof Citizen) {
                    startActivity(new Intent(this, citizenUI_activity.class));
                } else if (user instanceof Employee) {
                    startActivity(new Intent(this, employeeUI_activity.class));
                }
                finish();
            } else {
                Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();
            }
        });

        registerText.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}