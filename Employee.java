package models;

import interfaces.IStudy;
import interfaces.IWork;

public class Employee extends Human implements IWork, IStudy {

    private String position;
    private float hourlyRate;

    public Employee(int age, String name, boolean isMale, String position, float hourlyRate) {
        super(age, name, isMale);
        this.position = position;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public void getRole() {
        System.out.println("I am an employee.");
    }
    @Override
    public void work() {
        System.out.println(name + " is working as " + position);
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * 160; // monthly estimate
    }
    @Override
    public void study() {
        System.out.println(name + " is improving professional skills.");
    }

    @Override
    public void takeExam() {
        System.out.println(name + " passed a certification exam.");
    }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public float getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(float hourlyRate) { this.hourlyRate = hourlyRate; }
}
