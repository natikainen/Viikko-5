package main;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Anna tehtaalle nimi: ");
        String factoryName = sc.nextLine();

        Factory factory = new Factory(factoryName);

        boolean exit = false;

        while (!exit) {
            System.out.println("1) Lisää kone");
            System.out.println("2) Listaa kaikki koneet");
            System.out.println("0) Lopeta ohjelma");

            if (sc.hasNext()) {
                String stringInput = sc.nextLine();
                int i = Integer.parseInt(stringInput);

                switch (i) {
                    case 1:
                        System.out.println("Anna koneen tyyppi: ");
                        String type = sc.nextLine();

                        System.out.println("Anna koneen malli: ");
                        String model = sc.nextLine();

                        System.out.println("Anna työntekijän nimi: ");
                        String workerName = sc.nextLine();

                        System.out.println("Anna työntekijän ammattinimike: ");
                        String workerRole = sc.nextLine();

                        Worker worker = new Worker(workerName, workerRole);
                        Machine machine = new Machine(type, model, worker);

                        factory.addMachine(machine);
                        System.out.println("Kone lisätty!");
                        break;
                    
                    case 2:
                        System.out.println("Tehtaasta " + factoryName + " löytyy seuraavat koneet:");
                        for (Machine m : factory.getMachines()) {
                            System.out.print(m.getMachineDetails());
                            System.out.println();
                        }
                        break;

                    case 0:
                        System.out.println("Kiitos ohjelman käytöstä.");
                        break;

                    default:
                        System.out.println("Syöte oli väärin");
                        break;
                }
            }
        } sc.close();
    } 
}   