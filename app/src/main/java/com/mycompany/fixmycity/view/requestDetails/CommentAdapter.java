package com.mycompany.fixmycity.view.requestDetails;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Comment;
import com.mycompany.fixmycity.domain.Employee;
import com.mycompany.fixmycity.domain.User;
import com.mycompany.fixmycity.domain.UserControl;

import java.util.ArrayList;
import java.util.List;

public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentViewHolder> {

    private List<Comment> allComments;
    private List<Comment> visibleComments;
    private User currentUser;

    public CommentAdapter(List<Comment> comments) {
        this.allComments = comments;
        // UserControl facilitates role-based access to comments [cite: 15, 23]
        this.currentUser = UserControl.getInstance().getCurrentUser();
        updateVisibleComments();
    }

    /**
     * Filters comments based on user role.
     * Employees can see [INTERNAL] comments as shown in your logic[cite: 18, 23].
     */
    private void updateVisibleComments() {
        visibleComments = new ArrayList<>();
        for (Comment c : allComments) {
            // Logic derived from domain rules: secret comments are for Employees [cite: 18, 23, 24]
            if (!c.isSecret() || currentUser instanceof Employee) {
                visibleComments.add(c);
            }
        }
    }

    /**
     * RENAME this from notifyDataSetChanged() to something custom.
     */
    public void refreshData() {
        updateVisibleComments();
        // Call the final parent method to refresh the UI
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CommentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Uses the layout defined for individual comments [cite: 22, 23]
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.comment_item, parent, false);
        return new CommentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CommentViewHolder holder, int position) {
        Comment comment = visibleComments.get(position);
        holder.bind(comment);
    }

    @Override
    public int getItemCount() {
        return visibleComments.size();
    }

    static class CommentViewHolder extends RecyclerView.ViewHolder {
        TextView author, text;

        public CommentViewHolder(@NonNull View itemView) {
            super(itemView);
            // Links to XML IDs in comment_item.xml
            author = itemView.findViewById(R.id.commentAuthor);
            text = itemView.findViewById(R.id.commentText);
        }

        public void bind(Comment comment) {
            // Derived from domain: comments have authors and messages [cite: 8, 23]
            String authorName = (comment.getAuthor() != null) ? comment.getAuthor().getFullName() : "System";

            if (comment.isSecret()) {
                authorName += " [INTERNAL/SECRET]";
                itemView.setAlpha(0.7f); // Visual cue for Employees per r4employeestatseq logic [cite: 6, 23]
            } else {
                itemView.setAlpha(1.0f);
            }
            author.setText(authorName);
            text.setText(comment.getText());
        }
    }
}