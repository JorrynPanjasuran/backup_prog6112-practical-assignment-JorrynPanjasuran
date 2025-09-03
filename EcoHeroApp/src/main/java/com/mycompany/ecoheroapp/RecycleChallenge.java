/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecoheroapp;

/**
 * Concrete implementation of Challenge for recycling activities.
 * This class demonstrates inheritance by extending the abstract Challenge class.
 * Implements polymorphism through the computePoints method override.
 * 
 * @author jorryn
 */
public class RecycleChallenge extends Challenge {
    
    /**
     * Constructor for RecycleChallenge that calls superclass constructor.
     * Demonstrates constructor chaining and inheritance concepts.
     * 
     * @param id Unique challenge identifier
     * @param name Display name for the recycling challenge
     * @param perItemPoints Points awarded per item recycled
     */
    public RecycleChallenge(String id, String name, int perItemPoints) {
        // Call parent constructor with "RECYCLE" type
        super(id, name, "RECYCLE", perItemPoints);
    }
    
    /**
     * Implements the abstract computePoints method from Challenge class.
     * Demonstrates method overriding and polymorphism.
     * For recycling challenges, points = quantity * base points.
     * 
     * @param quantity Number of items recycled
     * @return Total points earned (quantity * base points per item)
     */
    @Override
    public int computePoints(int quantity) {
        // Simple multiplication: each item gives base points
        return quantity * getBasePoints();
    }
}