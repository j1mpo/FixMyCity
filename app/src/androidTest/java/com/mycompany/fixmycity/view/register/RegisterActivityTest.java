package com.mycompany.fixmycity.view.register;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Αυτόματοι έλεγχοι (UI Tests) για την οθόνη εγγραφής (RegisterActivity).
 */
@RunWith(AndroidJUnit4.class)
public class RegisterActivityTest {

    @Rule
    public ActivityScenarioRule<RegisterActivity> activityRule = new ActivityScenarioRule<>(RegisterActivity.class);

    /**
     * Σκοπός: Να επαληθεύσει ότι όλα τα πεδία εισαγωγής (username, email κ.λπ.)
     * και τα κουμπιά είναι ορατά κατά την έναρξη της οθόνης.
     */
    @Test
    public void test_all_fields_are_visible() {
        // TODO: Add test code here
    }

    /**
     * Σκοπός: Να ελέγξει την περίπτωση μιας επιτυχημένης εγγραφής. Ο χρήστης συμπληρώνει
     * όλα τα πεδία με έγκυρα δεδομένα και πατάει "Υποβολή".
     * Αναμένεται η επιστροφή στην οθόνη LoginActivity.
     */
    @Test
    public void test_successful_registration() {
        // TODO: Add test code here
    }

    /**
     * Σκοπός: Να ελέγξει ότι εμφανίζεται το κατάλληλο μήνυμα λάθους (Toast)
     * όταν ο χρήστης προσπαθεί να κάνει εγγραφή με ένα email που υπάρχει ήδη.
     */
    @Test
    public void test_registration_with_existing_email() {
        // TODO: Add test code here
    }
}
