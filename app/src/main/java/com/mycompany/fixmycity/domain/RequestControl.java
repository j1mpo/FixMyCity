package com.mycompany.fixmycity.domain;

import static com.mycompany.fixmycity.domain.RequestStatus.SubmittedAndPending;

import java.util.ArrayList;
import java.util.List;

public class RequestControl {


    private List<Request> requestDatabase = new ArrayList<>();
    private int nextRequestId = 500000;

    //boithiki methodos
    public Request getRequestById(int id){
        return requestDatabase.stream()
                .filter(r -> r.getRequestId() == id)
                .findFirst()
                .orElse(null);
    }

    //parakolouthisi aitimatwn
    public Request getRequestByCategory(Category category){
        return requestDatabase.stream()
                .filter(r -> r.getCategory() == category)
                .findFirst()
                .orElse(null);
    }

    //ypovoli aitimatos apo dimoti
    public Request sumbitNewRequest(Citizen citizen, String title, String description, Category category){
        Request newRequest = new Request(nextRequestId++, title, description, category, citizen);
        requestDatabase.add(newRequest);
        return newRequest;
    }

    //yperpsifisi aitimatos apo dimoti
    public boolean upvoteForRequest(Citizen citizen, int requsetId) {
        Request request = getRequestById(requsetId);
        if (request != null && !citizen.getUpvotedRequestIds().contains(requsetId)) {
            request.addUpvote();
            citizen.getUpvotedRequestIds().add(requsetId);
            return true;
        }
        return false; //idi psifismeno h mi egkyro id
    }


    //kataggelia aitimatos
    public boolean fileReport(Citizen citizen, int requestId) {
        Request request = getRequestById(requestId);
        if (request != null && request.getStatus() == RequestStatus.Completed) {
            request.setReportsCounter(request.getReportsCounter() + 1 );

            //epanafora aitimatos stis 10 kataggelies
            if (request.getReportsCounter() >= 10) {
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
    private List<Request> pendingRequests;
    public List<Request> viewPendingRequests(){

        for (Request r: requestDatabase){
            if (r.getCategory().equals(SubmittedAndPending) ) {
                pendingRequests.add(r);
            }
        }
        return pendingRequests;
    }

    //constructor
    public RequestControl() {

    }
}
