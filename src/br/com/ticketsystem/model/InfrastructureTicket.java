package br.com.ticketsystem.model;

public class InfrastructureTicket extends Ticket {

    private String affectedServer;
    private boolean isCritical;

    public InfrastructureTicket (String affectedServer, boolean isCritical, String title,
                                 String description, Priority priority, String cratedBy)  {
        super(title, description, priority, cratedBy);
        this.affectedServer = affectedServer;
        this.isCritical = isCritical;
    }

    public String getAffectedServer() {
        return affectedServer;
    }

    public boolean isCritical() {
        return isCritical;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Affected Server: " + affectedServer);
        System.out.println("Critical Status: " + isCritical);
    }
}
