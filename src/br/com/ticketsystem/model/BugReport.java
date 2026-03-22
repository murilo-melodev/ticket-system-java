package br.com.ticketsystem.model;

public class BugReport extends Ticket {

    private String environment;
    private String stepsToReproduce;

    public BugReport(String environment, String stepsToReproduce, String title, String description,
                     Priority priority, String createdBy) {
        super(title, description, priority, createdBy);
        this.environment = environment;
        this.stepsToReproduce = stepsToReproduce;
    }

    public String getEnvironment() {
        return environment;
    }

    public String getStepsToReproduce() {
        return stepsToReproduce;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Environment : " + environment);
        System.out.println("Steps To Reproduce : " + stepsToReproduce);
    }



}
