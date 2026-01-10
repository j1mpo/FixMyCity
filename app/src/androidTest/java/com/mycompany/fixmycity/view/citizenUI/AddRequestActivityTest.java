package com.mycompany.fixmycity.view.citizenUI;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Αυτόματοι έλεγχοι (UI Tests) για την οθόνη προσθήκης νέου αιτήματος (AddRequestActivity).
 */
@RunWith(AndroidJUnit4.class)
public class AddRequestActivityTest {

    /**
     * Σκοπός: Να ελέγξει ότι η προσθήκη ενός νέου αιτήματος είναι επιτυχής
     * όταν ο χρήστης συμπληρώσει όλα τα απαραίτητα πεδία (τίτλο, περιγραφή, κατηγορία)
     * και πατήσει το κουμπί υποβολής.
     */
    @Test
    public void test_successful_request_submission() {
        // TODO: Add test code here
    }

    /**
     * Σκοπός: Να επαληθεύσει ότι εμφανίζεται μήνυμα λάθους (Toast)
     * όταν ο χρήστης προσπαθεί να υποβάλει ένα αίτημα χωρίς να έχει συμπληρώσει τον τίτλο.
     */
    @Test
    public void test_submission_fails_without_title() {
        // TODO: Add test code here
    }
}
