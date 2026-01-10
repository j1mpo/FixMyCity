package com.mycompany.fixmycity.view.register;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Citizen;
import com.mycompany.fixmycity.domain.UserControl;
import com.mycompany.fixmycity.view.login.LoginActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextFirstName, editTextLastName, editTextEmail, editTextAddress, editTextPhone, editTextPassword;
    private Button buttonSubmit, buttonGoToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextFirstName = findViewById(R.id.editTextFirstName);
        editTextLastName = findViewById(R.id.editTextLastName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextAddress = findViewById(R.id.editTextAddress);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonGoToLogin = findViewById(R.id.buttonGoToLogin);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editTextUsername.getText().toString().trim();
                String firstName = editTextFirstName.getText().toString().trim();
                String lastName = editTextLastName.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                String address = editTextAddress.getText().toString().trim();
                String phoneStr = editTextPhone.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                if (username.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || address.isEmpty() || phoneStr.isEmpty() || password.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                UserControl userControl = UserControl.getInstance();

                if (userControl.getUserByUsername(username) != null) {
                    Toast.makeText(RegisterActivity.this, "Username already exists.", Toast.LENGTH_LONG).show();
                    return;
                }

                if (userControl.getUserByEmail(email) != null) {
                    Toast.makeText(RegisterActivity.this, "Email already exists.", Toast.LENGTH_LONG).show();
                    return;
                }

                Citizen newCitizen = userControl.registerCitizen(username, firstName, lastName, email, address, phoneStr, password);

                if (newCitizen != null) {
                    Toast.makeText(RegisterActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    // Generic error for any other registration failure
                    Toast.makeText(RegisterActivity.this, "Registration failed. Please try again.", Toast.LENGTH_LONG).show();
                }
            }
        });

        buttonGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}
