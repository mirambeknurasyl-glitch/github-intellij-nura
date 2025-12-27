package models;

import interfaces.IStudy;

public final class Student extends Human implements IStudy {

    private String major;
    private float gpa;
    public static final String UNIVERSITY = "AITU University";

    public Student(int age, String name, boolean isMale, String major, float gpa) {
        super(age, name, isMale);
        this.major = major;
        this.gpa = gpa;
    }
    @Override
    public void getRole() {
        System.out.println("I am a student.");
    }
    @Override
    public void study() {
        System.out.println(name + " is studying " + major);
    }

    @Override
    public void takeExam() {
        System.out.println(name + " is taking an exam.");
    }
    public final void showUniversity() {
        System.out.println("University: " + UNIVERSITY);
    }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public float getGpa() { return gpa; }
    public void setGpa(float gpa) { this.gpa = gpa; }
}
