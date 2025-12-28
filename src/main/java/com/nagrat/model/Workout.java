package com.nagrat.model;

import java.sql.Timestamp;

public class Workout {
    // Initialise private variables
    private int workoutID;
    private String workoutName;
    private String workoutType;
    private double duration;
    private double distance;
    private int calories;
    private Timestamp workoutDate;
    private String notes;

    // Public getters
    public int getWorkoutID() {
        return this.workoutID;
    }

    public String getWorkoutName() {
        return this.workoutName;
    }

    public String getWorkoutType() {
        return this.workoutType;
    }

    public double getDuration() {
        return this.duration;
    }
    
    public double getDistance() {
        return this.distance;
    }

    public int getCalories() {
        return this.calories;
    }

    public Timestamp getWorkoutDate() {
        return this.workoutDate;
    }

    public String getNotes() {
        return this.notes;
    }

    // Public setters
    public void setWorkoutID(int newWorkoutID) {
        this.workoutID = newWorkoutID;
    }

    public void setWorkoutName(String newWorkoutName) {
        this.workoutName = newWorkoutName;
    }

    public void setWorkoutType(String newWorkoutType) {
        this.workoutType = newWorkoutType;
    }
    
    public void setDuration(double newDuration) {
        this.duration = newDuration;
    }

    public void setDistance(double newDistance) {
        this.distance = newDistance;
    }

    public void setCalories(int newCalories) {
        this.calories = newCalories;
    }

    public void setWorkoutDate(Timestamp newWorkoutDate) {
        this.workoutDate = newWorkoutDate;
    }

    public void setNotes(String newNotes) {
        this.notes = newNotes;
    }
}
