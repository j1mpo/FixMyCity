package com.mycompany.fixmycity.view.requestManagmentUI;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mycompany.fixmycity.R;
import com.mycompany.fixmycity.domain.Request;

import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    private List<Request> requests;
    private OnRequestClickListener listener;

    public interface OnRequestClickListener {
        void onRequestClick(Request request);
    }

    public RequestAdapter(List<Request> requests, OnRequestClickListener listener) {
        this.requests = requests;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.request_item, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        Request request = requests.get(position);
        holder.bind(request, listener);
    }

    @Override
    public int getItemCount() {
        return requests.size();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView title, status, category, createdAt, completedAt;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.itemTitle);
            status = itemView.findViewById(R.id.itemStatus);
            category = itemView.findViewById(R.id.itemCategory);
            createdAt = itemView.findViewById(R.id.itemCreatedAt);
            completedAt = itemView.findViewById(R.id.itemCompletedAt);
        }

        public void bind(Request request, OnRequestClickListener listener) {
            title.setText(request.getTitle());
            status.setText(request.getStatus().toString());
            category.setText(request.getCategory().toString());
            
            createdAt.setText("Created: " + request.getCreatedAt().toString());
            
            String completedStr = (request.getCompletedAt() != null) 
                    ? request.getCompletedAt().toString() 
                    : "-";
            completedAt.setText("Completed: " + completedStr);
            
            itemView.setOnClickListener(v -> listener.onRequestClick(request));
        }
    }
}
