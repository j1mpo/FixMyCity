package com.mycompany.fixmycity.view.login;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Αυτόματοι έλεγχοι (UI Tests) για την οθόνη σύνδεσης (LoginActivity).
 */
@RunWith(AndroidJUnit4.class)
public class LoginActivityTest {

    // Αυτός ο κανόνας (Rule) διασφαλίζει ότι η LoginActivity ξεκινά πριν από κάθε τεστ.
    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule = new ActivityScenarioRule<>(LoginActivity.class);

    /**
     * Σκοπός: Να ελέγξει ότι τα βασικά στοιχεία της οθόνης (πεδία email, κωδικού και κουμπί submit)
     * εμφανίζονται σωστά όταν ανοίγει η οθόνη.
     */
    @Test
    public void test_UI_components_are_visible() {
        // TODO: Add code here to check for visibility of UI components
    }

    /**
     * Σκοπός: Να ελέγξει τη ροή μιας επιτυχημένης σύνδεσης για έναν απλό πολίτη.
     * Αναμένεται η μετάβαση στην οθόνη citizenUI_activity.
     */
    @Test
    public void test_successful_login_for_citizen() {
        // TODO: Add code to type credentials, click login, and verify intent
    }

    /**
     * Σκοπός: Να ελέγξει ότι εμφανίζεται το μήνυμα λάθους (Toast)
     * όταν ο χρήστης δίνει λάθος στοιχεία σύνδεσης.
     */
    @Test
    public void test_failed_login_shows_error_message() {
        // TODO: Add code to type wrong credentials, click login, and verify toast message
    }
}
