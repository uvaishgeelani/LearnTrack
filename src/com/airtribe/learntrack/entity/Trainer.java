package com.airtribe.learntrack.entity;

public class Trainer extends Person {
    private int yearsOfExperience;

    public Trainer(int id, String firstName, String lastName, String email, int yearsOfExperience) {
        super(id, firstName, lastName, email);
        this.yearsOfExperience = yearsOfExperience;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " Years of Experience: " + yearsOfExperience;
    }
}
