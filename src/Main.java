import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Transport transport = new Transport();

        double distanta;
        int nrColete;
        boolean express, premium;

        // citire distanta
        do {
            System.out.print("Introdu distanta: ");
            distanta = 0;
            if (scanner.hasNextDouble()) {
                distanta = scanner.nextDouble();
            }else{
                scanner.next();
            }
            if(distanta<=0) {
                System.out.println(" ! Distanta invalida ");

            }
        }while (distanta <= 0);

        // citire express
        System.out.print("Livrare express? (true/false): ");
        if (scanner.hasNextBoolean()) {
            express = scanner.nextBoolean();
        } else {
            express = false;
            System.out.println(" > false ");
            scanner.next();
        }

        // citire premium
        System.out.print("Client premium? (true/false): ");
        if (scanner.hasNextBoolean()) {
            premium = scanner.nextBoolean();
        } else {
            premium = false;
            System.out.println(" > false ");
            scanner.next();
        }

        // numar colete
        do {
            System.out.print("Introdu numarul de colete: ");
            nrColete = 0;
            if (scanner.hasNextInt()) {
                nrColete = scanner.nextInt();
            }else{
                scanner.next();
            }
            if(nrColete<=0) {
                System.out.println(" ! Nr. Colete invalid ");
            }
        }while (nrColete <= 0);

        double[] greutatiColete = new double[nrColete];

        // citire greutati
        for (int i = 0; i < nrColete; i++) {
            do {
                System.out.print("Greutate colet " + (i + 1) + ": ");
                if (scanner.hasNextDouble()) {
                    greutatiColete[i] = scanner.nextDouble();
                }else{
                    scanner.next();
                }
                if(greutatiColete[i]<=0) {
                    System.out.println(" ! Greutate invalida ");
                }
            }while (greutatiColete[i] <= 0);
        }

        // calcul transport
        double rezultat = transport.calculeazaPret(distanta,express,premium,greutatiColete);

        // afisare rezultat
        System.out.println("Pret total transport: " + rezultat);

        scanner.close();
    }
}