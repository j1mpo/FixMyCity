package com.mycompany.fixmycity.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class UserControlTest {

    private UserControl userControl;
    private Citizen citizen1;
    private Citizen citizen2;
    private Employee employee1;
    private Employee employee2;
    private Request request1;
    private Request request2;

    @Before
    public void setUp() throws Exception {
        userControl = new UserControl();
        citizen1 = new Citizen(100001, "jim-only", "Jim",
                "Only", "jim@yahoomail.com", "231105");
        citizen2 = new Citizen(100002, "iwannou_1980", "Katerina",
                "Iwannou", "k.iwannou@gmail.com", "kaiti12345");
        employee1 = new Employee(200001, "vasiliki_p25", "Vasiliki",
                "Petrou", "vasilpetr@gmail.com", "ilovemycat62");
        employee2 = new Employee(200002, "periklis_xr", "Periklis",
                "Xristodoulou", "per0xrist@gmail.com", "123mexri9");
        request1 = new Request(500001, "Αδέσποτα σε Παιδική Χαρά",
                "Εδώ και 1μιση εβδομάδα δύο κουταβάκια αδέσποτα βρίσκονται στην παιδική χαρα δίπλα από το 2ο δημοτικό, χωρίς ίχνος της μητέρας τους",
                 Category.STRAY_ANIMALS, citizen1);
        request2 = new Request(500002, "Βλάβη στον 4ο παιδικό σταθμό",
                "Τις τελευταίες 4 μέρες έχουν σπάσει τα κάγκελα στο προαύλιο του 4ου παιδικού σταθμού και τα παιδία βρίσκονται σε κίνδυνο να τραυματιστούν",
                Category.OTHER_GENERAL, citizen2);
    }

    @Test
    public void getAllUsers() {
        userControl.getAllUsers().add(citizen1);
        userControl.getAllUsers().add(citizen2);
        userControl.getAllUsers().add(employee1);
        userControl.getAllUsers().add(employee2);
        List<User> testlist1= userControl.getAllUsers();
        assertNotNull(testlist1);
        assertEquals(testlist1.size(), 4);
    }

    @Test
    public void getCitizens() {
        userControl.getCitizens().add(citizen1);
        userControl.getCitizens().add(citizen2);
        List<Citizen> testlist2 = userControl.getCitizens();
        assertNotNull(testlist2);
        assertEquals(testlist2.size(), 2);
    }

    @Test
    public void getEmployees() {
        userControl.getEmployees().add(employee1);
        userControl.getEmployees().add(employee2);
        List<Employee> testlist3 = userControl.getEmployees();
        assertNotNull(testlist3);
        assertEquals(testlist3.size(), 2);
    }

    @Test
    public void getUserByUsername() {
        String username = "21iwannis_iwannou12";

                Citizen registered = userControl.registerCitizen(
                username,
                "Ioannis",
                "Iwannou",
                "iwannou@gmail.com",
                "Αθήνα",
                2109876543,
                "password123"
        );

        User user1 = userControl.getUserByUsername(username);

        assertNotNull(user1);
        assertEquals(registered, user1);
        assertEquals(username, user1.getUsername());

    }

    @Test
    public void registerCitizen_successful() {
        String username = "johnathan1955";
        String firstName = "Johnathan";
        String lastName = "Federick";
        String email = "johnf@gmail.com";
        String address = "Αθήνα, Πατησίων 100";
        int phoneNum = 2101234567;
        String password = "securePass123";

        Citizen citizen3 = userControl.registerCitizen(username, firstName, lastName,
                email, address, phoneNum, password);

        assertNotNull(citizen3);
        assertEquals(username, citizen3.getUsername());
        assertTrue(citizen3.getUserId() >= 100000);
    }
    @Test
    public void registerCitizen_usernameAlreadyExists() {
        userControl.registerCitizen("giakoumakis42", "Hlias", "Giakoumakis",
                "giak@gmail.com", "Αθήνα",
                2101234567, "pass123");

        // Act - προσπάθεια εγγραφής με το ίδιο username
        Citizen duplicate = userControl.registerCitizen("giakoumakis42", "Petros", "Giakoumakis",
                "petran@gmail.com", "Θεσσαλονίκη",
                2131234562, "pass456");
        assertNull(duplicate);
    }

    @Test
    public void login_success() {
        String username = "vladimiros_x87";
        String password = "securePass123";
        userControl.registerCitizen(username, "Vladimiros", "Alexiou",
                "vlad@gmail.com", "123456789",
                2101234567, password);

        User loggedInUser = userControl.login(username, password);
        assertNotNull(loggedInUser);
        assertEquals(loggedInUser.getUsername(), loggedInUser.getUsername());
        assertTrue(loggedInUser instanceof Citizen);
    }

    @Test
    public void login_falsepassword(){
        User loggedInUser = userControl.login(citizen1.getUsername(), citizen2.getPassword()); //epitides lathos password
        assertNull(loggedInUser);
    }
}