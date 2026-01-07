package com.mycompany.fixmycity;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.view.login.LoginActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Redirect to Login Activity as the entry point
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}