package com.mycompany.fixmycity;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.domain.UserControl;
import com.mycompany.fixmycity.view.login.LoginActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        UserControl userControl = UserControl.getInstance();
        // Seed initial data if database is empty
        if (userControl.getAllUsers().isEmpty()) {
            userControl.registerEmployee("employee1", "Jane", "Smith", "jane@example.com", "pass");
            userControl.registerEmployee("employee2", "John", "Oliver", "john@example.com", "pass");
            userControl.registerEmployee("employee3", "Peter", "Jones", "employee@example.com", "pass");
            userControl.registerCitizen("testcitizen", "jack", "daniels", "citizen@example.com", "address", "1234567890", "pass");
        }

        // Redirect to Login Activity as the entry point
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}