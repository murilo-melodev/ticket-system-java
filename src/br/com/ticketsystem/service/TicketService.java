package br.com.ticketsystem.service;

import br.com.ticketsystem.model.*;

import java.util.ArrayList;
import java.util.List;

public class TicketService {

    private List<Ticket> tickets = new ArrayList<>();

    public void addBugReport (String environment, String stepsToReproduce, String title,
                              String description, Priority priority, String createdBy){

        BugReport bugReport = new BugReport(environment, stepsToReproduce, title,
                                            description, priority, createdBy);

        tickets.add(bugReport);
    }

    public void addFeatureRequest(String justification, int estimatedDays, String title,
                                  String description,  Priority priority, String createdBy) {

        FeatureRequest featureRequest = new FeatureRequest(justification, estimatedDays, title,
                                                           description, priority, createdBy);

        tickets.add(featureRequest);
    }

    public void addInfrastructureTicket(String affectedServer, boolean isCritical, String title,
                                        String description, Priority priority, String createdBy) {

        InfrastructureTicket infrastructureTicket = new InfrastructureTicket(affectedServer, isCritical,title,
                                                                             description, priority, createdBy);

        tickets.add(infrastructureTicket);
    }

    public void findAll() {
        if(tickets.isEmpty()) {
            System.out.println("No tickets found");
        }else {
            for (Ticket ticket : tickets) {
               ticket.displayDetails();
            }
        }

    }

    public Ticket findById(String id) {
        for(Ticket ticket : tickets) {
            if(ticket.getId().equals(id)) {
                return ticket;
            }
        }
        return null;
    }

    public void removeTicket(String id) {
       Ticket ticket = findById(id);
       if(ticket != null) {
           tickets.remove(ticket);
           System.out.println("Ticket " + id + " removed");
       } else {
           System.out.println("Ticket with id " + id + " not found");
       }
    }

    public void resolveTicket(String id) {
       Ticket ticket = findById(id);
       if(ticket != null) {
           ticket.setStatus(Status.RESOLVED);
           System.out.println("Ticket " + id + " is resolved");
       } else {
           System.out.println("Ticket " + id + " not found");
       }
    }

}
