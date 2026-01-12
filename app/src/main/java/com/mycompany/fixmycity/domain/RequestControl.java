package com.mycompany.fixmycity.domain;

import static com.mycompany.fixmycity.domain.RequestStatus.SubmittedAndPending;

import java.util.ArrayList;
import java.util.List;

public class RequestControl {

    private static RequestControl instance;
    public static RequestControl getInstance() {
        if (instance == null) {
            instance = new RequestControl();
        }
        return instance;
    }

    private List<Request> requestDatabase = new ArrayList<>();
    public List<Request> getRequestDatabase() { return requestDatabase; }
    private int nextRequestId = 500000;

    public Request getRequestById(int id){
        for (Request r: getRequestDatabase()){
            if (r.getRequestId() == id){
                return r;
            }
        }
        return null;
    }

    public List<Request> getRequestsByCategory(Category category){
        List<Request> categoryRequests = new ArrayList<>();
        for (Request r: requestDatabase){
            if (r.getCategory() == category) {
                categoryRequests.add(r);
            }
        }
        return categoryRequests;
    }

    public Request submitNewRequest(Citizen citizen, String title, String description, Category category){
        Request newRequest = new Request(nextRequestId++, title, description, category, citizen);
        requestDatabase.add(newRequest);
        return newRequest;
    }

    public boolean upvoteForRequest(Citizen citizen, int requestId) {
        if (citizen == null){
            return false;
        }
        Request request = getRequestById(requestId);
        if (request != null && !citizen.getUpvotedRequestIds().contains(requestId)) {
            request.addUpvote();
            citizen.getUpvotedRequestIds().add(requestId);
            return true;
        }
        return false;
    }

    public Comment submitCitizenComment(Citizen citizen, String text, int requestId) {
        Comment comment = new Comment(citizen, text);
        Request request = getRequestById(requestId);
        if (request != null) {
            request.addComment(comment);
            return comment;
        }
        return null;
    }

    public boolean fileReport(Citizen citizen, int requestId) {
        if (citizen == null) return false;
        
        Request request = getRequestById(requestId);
        if (request != null && (request.getStatus() == RequestStatus.Completed || request.getStatus() == RequestStatus.Rejected)) {
            
            // Check if citizen already reported this
            if (citizen.getReportedRequestIds().contains(requestId)) {
                return false;
            }

            request.addReport();
            citizen.getReportedRequestIds().add(requestId);

            if (request.checkReopenCondition()) {
                request.setStatus(SubmittedAndPending);
                request.setReportsCounter(0);
                request.getComments().add(new Comment("Request reopened as PENDING due to 10 reports/dislikes."));
                return true; // Indicates status changed
            }
            return false; // Reported but not threshold reached
        }
        return false;
    }

    public boolean updateRequestStatus(Employee employee, int requestId,
                                       RequestStatus newStatus, String commentText){
        Request request = getRequestById(requestId);
        if (request != null) {
            request.setStatus(newStatus);
            if (commentText != null && !commentText.isEmpty()) {
                Comment comment = new Comment(employee, commentText);
                request.getComments().add(comment);
            }
            return true;
        }
        return false;
    }

    public Comment submitEmployeeComment(Employee employee, String text, int requestId, boolean isSecret) {
        Comment comment = new Comment(employee, text, isSecret);
        Request request = getRequestById(requestId);
        if (request != null) {
            request.addComment(comment);
            return comment;
        }
        return null;
    }

    public List<Request> viewPendingRequests(){
        List<Request> pendingRequests = new ArrayList<>();
        for (Request r: requestDatabase){
            if (r.getStatus() == SubmittedAndPending ) {
                pendingRequests.add(r);
            }
        }
        return pendingRequests;
    }

    private RequestControl() {}
}
