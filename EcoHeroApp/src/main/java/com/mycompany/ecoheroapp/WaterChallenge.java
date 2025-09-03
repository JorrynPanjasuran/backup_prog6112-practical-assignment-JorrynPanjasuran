/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Concrete implementation of Challenge for water conservation activities.
 * This class demonstrates inheritance by extending the abstract Challenge class.
 * Implements polymorphism through the computePoints method override.
 * 
 * @author jorry
 */
public class WaterChallenge extends Challenge {
    
    /**
     * Constructor for WaterChallenge that calls superclass constructor.
     * Demonstrates constructor chaining and inheritance concepts.
     * 
     * @param id Unique challenge identifier
     * @param name Display name for the water conservation challenge
     * @param perMinutePoints Points awarded per minute of water saved
     */
    public WaterChallenge(String id, String name, int perMinutePoints) {
        // Call parent constructor with "WATER" type
        super(id, name, "WATER", perMinutePoints);
    }
    
    /**
     * Implements the abstract computePoints method from Challenge class.
     * Demonstrates method overriding and polymorphism.
     * For water challenges, points = minutes saved * base points per minute.
     * 
     * @param minutesSaved Number of minutes of water conservation
     * @return Total points earned (minutes * base points per minute)
     */
    @Override
    public int computePoints(int minutesSaved) {
        // Water scoring: each minute saved gives base points
        return minutesSaved * getBasePoints();
    }
}