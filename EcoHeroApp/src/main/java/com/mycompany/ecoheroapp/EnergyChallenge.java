/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Concrete implementation of Challenge for energy conservation activities.
 * This class demonstrates inheritance by extending the abstract Challenge class.
 * Implements a unique scoring algorithm based on 10-minute blocks.
 * 
 * @author jorry
 */
public class EnergyChallenge extends Challenge {
    
    /**
     * Constructor for EnergyChallenge that calls superclass constructor.
     * Demonstrates constructor chaining and inheritance concepts.
     * 
     * @param id Unique challenge identifier
     * @param name Display name for the energy challenge
     * @param blockPoints Points awarded per 10-minute block
     */
    public EnergyChallenge(String id, String name, int blockPoints) {
        // Call parent constructor with "ENERGY" type
        super(id, name, "ENERGY", blockPoints);
    }
    
    /**
     * Implements the abstract computePoints method from Challenge class.
     * Demonstrates method overriding and polymorphism.
     * For energy challenges, points are awarded in blocks of 10 minutes.
     * This shows a different scoring algorithm than other challenge types.
     * 
     * @param minutesLightsOff Total minutes of energy conservation
     * @return Total points earned (number of 10-minute blocks * base points)
     */
    @Override
    public int computePoints(int minutesLightsOff) {
        // Energy scoring: 1 block = 10 minutes, only complete blocks count
        int completeBlocks = minutesLightsOff / 10;
        return completeBlocks * getBasePoints();
    }
}