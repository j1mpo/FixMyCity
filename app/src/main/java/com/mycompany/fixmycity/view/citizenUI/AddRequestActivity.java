package com.mycompany.fixmycity.view.citizenUI;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Category;
import com.mycompany.fixmycity.domain.Citizen;
import com.mycompany.fixmycity.domain.RequestControl;
import com.mycompany.fixmycity.domain.UserControl;

public class AddRequestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_request);

        TextView categoryValue = findViewById(R.id.selectedCategoryValue);
        EditText editTitle = findViewById(R.id.editRequestTitle);
        EditText editDesc = findViewById(R.id.editRequestDescription);
        Button btnSubmit = findViewById(R.id.btnSubmitRequest);

        String categoryName = getIntent().getStringExtra("CATEGORY");
        if (categoryName != null) {
            categoryValue.setText(categoryName);
        }

        btnSubmit.setOnClickListener(v -> {
            String title = editTitle.getText().toString();
            String desc = editDesc.getText().toString();

            if (title.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Citizen currentUser = (Citizen) UserControl.getInstance().getCurrentUser();
                Category category = Category.valueOf(categoryName.toUpperCase().replace(" ", "_").replace("&", "").replace("/", ""));
                
                // Note: The logic above for category conversion depends on string matching. 
                // In a real app, passing the Enum or a specific ID is better.
                // Fixing standard button text to enum mapping:
                Category finalCat = Category.OTHER_GENERAL;
                if (categoryName.contains("Cleaning")) finalCat = Category.CLEANING;
                else if (categoryName.contains("Electrical")) finalCat = Category.ELECTRICAL;
                else if (categoryName.contains("Water")) finalCat = Category.WATER_SUPPLY;
                else if (categoryName.contains("Roads")) finalCat = Category.ROADS_PAVEMENTS;
                else if (categoryName.contains("Animals")) finalCat = Category.STRAY_ANIMALS;

                RequestControl.getInstance().submitNewRequest(currentUser, title, desc, finalCat);

                Toast.makeText(this, "Request Submitted!", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }
}
