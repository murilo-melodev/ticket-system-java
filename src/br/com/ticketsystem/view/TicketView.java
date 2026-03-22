package br.com.ticketsystem.view;

import br.com.ticketsystem.model.Priority;
import br.com.ticketsystem.model.Ticket;
import br.com.ticketsystem.service.TicketService;

import java.util.Scanner;

public class TicketView {
     private TicketService ticketService;
     private Scanner input;

     public TicketView(TicketService ticketService, Scanner input) {
         this.ticketService = ticketService;
         this.input = input;
     }

     public void showMenu() {


         int option = 0;
         do {

             System.out.println("==== TICKET SYSTEM ====");
             System.out.println("1 - Add bug Report");
             System.out.println("2 - Add Feature Request");
             System.out.println("3 - Add Infrastructure Ticket");
             System.out.println("4 - List All Tickts");
             System.out.println("5 - Find Ticket by ID");
             System.out.println("6 - Resolve Ticket");
             System.out.println("7 - Remove Ticket");
             System.out.println("0 - Exit");

             option = input.nextInt();
             switch (option) {

                 case 1:{
                     System.out.println("Describe the environment:");
                     String environment =  input.next();

                     System.out.println("Steps to reproduce:");
                     String stepsToReproduce =  input.next();

                     System.out.println("Ticket title:");
                     String title =  input.next();

                     System.out.println("Enter description:");
                     String description =  input.next();

                     System.out.println("Priority:");
                     System.out.println("1- LOW");
                     System.out.println("2- MEDIUM");
                     System.out.println("3- HIGH");
                     System.out.println("4- CRITICAL");

                     int priorityUser =  input.nextInt();
                     Priority priority;
                     switch (priorityUser) {
                         case 1:{
                             priority = Priority.LOW; break;
                         }
                         case 2:{
                             priority = Priority.MEDIUM; break;
                         }
                         case 3:{
                             priority = Priority.HIGH; break;
                         }
                         default: {
                             priority = Priority.CRITICAL; break;
                         }

                     }

                     System.out.println("Created by:");
                     String createdBy =  input.next();

                     ticketService.addBugReport(environment, stepsToReproduce, title, description, priority, createdBy);
                     break;

                 }

                 case 2:{

                     System.out.println("Justification: ");
                     String justification =  input.next();

                     System.out.println("Estimated days:");
                     int estimatedDays = input.nextInt();

                     System.out.println("Request title:");
                     String title =  input.next();

                     System.out.println("Enter description:");
                     String description =  input.next();

                     System.out.println("Priority:");
                     System.out.println("1- LOW");
                     System.out.println("2- MEDIUM");
                     System.out.println("3- HIGH");
                     System.out.println("4- CRITICAL");

                     int priorityUser =  input.nextInt();
                     Priority priority;
                     switch (priorityUser) {
                         case 1:{
                             priority = Priority.LOW; break;
                         }
                         case 2:{
                             priority = Priority.MEDIUM; break;
                         }
                         case 3:{
                             priority = Priority.HIGH; break;

                         }
                         default: {
                             priority = Priority.CRITICAL; break;
                         }
                     }
                     System.out.println("Created by:");
                     String createdBy =  input.next();
                     ticketService.addFeatureRequest(justification, estimatedDays, title, description, priority, createdBy);
                     break;

                 }

                 case 3:{

                     System.out.println("Affected server:");
                     String affectedServer =  input.next();

                     System.out.println("Is it critical? 1- Yes / 2- No");
                     boolean isCritical = input.nextInt() == 1;

                     System.out.println("Enter description:");
                     String title =  input.next();

                     System.out.println("Descripiton");
                     String description =  input.next();


                     System.out.println("Priority:");
                     System.out.println("1- LOW");
                     System.out.println("2- MEDIUM");
                     System.out.println("3- HIGH");
                     System.out.println("4- CRITICAL");

                     int priorityUser =  input.nextInt();
                     Priority priority;
                     switch (priorityUser) {
                         case 1: {
                             priority = Priority.LOW;
                             break;
                         }
                         case 2: {
                             priority = Priority.MEDIUM;
                             break;
                         }
                         case 3: {
                             priority = Priority.HIGH;
                             break;
                         }
                         default: {
                             priority = Priority.CRITICAL;
                             break;
                         }
                     }

                         System.out.println("Digite o nome do titulo do ticket:");
                         String createdBy = input.next();

                     ticketService.addInfrastructureTicket(affectedServer, isCritical, title, description, priority, createdBy);
                     break;
                     }

                 case 4:{
                     ticketService.findAll();
                     break;
                 }

                 case 5:{
                     System.out.println("Enter Ticket ID: ");
                     String idUser = input.next();
                     Ticket ticket = ticketService.findById(idUser);
                     if (ticket != null) {
                         ticket.displayDetails();
                     } else {
                         System.out.println("Ticket not found");
                     }
                     break;
                 }

                 case 6:{
                     System.out.println("Enter Ticket ID: ");
                     String idUser = input.next();
                     ticketService.resolveTicket(idUser);
                     break;
                 }

                 case 7:{
                     System.out.println("Enter Ticket ID: ");
                     String idUser = input.next();
                     ticketService.removeTicket(idUser);
                     break;
                 }


                 case 0:{
                     System.out.println("Exiting...");
                     break;
                 }

                 default:{
                     System.out.println("Invalid option");
                 }

             }

         } while(option != 0);

     }

}
