package com.mycompany.fixmycity.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class UserControlTest {

    private UserControl userControl;

    // This method runs before each test, ensuring a clean state.
    @Before
    public void setUp() {
        userControl = UserControl.getInstance();
        // We must clear the state of the singleton to make tests independent.
        // NOTE: This requires making the lists in UserControl accessible or adding a clear method.
        // For now, we manually clear them.
        userControl.getAllUsers().clear();
        userControl.getCitizens().clear();
        userControl.getEmployees().clear();
        // The private userDatabase map will also be cleared by re-registering users.
    }

    @Test
    public void registerAndGetAllUsers() {
        userControl.registerCitizen("citizen1", "c1", "c1", "c1@test.com", "addr1", "111", "pass");
        userControl.registerCitizen("citizen2", "c2", "c2", "c2@test.com", "addr2", "222", "pass");
        userControl.registerEmployee("employee1", "e1", "e1", "e1@test.com", "pass");
        userControl.registerEmployee("employee2", "e2", "e2", "e2@test.com", "pass");
        
        List<User> allUsers = userControl.getAllUsers();
        assertNotNull(allUsers);
        assertEquals(4, allUsers.size());

        List<Citizen> citizens = userControl.getCitizens();
        assertNotNull(citizens);
        assertEquals(2, citizens.size());

        List<Employee> employees = userControl.getEmployees();
        assertNotNull(employees);
        assertEquals(2, employees.size());
    }

    @Test
    public void getUserByUsername() {
        String username = "testUser_for_search";
        String email = "search@test.com";
        userControl.registerCitizen(username, "Test", "User", email, "addr", "123", "pass");

        User foundUser = userControl.getUserByUsername(username);
        assertNotNull(foundUser);
        assertEquals(username, foundUser.getUsername());
    }

    @Test
    public void registerCitizen_successful() {
        Citizen newCitizen = userControl.registerCitizen("newUser", "New", "User", "new@test.com", "New Address", "1234567890", "newPass");
        assertNotNull(newCitizen);
        assertEquals("newUser", newCitizen.getUsername());
    }

    @Test
    public void registerCitizen_usernameAlreadyExists() {
        userControl.registerCitizen("existingUser", "Existing", "User", "unique1@test.com", "addr", "123", "pass");
        // Try to register again with the same username but different email
        Citizen duplicate = userControl.registerCitizen("existingUser", "Another", "User", "unique2@test.com", "addr2", "456", "pass2");
        assertNull(duplicate); // Should fail and return null
    }

    @Test
    public void registerCitizen_emailAlreadyExists() {
        userControl.registerCitizen("unique1", "Existing", "User", "existing@test.com", "addr", "123", "pass");
        // Try to register again with the same email but different username
        Citizen duplicate = userControl.registerCitizen("unique2", "Another", "User", "existing@test.com", "addr2", "456", "pass2");
        assertNull(duplicate); // Should fail and return null
    }

    @Test
    public void login_success() {
        String email = "login_success@test.com";
        String password = "correct_password";
        userControl.registerCitizen("loginUser", "Login", "User", email, "addr", "123", password);

        User loggedInUser = userControl.login(email, password);
        assertNotNull(loggedInUser);
        assertEquals(email, loggedInUser.getEmail());
    }

    @Test
    public void login_falsePassword() {
        String email = "login_fail@test.com";
        String correctPassword = "correct_password";
        String wrongPassword = "wrong_password";
        userControl.registerCitizen("loginFailUser", "LoginFail", "User", email, "addr", "123", correctPassword);

        User loggedInUser = userControl.login(email, wrongPassword);
        assertNull(loggedInUser); // Should fail and return null
    }

    @Test
    public void login_userNotFound() {
        User loggedInUser = userControl.login("nonexistent@test.com", "any_password");
        assertNull(loggedInUser); // Should fail and return null
    }
}
