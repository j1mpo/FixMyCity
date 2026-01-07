package com.mycompany.fixmycity.view.citizenUI;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.view.RequestCategories.requestCategoriesActivity;

public class citizenUI_activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_citizen_ui);

        Button addRequestBtn = findViewById(R.id.AddRequestCitizenbutton);
        Button viewRequestsBtn = findViewById(R.id.ViewRequestCitizenbutton);

        addRequestBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, requestCategoriesActivity.class);
            intent.putExtra("MODE", "ADD");
            startActivity(intent);
        });

        viewRequestsBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, requestCategoriesActivity.class);
            intent.putExtra("MODE", "VIEW");
            startActivity(intent);
        });
    }
}