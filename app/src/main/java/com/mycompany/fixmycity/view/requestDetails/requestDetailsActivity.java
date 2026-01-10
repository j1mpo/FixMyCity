package com.mycompany.fixmycity.view.requestDetails;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Citizen;
import com.mycompany.fixmycity.domain.Comment;
import com.mycompany.fixmycity.domain.Employee;
import com.mycompany.fixmycity.domain.Request;
import com.mycompany.fixmycity.domain.RequestControl;
import com.mycompany.fixmycity.domain.RequestStatus;
import com.mycompany.fixmycity.domain.User;
import com.mycompany.fixmycity.domain.UserControl;

import java.util.List;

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

        // --- UI ELEMENTS ---
        TextView title = findViewById(R.id.requestTitleValue);
        TextView desc = findViewById(R.id.requestDescValue);
        Spinner statusSpinner = findViewById(R.id.statusSpinner);
        Button saveBtn = findViewById(R.id.btnSaveRequest);
        final TextView reportsLabel = findViewById(R.id.reportsLabel);
        Button btnDislike = findViewById(R.id.btnDislike);
        CheckBox checkSecret = findViewById(R.id.checkSecret);
        Button btnAddComment = findViewById(R.id.btnAddComment);
        EditText editComment = findViewById(R.id.editNewComment);

        // --- SETUP INITIAL DATA ---
        title.setText(currentRequest.getTitle());
        desc.setText(currentRequest.getDescription());
        reportsLabel.setText("Reports/Dislikes: " + currentRequest.getReportsCounter());

        // --- SPINNER SETUP ---
        statusSpinner.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, RequestStatus.values()));
        statusSpinner.setSelection(((ArrayAdapter)statusSpinner.getAdapter()).getPosition(currentRequest.getStatus()));

        // --- RECYCLERVIEW SETUP ---
        recyclerViewComments = findViewById(R.id.recyclerViewComments);
        recyclerViewComments.setLayoutManager(new LinearLayoutManager(this));
        commentAdapter = new CommentAdapter(currentRequest.getComments(), currentUser);
        recyclerViewComments.setAdapter(commentAdapter);

        // --- UI VISIBILITY BASED ON USER ROLE ---
        findViewById(R.id.editNewComment).setVisibility(View.VISIBLE);
        findViewById(R.id.btnAddComment).setVisibility(View.VISIBLE);

        if (currentUser instanceof Employee) {
            statusSpinner.setEnabled(true);
            saveBtn.setVisibility(View.VISIBLE);
            btnDislike.setVisibility(View.GONE); // Employees can't dislike
            checkSecret.setVisibility(View.VISIBLE); // Only employees can make secret comments
        } else { // Citizen
            statusSpinner.setEnabled(false);
            saveBtn.setVisibility(View.GONE);
            btnDislike.setVisibility(View.VISIBLE); // Citizens can dislike
            checkSecret.setVisibility(View.GONE); // Citizens can't make secret comments
        }

        // --- CLICK LISTENERS ---
        saveBtn.setOnClickListener(v -> {
            if (currentUser instanceof Employee) {
                RequestStatus newStatus = (RequestStatus) statusSpinner.getSelectedItem();
                RequestControl.getInstance().updateRequestStatus((Employee) currentUser, requestId, newStatus, "Status updated by Employee");
                commentAdapter.notifyDataSetChanged(); // Refresh comments
                Toast.makeText(this, "Request Updated", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnDislike.setOnClickListener(v -> {
            if (currentUser instanceof Citizen) {
                boolean reopened = RequestControl.getInstance().fileReport((Citizen) currentUser, requestId);
                // **THE FIX IS HERE:** Update the label with the new counter value
                reportsLabel.setText("Reports/Dislikes: " + currentRequest.getReportsCounter());
                
                if (reopened) {
                    Toast.makeText(this, "Threshold reached! Request reopened as PENDING.", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "Reported!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnAddComment.setOnClickListener(v -> {
            String commentText = editComment.getText().toString().trim();
            if (commentText.isEmpty()) return; // Don't add empty comments

            if (currentUser instanceof Employee) {
                boolean isSecret = checkSecret.isChecked();
                RequestControl.getInstance().submitEmployeeComment((Employee) currentUser, commentText, requestId, isSecret);
                Toast.makeText(this, isSecret ? "Secret Comment Added" : "Comment Added", Toast.LENGTH_SHORT).show();
            } else if (currentUser instanceof Citizen) {
                RequestControl.getInstance().submitCitizenComment((Citizen) currentUser, commentText, requestId);
                Toast.makeText(this, "Comment Added", Toast.LENGTH_SHORT).show();
            }

            editComment.setText("");
            checkSecret.setChecked(false);
            // Notify adapter that a new item is at the top of the stack
            commentAdapter.notifyItemInserted(0);
            // Scroll to the new comment at the top
            recyclerViewComments.scrollToPosition(0);
        });
    }

    // =========================================================================================
    //  INNER CLASS: CommentAdapter
    // =========================================================================================
    private static class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentViewHolder> {

        private final List<Comment> comments;
        private final User viewer;

        public CommentAdapter(List<Comment> comments, User viewer) {
            this.comments = comments;
            this.viewer = viewer;
        }

        @NonNull
        @Override
        public CommentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new CommentViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull CommentViewHolder holder, int position) {
            // NEW: Get comments in reverse order (stack-like)
            Comment comment = comments.get(comments.size() - 1 - position);

            if (comment.isSecret() && !(viewer instanceof Employee)) {
                holder.itemView.setVisibility(View.GONE);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
                return;
            }

            holder.itemView.setVisibility(View.VISIBLE);
            holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            User author = comment.getAuthor();
            
            // Handle system comments where author is null
            if (author == null) {
                holder.authorView.setText("System");
                holder.commentView.setText(comment.getText());
                return;
            }
            
            String authorRole = (author instanceof Employee) ? "(Employee)" : "(Citizen)";
            String name = author.getFirstName() + " " + author.getLastName();

            // NEW: Use SpannableStringBuilder for multiple colors
            SpannableStringBuilder authorTextBuilder = new SpannableStringBuilder();
            authorTextBuilder.append(name);
            authorTextBuilder.setSpan(new ForegroundColorSpan(Color.MAGENTA), 0, name.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            authorTextBuilder.append(" ");
            authorTextBuilder.append(authorRole);
            authorTextBuilder.setSpan(new ForegroundColorSpan(Color.BLUE), name.length() + 1, authorTextBuilder.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

            String commentText = comment.getText();
            if (comment.isSecret()) {
                commentText = "[SECRET] " + commentText;
            }

            holder.authorView.setText(authorTextBuilder);
            holder.commentView.setText(commentText);
        }

        @Override
        public int getItemCount() {
            return comments.size();
        }

        static class CommentViewHolder extends RecyclerView.ViewHolder {
            TextView authorView;
            TextView commentView;

            CommentViewHolder(@NonNull View itemView) {
                super(itemView);
                authorView = itemView.findViewById(android.R.id.text1);
                commentView = itemView.findViewById(android.R.id.text2);
            }
        }
    }
}