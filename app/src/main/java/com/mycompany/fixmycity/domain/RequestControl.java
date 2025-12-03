package com.mycompany.fixmycity.domain;

import static com.mycompany.fixmycity.domain.RequestStatus.SubmittedAndPending;

import java.util.ArrayList;
import java.util.List;

public class RequestControl {


    List<Request> requestDatabase = new ArrayList<>();
    public List<Request> getRequestDatabase() { return requestDatabase; }
    private int nextRequestId = 500000;

    //boithiki methodos
    public Request getRequestById(int id){

        for (Request r: getRequestDatabase()){
            if (r.getRequestId() == id){
                return r;
            }
        }
        return null;
        /*return requestDatabase.stream()
                .filter(r -> r.getRequestId() == id)
                .findFirst()
                .orElse(null);*/
    }

    //parakolouthisi aitimatwn apo dimoti
    public List<Request> getRequestsByCategory(Category category){
        List<Request> categoryRequests = new ArrayList<>();

        for (Request r: requestDatabase){
            if (r.getCategory() == category) {
                categoryRequests.add(r);
            }
        }
        return categoryRequests;
    }

    //ypovoli aitimatos apo dimoti
    public Request sumbitNewRequest(Citizen citizen, String title, String description, Category category){
        Request newRequest = new Request(nextRequestId++, title, description, category, citizen);
        requestDatabase.add(newRequest);
        return newRequest;
    }

    //yperpsifisi aitimatos apo dimoti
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
        return false; //idi psifismeno h mi egkyro id
    }


    //prosthiki sxoliwn apo dimoti
    public Comment submitCitizenComment(Citizen citizen, String text, int requestId) {
        Comment comment = new Comment(citizen, text);
        Request request = getRequestById(requestId);
        if (request != null) {
            request.addComment(comment);
            return comment;
        }
        return null;
    }

    //kataggelia aitimatos
    public boolean fileReport(Citizen citizen, int requestId) {
        Request request = getRequestById(requestId);
        if (request != null && request.getStatus() == RequestStatus.Completed) {
            request.setReportsCounter(request.getReportsCounter() + 1 );

            //epanafora aitimatos stis 10 kataggelies
            if (request.checkReopenCondition()) {
                request.setStatus(SubmittedAndPending);
                request.setReportsCounter(0);
                request.getComments().add(new Comment("Σύστημα", "Το αίτημα επαναφέρθηκε σε Εκκρεμότητα λόγω 10 καταγγελιών."));
                return true;
            }
            return true;
        }
        return false; //den einai completed h mi egkyro id
    }

    //enimerwsi katastasis aitimatos apo ypallilo
    public boolean updateRequestStatus(Employee employee, int requestId,
                                       RequestStatus newStatus, String commentText){
        Request request = getRequestById(requestId);
        if (request != null) {
            request.setStatus(newStatus);
            Comment comment = new Comment(employee, commentText);
            request.getComments().add(comment);
            return true;
        }
        return false;
    }

    //prosthiki sxoliwn apo ypallilo
    public Comment submitEmployeeComment(Employee employee, String text, int requestId) {
        Comment comment = new Comment(employee, text);
        Request request = getRequestById(requestId);
        if (request != null) {
            request.addComment(comment);
            return comment;
        }
        return null;
    }

    //provoli ekkremw apo ypallilo
    public List<Request> viewPendingRequests(){
        List<Request> pendingRequests = new ArrayList<>();

        for (Request r: requestDatabase){
            if (r.getStatus() == SubmittedAndPending ) {
                pendingRequests.add(r);
            }
        }
        return pendingRequests;
    }

    //constructor
    public RequestControl() {

    }
}
