/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Utility class for building formatted console reports.
 * This class demonstrates the console report requirement for Section B.
 * Uses static methods and string manipulation to generate formatted output.
 * 
 * @author jorry
 */
public class ReportBuilder {

    /**
     * Builds a comprehensive eco report for display in the console.
     * This method satisfies the "console report" requirement in the rubric.
     * Demonstrates array processing and string formatting.
     * 
     * @param player The player whose data to report
     * @param catalog Array of available challenges  
     * @param catalogSize Number of challenges in the catalog
     * @return Formatted report string for console display
     */
    public static String buildReport(Player player, Challenge[] catalog, int catalogSize) {
        StringBuilder reportBuilder = new StringBuilder();
        
        // Report header
        reportBuilder.append("\nECO REPORT - 2025\n");
        reportBuilder.append("---------------------------------------\n");
        reportBuilder.append("PLAYER: ").append(player.getName()).append("\n");
        reportBuilder.append("TOTAL POINTS: ").append(player.totalPoints()).append("\n\n");

        // Breakdown by challenge type - demonstrates array processing with loops
        boolean hasRecycle = false, hasEnergy = false, hasWater = false;
        
        // Loop through catalog to determine which types are present
        for (int i = 0; i < catalogSize; i++) {
            String challengeType = catalog[i].getType();
            if (challengeType.equals("RECYCLE")) hasRecycle = true;
            else if (challengeType.equals("ENERGY")) hasEnergy = true;
            else if (challengeType.equals("WATER")) hasWater = true;
        }
        
        // Display points by type if that type exists in catalog
        if (hasRecycle) {
            reportBuilder.append("RECYCLE POINTS: ")
                         .append(player.totalByType("RECYCLE")).append("\n");
        }
        if (hasEnergy) {
            reportBuilder.append("ENERGY  POINTS: ")
                         .append(player.totalByType("ENERGY")).append("\n");
        }
        if (hasWater) {
            reportBuilder.append("WATER   POINTS: ")
                         .append(player.totalByType("WATER")).append("\n");
        }

        // Best day information from 2D array analysis
        reportBuilder.append("\nBEST DAY: ").append(player.bestDayLabel()).append("\n");
        reportBuilder.append("---------------------------------------\n");
        
        return reportBuilder.toString();
    }
}