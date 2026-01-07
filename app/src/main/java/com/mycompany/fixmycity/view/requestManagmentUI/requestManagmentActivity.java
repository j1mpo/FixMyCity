package com.mycompany.fixmycity.view.requestManagmentUI;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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
import java.util.List;

public class requestManagmentActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RequestAdapter adapter;
    private TextView emptyMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_management);

        recyclerView = findViewById(R.id.requestsRecyclerView);
        emptyMessage = findViewById(R.id.emptyMessage);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        String filter = getIntent().getStringExtra("FILTER"); // Employee Status filter
        String categoryFilter = getIntent().getStringExtra("CATEGORY_FILTER"); // Citizen Category filter
        
        List<Request> allRequests = RequestControl.getInstance().getRequestDatabase();
        List<Request> filteredRequests = new ArrayList<>();

        if (filter != null) {
            // Employee Filter logic
            for (Request r : allRequests) {
                if (filter.equals("PENDING") && (r.getStatus() == RequestStatus.SubmittedAndPending || r.getStatus() == RequestStatus.InProgress || r.getStatus() == RequestStatus.JustStarted)) {
                    filteredRequests.add(r);
                } else if (filter.equals("REJECTED") && r.getStatus() == RequestStatus.Rejected) {
                    filteredRequests.add(r);
                } else if (filter.equals("COMPLETED") && r.getStatus() == RequestStatus.Completed) {
                    filteredRequests.add(r);
                }
            }
            if (filteredRequests.isEmpty()) {
                emptyMessage.setText("EMPTY STATUS: No " + filter.toLowerCase() + " requests.");
                emptyMessage.setVisibility(View.VISIBLE);
            }
        } else if (categoryFilter != null) {
            // Citizen Category Filter logic
            Category targetCategory = mapToEnum(categoryFilter);
            for (Request r : allRequests) {
                if (r.getCategory() == targetCategory) {
                    filteredRequests.add(r);
                }
            }
            if (filteredRequests.isEmpty()) {
                emptyMessage.setText("EMPTY CATEGORY: No requests in " + categoryFilter + ".");
                emptyMessage.setVisibility(View.VISIBLE);
            }
        } else {
            filteredRequests = allRequests;
            if (filteredRequests.isEmpty()) {
                emptyMessage.setVisibility(View.VISIBLE);
            }
        }
        
        adapter = new RequestAdapter(filteredRequests, request -> {
            Intent intent = new Intent(this, requestDetailsActivity.class);
            intent.putExtra("REQUEST_ID", request.getRequestId());
            startActivity(intent);
        });
        
        recyclerView.setAdapter(adapter);
    }

    private Category mapToEnum(String name) {
        if (name.contains("Cleaning")) return Category.CLEANING;
        if (name.contains("Electrical")) return Category.ELECTRICAL;
        if (name.contains("Water")) return Category.WATER_SUPPLY;
        if (name.contains("Roads")) return Category.ROADS_PAVEMENTS;
        if (name.contains("Animals")) return Category.STRAY_ANIMALS;
        return Category.OTHER_GENERAL;
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
