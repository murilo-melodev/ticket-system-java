package br.com.ticketsystem.model;

public class FeatureRequest extends Ticket{

    private String justification;
    private int estimatedDays;

    public FeatureRequest(String justification, int estimatedDays, String title,
                          String description, Priority priority,String createdBy) {
        super(title, description, priority, createdBy);
        this.justification = justification;
        this.estimatedDays = estimatedDays;
    }

    public String getJustification() {
        return justification;
    }

    public int getEstimatedDays() {
        return estimatedDays;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Justification: " + justification);
        System.out.println("Estimated Days: " + estimatedDays);
    }
}
