package com.mycompany.fixmycity.view.employeeUI;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.view.requestManagmentUI.requestManagmentActivity;

public class employeeUI_activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_ui);

        Button btnPending = findViewById(R.id.btnPending);
        Button btnRejected = findViewById(R.id.btnRejected);
        Button btnCompleted = findViewById(R.id.btnCompleted);

        btnPending.setOnClickListener(v -> openManagement("PENDING"));
        btnRejected.setOnClickListener(v -> openManagement("REJECTED"));
        btnCompleted.setOnClickListener(v -> openManagement("COMPLETED"));
    }

    private void openManagement(String filter) {
        Intent intent = new Intent(this, requestManagmentActivity.class);
        intent.putExtra("FILTER", filter);
        startActivity(intent);
    }
}
