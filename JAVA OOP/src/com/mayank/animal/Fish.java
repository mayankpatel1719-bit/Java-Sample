package com.mayank.animal;

public class Fish extends Animal{
    protected boolean waterBone;
    protected boolean gills;

    public Fish() {
        animalType = "Fish";
        this.waterBone = true;
        this.gills = true;
    }

    @Override
    public String showInfo() {
        return "Fish{" +
                "heightInFeet=" + heightInFeet +
                ", weightInKilos=" + weightInKilos +
                ", animalType='" + animalType + '\'' +
                ", bloodType='" + bloodType + '\'' +
                ", waterBone=" + waterBone +
                ", gills=" + gills +
                "} " + super.toString();
    }
}
