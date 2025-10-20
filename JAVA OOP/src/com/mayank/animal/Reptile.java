package com.mayank.animal;

public class Reptile  extends Animal{
    protected String skin, egg;
    protected boolean backbone;

    public Reptile() {
        heightInFeet = 5;
        weightInKilos = 20;
        animalType = "Reptile";
        bloodType = "Cold";
        this.skin = "Dry Skin";
        this.egg = "Soft Shelled";
        this.backbone = true;
    }

    @Override
    public String showInfo() {
        return "Reptile{" +
                "heightInFeet=" + heightInFeet +
                ", weightInKilos=" + weightInKilos +
                ", animalType='" + animalType + '\'' +
                ", bloodType='" + bloodType + '\'' +
                ", skin='" + skin + '\'' +
                ", egg='" + egg + '\'' +
                ", backbone=" + backbone +
                "} " + super.toString();
    }
}
