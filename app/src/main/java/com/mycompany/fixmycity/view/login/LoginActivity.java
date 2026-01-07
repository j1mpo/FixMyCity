package com.mycompany.fixmycity.view.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.User;
import com.mycompany.fixmycity.domain.Citizen;
import com.mycompany.fixmycity.domain.Employee;
import com.mycompany.fixmycity.domain.UserControl;
import com.mycompany.fixmycity.view.citizenUI.citizenUI_activity;
import com.mycompany.fixmycity.view.employeeUI.employeeUI_activity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        UserControl userControl = UserControl.getInstance();
        // Seed initial data if database is empty
        if (userControl.getAllUsers().isEmpty()) {
            userControl.registerCitizen("citizen", "John", "Doe", "john@example.com", "Address 1", 1234567890, "pass");
            userControl.registerEmployee("employee", "Jane", "Smith", "jane@example.com", "pass");
        }

        EditText usernameField = findViewById(R.id.LoginEmailAddress);
        EditText passwordField = findViewById(R.id.LoginTextPassword);
        Button loginBtn = findViewById(R.id.buttonLogin);

        loginBtn.setOnClickListener(v -> {
            String username = usernameField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            User user = userControl.login(username, password);

            if (user != null) {
                if (user instanceof Citizen) {
                    startActivity(new Intent(this, citizenUI_activity.class));
                } else if (user instanceof Employee) {
                    startActivity(new Intent(this, employeeUI_activity.class));
                }
                finish();
            } else {
                Toast.makeText(this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();
            }
        });
    }
}