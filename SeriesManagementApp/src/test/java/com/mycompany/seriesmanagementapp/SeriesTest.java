/*
 * Section B – Unit Tests for Series (JUnit 5)
 * Package: com.mycompany.seriesmanagementapp
 */

package com.mycompany.seriesmanagementapp;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SeriesTest {

    // Capture System.out so we can assert printed console text
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    // ---------- helpers ----------

    /** Build a Series with a Scanner that reads from a scripted String. */
    private Series newSeriesWithInput(String script) {
        Scanner sc = new Scanner(new ByteArrayInputStream(script.getBytes(StandardCharsets.UTF_8)));
        return new Series(sc);
    }

    private void resetOut() { outContent.reset(); }

    // ============================================================
    // TestSearchSeries()  – correct series data is returned/printed
    // ============================================================
    @Test
    public void TestSearchSeries() {
        // Capture data, then search the same id
        String script =
                "101\n" +               // id
                "Extreme Sports\n" +    // name
                "12\n" +                // age
                "10\n" +                // episodes
                "101\n";                // search id
        Series s = newSeriesWithInput(script);

        s.CaptureSeries();
        resetOut();

        s.SearchSeries();
        String out = outContent.toString();

        assertTrue(out.contains("SERIES ID: 101"));
        assertTrue(out.contains("SERIES NAME: Extreme Sports"));
        assertTrue(out.contains("SERIES AGE RESTRICTION: 12"));
        assertTrue(out.contains("SERIES NUMBER OF EPISODES: 10"));
    }

    // ===================================================================
    // TestSearchSeries_SeriesNotFound()  – prints the correct not-found msg
    // ===================================================================
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        Series s = newSeriesWithInput("999\n"); // store is empty, search 999
        s.SearchSeries();
        String out = outContent.toString();
        assertTrue(out.contains("Series with Series Id: 999 was not found!"));
    }

    // ==============================================
    // TestUpdateSeries() – verifies values are updated
    // ==============================================
    @Test
    public void TestUpdateSeries() {
        String script =
                // capture initial series
                "101\nExtreme Sports\n12\n10\n" +
                // update by id
                "101\n" +                 // id to update
                "Extreme Sports 2025\n" + // new name
                "10\n" +                  // new age
                "12\n" +                  // new episodes
                // search to confirm
                "101\n";
        Series s = newSeriesWithInput(script);

        s.CaptureSeries();
        resetOut();

        s.UpdateSeries();
        resetOut();

        s.SearchSeries();
        String out = outContent.toString();

        assertTrue(out.contains("SERIES ID: 101"));
        assertTrue(out.contains("SERIES NAME: Extreme Sports 2025"));
        assertTrue(out.contains("SERIES AGE RESTRICTION: 10"));
        assertTrue(out.contains("SERIES NUMBER OF EPISODES: 12"));
    }

    // ==========================================
    // TestDeleteSeries() – successful delete flow
    // ==========================================
    @Test
    public void TestDeleteSeries() {
        String script =
                // capture
                "101\nExtreme Sports\n12\n10\n" +
                // delete sequence
                "101\n" +   // id to delete
                "y\n"  +    // confirm yes
                // search after delete
                "101\n";
        Series s = newSeriesWithInput(script);

        s.CaptureSeries();
        resetOut();

        s.DeleteSeries();
        String delOut = outContent.toString();
        assertTrue(delOut.contains("WAS deleted!"));
        resetOut();

        s.SearchSeries();
        String searchOut = outContent.toString();
        assertTrue(searchOut.contains("was not found!"));
    }

    // =========================================================
    // TestDeleteSeries_SeriesNotFound() – delete missing series
    // =========================================================
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        Series s = newSeriesWithInput("202\n");
        s.DeleteSeries();
        String out = outContent.toString();
        assertTrue(out.contains("Series with Series Id: 202 was not found!"));
    }

    // =====================================================
    // TestSeriesAgeRestriction_AgeValid() – 2..18 inclusive
    // =====================================================
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        Series s = newSeriesWithInput("");
        assertTrue(s.isAgeRestrictionValid(2));
        assertTrue(s.isAgeRestrictionValid(12));
        assertTrue(s.isAgeRestrictionValid(18));
    }

    // ===========================================================
    // TestSeriesAgeRestriction_SeriesAgeInValid() – outside 2..18
    // ===========================================================
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        Series s = newSeriesWithInput("");
        assertFalse(s.isAgeRestrictionValid(1));
        assertFalse(s.isAgeRestrictionValid(19));
        assertFalse(s.isAgeRestrictionValid(-5));
    }

    // (Note) Exit and Report are not required by Section B's rubric,
    // and Exit calls System.exit(0), which would end the test run.
}