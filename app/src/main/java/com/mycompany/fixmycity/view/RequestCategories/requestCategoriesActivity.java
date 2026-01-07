package com.mycompany.fixmycity.view.RequestCategories;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.view.citizenUI.AddRequestActivity;
import com.mycompany.fixmycity.view.requestManagmentUI.requestManagmentActivity;

public class requestCategoriesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_categories);

        String mode = getIntent().getStringExtra("MODE");
        setupCategoryButtons(mode);
    }

    private void setupCategoryButtons(String mode) {
        int[] buttonIds = {
            R.id.btnCleaning, R.id.btnElectrical, R.id.btnWater,
            R.id.btnRoads, R.id.btnAnimals, R.id.btnOther
        };

        for (int id : buttonIds) {
            Button btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(v -> {
                    String categoryName = btn.getText().toString();
                    if ("ADD".equals(mode)) {
                        Intent intent = new Intent(this, AddRequestActivity.class);
                        intent.putExtra("CATEGORY", categoryName);
                        startActivity(intent);
                    } else {
                        // VIEW mode
                        Intent intent = new Intent(this, requestManagmentActivity.class);
                        intent.putExtra("CATEGORY_FILTER", categoryName);
                        startActivity(intent);
                    }
                });
            }
        }
    }
}