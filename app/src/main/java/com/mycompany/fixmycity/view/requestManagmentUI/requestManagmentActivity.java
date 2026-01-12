package com.mycompany.fixmycity.view.requestManagmentUI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Category;
import com.mycompany.fixmycity.domain.Request;
import com.mycompany.fixmycity.domain.RequestControl;
import com.mycompany.fixmycity.domain.RequestStatus;
import com.mycompany.fixmycity.view.requestDetails.requestDetailsActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class requestManagmentActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RequestAdapter adapter;
    private TextView emptyMessage;
    private Spinner categoryFilterSpinner;
    
    private String statusFilter;
    private String initialCategoryFilter;
    private List<Request> baseFilteredRequests = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_management);

        recyclerView = findViewById(R.id.requestsRecyclerView);
        emptyMessage = findViewById(R.id.emptyMessage);
        categoryFilterSpinner = findViewById(R.id.categoryFilterSpinner);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        statusFilter = getIntent().getStringExtra("FILTER"); 
        initialCategoryFilter = getIntent().getStringExtra("CATEGORY_FILTER");

        setupCategorySpinner();
        applyBaseFilters();
        
        // Initial setup for adapter with current filtered list
        updateDisplayList();
    }

    private void setupCategorySpinner() {
        List<String> categories = new ArrayList<>();
        categories.add("All Categories");
        for (Category cat : Category.values()) {
            categories.add(capitalize(cat.name()));
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categoryFilterSpinner.setAdapter(spinnerAdapter);

        // Pre-select if we came from a category view
        if (initialCategoryFilter != null) {
            int position = spinnerAdapter.getPosition(initialCategoryFilter);
            if (position >= 0) categoryFilterSpinner.setSelection(position);
        }

        categoryFilterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDisplayList();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void applyBaseFilters() {
        List<Request> allRequests = RequestControl.getInstance().getRequestDatabase();
        baseFilteredRequests.clear();

        if (statusFilter != null) {
            for (Request r : allRequests) {
                if (statusFilter.equals("PENDING") && (r.getStatus() == RequestStatus.SubmittedAndPending || r.getStatus() == RequestStatus.InProgress || r.getStatus() == RequestStatus.JustStarted)) {
                    baseFilteredRequests.add(r);
                } else if (statusFilter.equals("REJECTED") && r.getStatus() == RequestStatus.Rejected) {
                    baseFilteredRequests.add(r);
                } else if (statusFilter.equals("COMPLETED") && r.getStatus() == RequestStatus.Completed) {
                    baseFilteredRequests.add(r);
                }
            }
        } else {
            baseFilteredRequests.addAll(allRequests);
        }
    }

    private void updateDisplayList() {
        String selectedCategoryStr = categoryFilterSpinner.getSelectedItem().toString();
        List<Request> finalFilteredList = new ArrayList<>();

        for (Request r : baseFilteredRequests) {
            if (selectedCategoryStr.equals("All Categories") || capitalize(r.getCategory().name()).equals(selectedCategoryStr)) {
                finalFilteredList.add(r);
            }
        }

        if (finalFilteredList.isEmpty()) {
            emptyMessage.setVisibility(View.VISIBLE);
            if (!selectedCategoryStr.equals("All Categories")) {
                emptyMessage.setText("No requests found for category: " + selectedCategoryStr);
            } else {
                emptyMessage.setText("No requests found.");
            }
        } else {
            emptyMessage.setVisibility(View.GONE);
        }

        adapter = new RequestAdapter(finalFilteredList, request -> {
            Intent intent = new Intent(this, requestDetailsActivity.class);
            intent.putExtra("REQUEST_ID", request.getRequestId());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }

    private String capitalize(String name) {
        if (name == null || name.isEmpty()) return "";
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase().replace("_", " ");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh base filters in case status changed in details view
        applyBaseFilters();
        updateDisplayList();
    }
}
