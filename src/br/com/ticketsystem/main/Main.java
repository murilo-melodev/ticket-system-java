package br.com.ticketsystem.main;

import br.com.ticketsystem.model.Ticket;
import br.com.ticketsystem.service.TicketService;
import br.com.ticketsystem.view.TicketView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TicketService ticketService = new TicketService();
        TicketView ticketView = new TicketView(ticketService, input);

        int option = 0;
        do {

            System.out.println("==== TICKET ====");
            System.out.println("1 - Manege Tickets");
            System.out.println("0 - Exit");

            option = input.nextInt();
            switch (option) {
                case 1: {
                    ticketView.showMenu();
                    break;
                }
                case 0: {
                    System.out.println("Exiting...");
                    break;
                }

                default: {
                    System.out.println("Ivalid option!");
                }

            }

        } while(option != 0);


    }
}
