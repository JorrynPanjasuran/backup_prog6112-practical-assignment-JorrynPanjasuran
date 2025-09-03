/*
 * Section B – Unit Tests for EcoHero (JUnit 5)
 * These tests validate that the code achieves the desired results as required by the rubric.
 */
package com.mycompany.ecoheroapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Comprehensive unit tests for EcoHeroApp components.
 * Tests validate inheritance, arrays, loops, constructors, and information hiding.
 * 
 * @author jorry
 */
public class EcoHeroAppTest {

    public EcoHeroAppTest() {}

    @BeforeAll
    public static void setUpClass() {}

    @AfterAll
    public static void tearDownClass() {}

    @BeforeEach
    public void setUp() {}

    @AfterEach
    public void tearDown() {}

    // ------------------------------------------------------------
    // Test inheritance & polymorphism: each subclass computes points differently
    // This validates Learning Unit 2 (Introduction to inheritance)
    // ------------------------------------------------------------
    @Test
    public void testPolymorphicPointsCalculation() {
        // Create objects using inheritance hierarchy
        Challenge recycleChallenge = new RecycleChallenge("R01", "Bottles", 2);
        Challenge energyChallenge = new EnergyChallenge("E01", "Lights Off", 5);
        Challenge waterChallenge = new WaterChallenge("W01", "Shorter Shower", 3);

        // Test polymorphic method calls - each subclass uses different calculation
        assertEquals(14, recycleChallenge.computePoints(7));   // 7 items * 2 points each = 14
        assertEquals(15, energyChallenge.computePoints(35));   // 35min = 3 blocks * 5 points = 15
        assertEquals(12, waterChallenge.computePoints(4));     // 4 minutes * 3 points = 12
    }

    // ------------------------------------------------------------
    // Test arrays of objects and accumulation totals
    // This validates array usage and loops requirements
    // ------------------------------------------------------------
    @Test
    public void testArraysAndCompletionTotals() {
        Player player = new Player("Test Player");
        Challenge recycleChallenge = new RecycleChallenge("R01", "Bottles", 2);

        // Create completion objects for array storage
        Completion completion1 = new Completion(recycleChallenge, 5, 0, 0, recycleChallenge.computePoints(5)); // 10 pts
        Completion completion2 = new Completion(recycleChallenge, 3, 0, 1, recycleChallenge.computePoints(3)); // 6 pts

        // Test array operations
        assertTrue(player.addCompletion(completion1));
        player.addToGrid(0, 0, completion1.getPoints());

        assertTrue(player.addCompletion(completion2));
        player.addToGrid(0, 1, completion2.getPoints());

        // Validate totals calculated by loops through arrays
        assertEquals(16, player.totalPoints());
        assertEquals(16, player.totalByType("RECYCLE"));
    }

    // ------------------------------------------------------------
    // Test advanced arrays (4x7 grid) and best day calculation  
    // This validates Learning Unit 1 (Advanced arrays) requirement
    // ------------------------------------------------------------
    @Test
    public void testAdvancedArraysAndBestDay() {
        Player player = new Player("Test Player");
        
        // Test 2D array operations
        player.addToGrid(0, 0, 5);   // Week 1 Monday
        player.addToGrid(0, 1, 10);  // Week 1 Tuesday  
        player.addToGrid(2, 6, 20);  // Week 3 Sunday (should be best day)

        // Test 2D array processing with nested loops
        String bestDayLabel = player.bestDayLabel();
        assertTrue(bestDayLabel.contains("Week 3"));
        assertTrue(bestDayLabel.contains("Sun"));
        assertTrue(bestDayLabel.contains("20 pts"));
    }

    // ------------------------------------------------------------
    // Test constructor and information hiding
    // This validates constructor and information hiding requirements
    // ------------------------------------------------------------
    @Test
    public void testConstructorAndInformationHiding() {
        // Test constructor with parameters
        Challenge challenge = new RecycleChallenge("R01", "Test Challenge", 5);
        
        // Test information hiding - can only access through getters
        assertEquals("R01", challenge.getId());
        assertEquals("Test Challenge", challenge.getName());
        assertEquals("RECYCLE", challenge.getType());
        assertEquals(5, challenge.getBasePoints());
    }

    // ------------------------------------------------------------
    // Test console report generation
    // This validates the console report requirement
    // ------------------------------------------------------------
    @Test
    public void testConsoleReportGeneration() {
        Player player = new Player("Test Player");
        Challenge[] challenges = new Challenge[] {
            new RecycleChallenge("R01","Bottles",2),
            new EnergyChallenge("E01","Lights Off",5),
            new WaterChallenge("W01","Shower",3)
        };

        // Add a completion to test report content
        Completion completion = new Completion(challenges[0], 5, 0, 0, challenges[0].computePoints(5)); // 10 pts
        player.addCompletion(completion);
        player.addToGrid(0, 0, completion.getPoints());

        // Generate report and validate content
        String report = ReportBuilder.buildReport(player, challenges, 3);
        assertTrue(report.contains("ECO REPORT - 2025"));
        assertTrue(report.contains("PLAYER: Test Player"));
        assertTrue(report.contains("TOTAL POINTS: 10"));
        assertTrue(report.contains("RECYCLE POINTS: 10"));
        assertTrue(report.contains("BEST DAY:"));
    }

    // ------------------------------------------------------------
    // Test energy challenge block calculation (specific business logic)
    // This validates polymorphism and inheritance implementation
    // ------------------------------------------------------------
    @Test
    public void testEnergyBlockCalculation() {
        EnergyChallenge energyChallenge = new EnergyChallenge("E01", "Lights Off", 5);
        
        // Test block-based calculation (10 minutes per block)
        assertEquals(0, energyChallenge.computePoints(5));   // Less than 10 minutes = 0 blocks
        assertEquals(5, energyChallenge.computePoints(10));  // Exactly 10 minutes = 1 block
        assertEquals(5, energyChallenge.computePoints(15));  // 15 minutes = 1 block (truncated)
        assertEquals(10, energyChallenge.computePoints(25)); // 25 minutes = 2 blocks
    }

    // ------------------------------------------------------------
    // Test player storage capacity (array bounds)
    // This validates array management and bounds checking
    // ------------------------------------------------------------
    @Test
    public void testPlayerStorageCapacity() {
        Player player = new Player("Test Player");
        Challenge challenge = new RecycleChallenge("R01", "Bottles", 2);
        
        // Player should be able to store many completions
        for (int i = 0; i < 50; i++) {
            Completion completion = new Completion(challenge, 1, 0, 0, 2);
            assertTrue(player.addCompletion(completion), "Should be able to add completion " + i);
        }
        
        // Verify total points calculation works with many entries
        assertEquals(100, player.totalPoints()); // 50 completions * 2 points each
    }

    // ------------------------------------------------------------
    // Test different challenge types work correctly
    // This validates inheritance hierarchy and polymorphism
    // ------------------------------------------------------------
    @Test
    public void testAllChallengeTypes() {
        // Test RecycleChallenge
        RecycleChallenge recycleChallenge = new RecycleChallenge("R01", "Plastic", 3);
        assertEquals(15, recycleChallenge.computePoints(5)); // 5 items * 3 points = 15
        
        // Test WaterChallenge  
        WaterChallenge waterChallenge = new WaterChallenge("W01", "Shower", 4);
        assertEquals(20, waterChallenge.computePoints(5)); // 5 minutes * 4 points = 20
        
        // Test EnergyChallenge
        EnergyChallenge energyChallenge = new EnergyChallenge("E01", "Lights", 6);
        assertEquals(12, energyChallenge.computePoints(20)); // 20 min = 2 blocks * 6 points = 12
    }

    // ------------------------------------------------------------
    // Test weekly grid functionality (2D arrays)
    // This validates Learning Unit 1 advanced arrays requirement
    // ------------------------------------------------------------
    @Test
    public void testWeeklyGridOperations() {
        Player player = new Player("Grid Test Player");
        
        // Test adding to different positions in 2D array
        player.addToGrid(0, 0, 10); // Week 1, Monday
        player.addToGrid(1, 3, 15); // Week 2, Thursday
        player.addToGrid(3, 6, 25); // Week 4, Sunday
        
        // Verify 2D array access
        int[][] grid = player.getWeeklyGrid();
        assertEquals(10, grid[0][0]); // Week 1, Monday
        assertEquals(15, grid[1][3]); // Week 2, Thursday
        assertEquals(25, grid[3][6]); // Week 4, Sunday
        
        // Test cumulative addition to same cell
        player.addToGrid(0, 0, 5); // Add more to Week 1, Monday
        assertEquals(15, grid[0][0]); // Should now be 15 total
    }
}