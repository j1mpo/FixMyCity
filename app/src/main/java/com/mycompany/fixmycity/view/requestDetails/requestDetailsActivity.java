package com.mycompany.fixmycity.view.requestDetails;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Citizen;
import com.mycompany.fixmycity.domain.Employee;
import com.mycompany.fixmycity.domain.Request;
import com.mycompany.fixmycity.domain.RequestControl;
import com.mycompany.fixmycity.domain.RequestStatus;
import com.mycompany.fixmycity.domain.User;
import com.mycompany.fixmycity.domain.UserControl;

public class requestDetailsActivity extends AppCompatActivity {

    private Request currentRequest;
    private User currentUser;
    private CommentAdapter commentAdapter;
    private RecyclerView recyclerViewComments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_details);

        int requestId = getIntent().getIntExtra("REQUEST_ID", -1);
        currentRequest = RequestControl.getInstance().getRequestById(requestId);
        currentUser = UserControl.getInstance().getCurrentUser();

        if (currentRequest == null) {
            Toast.makeText(this, "Request not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView title = findViewById(R.id.requestTitleValue);
        TextView desc = findViewById(R.id.requestDescValue);
        Spinner statusSpinner = findViewById(R.id.statusSpinner);
        Button saveBtn = findViewById(R.id.btnSaveRequest);
        TextView reportsLabel = findViewById(R.id.reportsLabel);
        Button btnDislike = findViewById(R.id.btnDislike);
        CheckBox checkSecret = findViewById(R.id.checkSecret);
        
        title.setText(currentRequest.getTitle());
        desc.setText(currentRequest.getDescription());
        updateReportsUI(reportsLabel, btnDislike);

        statusSpinner.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, RequestStatus.values()));
        statusSpinner.setSelection(((ArrayAdapter)statusSpinner.getAdapter()).getPosition(currentRequest.getStatus()));

        recyclerViewComments = findViewById(R.id.recyclerViewComments);
        recyclerViewComments.setLayoutManager(new LinearLayoutManager(this));
        commentAdapter = new CommentAdapter(currentRequest.getComments());
        recyclerViewComments.setAdapter(commentAdapter);

        if (currentUser instanceof Employee) {
            statusSpinner.setEnabled(true);
            saveBtn.setVisibility(View.VISIBLE);
            btnDislike.setVisibility(View.GONE);
            findViewById(R.id.editNewComment).setVisibility(View.VISIBLE);
            findViewById(R.id.btnAddComment).setVisibility(View.VISIBLE);
            checkSecret.setVisibility(View.VISIBLE);
        } else {
            statusSpinner.setEnabled(false);
            saveBtn.setVisibility(View.GONE);
            
            // Dislike button visible only for Completed or Rejected requests
            if (currentRequest.getStatus() == RequestStatus.Completed || currentRequest.getStatus() == RequestStatus.Rejected) {
                btnDislike.setVisibility(View.VISIBLE);
            } else {
                btnDislike.setVisibility(View.GONE);
            }
            
            findViewById(R.id.editNewComment).setVisibility(View.GONE);
            findViewById(R.id.btnAddComment).setVisibility(View.GONE);
            checkSecret.setVisibility(View.GONE);
        }

        saveBtn.setOnClickListener(v -> {
            if (currentUser instanceof Employee) {
                RequestStatus newStatus = (RequestStatus) statusSpinner.getSelectedItem();
                RequestControl.getInstance().updateRequestStatus((Employee) currentUser, requestId, newStatus, "Status updated by Employee");
                commentAdapter.notifyDataSetChanged();
                Toast.makeText(this, "Request Updated", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnDislike.setOnClickListener(v -> {
            if (currentUser instanceof Citizen) {
                Citizen citizen = (Citizen) currentUser;
                if (citizen.getReportedRequestIds().contains(requestId)) {
                    Toast.makeText(this, "You have already disliked this request.", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean statusChanged = RequestControl.getInstance().fileReport(citizen, requestId);
                updateReportsUI(reportsLabel, btnDislike);

                if (statusChanged) {
                    Toast.makeText(this, "10 Dislikes reached! Status reset to PENDING.", Toast.LENGTH_LONG).show();
                    finish(); // Return to list to see changes
                } else {
                    Toast.makeText(this, "Dislike recorded.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        Button btnAddComment = findViewById(R.id.btnAddComment);
        EditText editComment = findViewById(R.id.editNewComment);

        btnAddComment.setOnClickListener(v -> {
            String commentText = editComment.getText().toString().trim();
            if (!commentText.isEmpty() && currentUser instanceof Employee) {
                boolean isSecret = checkSecret.isChecked();
                RequestControl.getInstance().submitEmployeeComment((Employee) currentUser, commentText, requestId, isSecret);
                editComment.setText("");
                checkSecret.setChecked(false);
                commentAdapter.notifyDataSetChanged();
                recyclerViewComments.scrollToPosition(currentRequest.getComments().size() - 1);
            }
        });
    }

    private void updateReportsUI(TextView label, Button button) {
        label.setText("Reports/Dislikes: " + currentRequest.getReportsCounter());
        if (currentUser instanceof Citizen) {
            Citizen citizen = (Citizen) currentUser;
            if (citizen.getReportedRequestIds().contains(currentRequest.getRequestId())) {
                button.setEnabled(false);
                button.setText("Already Disliked");
            }
        }
    }
}
