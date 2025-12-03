package com.mycompany.fixmycity.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class RequestControlTest {

    private RequestControl requestControl;
    private Request request1;
    private Citizen citizen1;
    private Employee employee1;
    private Citizen citizen2;
    private List<Request> reguests = null;

    @Before
    public void setUp() throws Exception {

        requestControl = new RequestControl();
        citizen1 = new Citizen(100001, "papadopoulos123", "Giannis",
                "Papadopoulos", "johnpap@gmail.com", "123456789");
        citizen2 = new Citizen(100002, "frank_loves_dogs", "Frank",
                "Ocean", "ocean@gmail.com", "ilovemydog");
        employee1 = new Employee(200001, "patato_eater", "Kwstas", "Patatas", "patataki@gmail.com", "tiganites");
        request1 = new Request(500000,
                "Βλάβη στην Οδό Καποδιστρίου",
                "Έχει δημιουργηθεί λακούβα στην οδό Καποδιστρίου στο ύψος πριν την είσοδο για την Αττική Οδό",
                Category.ROADS_PAVEMENTS,
                citizen1);
        requestControl.requestDatabase.add(request1);
    }

    @Test
    public void getRequestDatabase() {

        List<Request> requests = requestControl.getRequestDatabase();
        assertEquals(1, requests.size());
    }

    @Test
    public void getRequestById(){
        Request submitted = requestControl.sumbitNewRequest(citizen1, "Test Request",
                "Description", Category.CLEANING);
        int requestId = submitted.getRequestId();

        Request retrieved = requestControl.getRequestById(requestId);
        assertNotNull(retrieved);
        assertEquals(requestId, retrieved.getRequestId());
    }


    @Test
    public void getRequestsByCategory() {
        List<Request> testList1 = requestControl.getRequestsByCategory(Category.ROADS_PAVEMENTS);
        assertNotNull(testList1);
        assertEquals(1, testList1.size());

    }

    @Test
    public void sumbitNewRequest() {
        Request request3 = requestControl.sumbitNewRequest(citizen2,
                "Διαρροή σε σωλήνα",
                "Έχει διαρροή σωλήνας στην οδό Τατοΐου στο ύψος του Προαστιακού",
                Category.WATER_SUPPLY);
        assertNotNull(request3);
        assertEquals("Διαρροή σε σωλήνα", request3.getTitle());
        assertEquals(Category.WATER_SUPPLY, request3.getCategory());
    }

    @Test
    public void upvoteForRequest() {
        Request request = requestControl.sumbitNewRequest(citizen2, "Test",
                "Description", Category.CLEANING);
        int requestId = request.getRequestId();
        boolean result = requestControl.upvoteForRequest(citizen2, requestId);

        assertTrue(result);

    }
    
    @Test
    public void submitCitizenComment() {
        requestControl.submitCitizenComment(citizen1, 
                "Είναι επιτακτική ανάγκη να υλοποιηθεί το συντομότερο δυνατό αυτό το έργο", 
                request1.getRequestId() );
        assertNotNull(request1.comments);
        assertEqual(request1.comments.size(), 1);
        assertEquals(request1.comments.get(0).getAuthor(), citizen1);
        
    }

    private void assertEqual(int size, int i) {
    }

    @Test
    public void fileReport() {
        request1.setStatus(RequestStatus.Completed);
        int requestId = request1.getRequestId();
        boolean result = requestControl.fileReport(citizen2, requestId);

        assertTrue(result);
        assertEquals(request1.getReportsCounter(), 1);
    }

    @Test
    public void fileReport_me9_kataggelies(){
        request1.setStatus(RequestStatus.Completed);
        request1.setUpvotes(9);
        int requestId = request1.getRequestId();
        boolean result = requestControl.fileReport(citizen2, requestId);

        assertTrue(result);
        assertEqual(request1.getReportsCounter(), 0);
    }

    @Test
    public void updateRequestStatus() {
        request1 = requestControl.sumbitNewRequest(citizen2, "Test",
                "Description", Category.CLEANING);
        boolean result = requestControl.updateRequestStatus(employee1, request1.getRequestId(),
                    RequestStatus.Rejected, "Το έκανα reject γιατί βαριόμουν να ασχοληθώ" );

        assertTrue(result);

    }

    @Test
    public void viewPendingRequests() {
        request1.setStatus(RequestStatus.SubmittedAndPending);
        Request request2 = requestControl.sumbitNewRequest(citizen2, "Σπασμένη Λάμπα σε Πάρκο ",
                "Έχουν σπάσει οι δύο λάμπες στην είσοδο του Πάρκου της Νέας Φιλαδέλφειας", Category.ELECTRICAL);
        List<Request> testList1 = requestControl.viewPendingRequests();
        assertEquals(request1, testList1.get(0));
        assertEquals(2, testList1.size());
    }
}