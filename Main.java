import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vagfordon> fordonsLista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("1. Skapa Bil\n2. Skapa Lastbil\n3. Skapa Buss\n4. Skapa Motorcykel\n5. Lista fordon\n6. Avsluta");
            int val = sc.nextInt();
            sc.nextLine(); 

            try {
                switch (val) {
                    case 1:
                        System.out.println("Registreringsnummer:");
                        String regBil = sc.nextLine();
                        System.out.println("Ägare:");
                        String agareBil = sc.nextLine();
                        System.out.println("Färg:");
                        String fargBil = sc.nextLine();
                        System.out.println("Vikt (kg):");
                        double viktBil = sc.nextDouble();
                        System.out.println("Sittplatser:");
                        int sittplatser = sc.nextInt();
                        sc.nextLine();
                        fordonsLista.add(new Bil(regBil, agareBil, fargBil, viktBil, sittplatser));
                        break;

                    case 2:
                        System.out.println("Registreringsnummer:");
                        String regLast = sc.nextLine();
                        System.out.println("Ägare:");
                        String agareLast = sc.nextLine();
                        System.out.println("Färg:");
                        String fargLast = sc.nextLine();
                        System.out.println("Vikt (kg):");
                        double viktLast = sc.nextDouble();
                        System.out.println("Lastkapacitet (kg):");
                        double lastkap = sc.nextDouble();
                        sc.nextLine();
                        fordonsLista.add(new Lastbil(regLast, agareLast, fargLast, viktLast, lastkap));
                        break;

                    case 3:
                        System.out.println("Registreringsnummer:");
                        String regBuss = sc.nextLine();
                        System.out.println("Ägare:");
                        String agareBuss = sc.nextLine();
                        System.out.println("Färg:");
                        String fargBuss = sc.nextLine();
                        System.out.println("Vikt (kg):");
                        double viktBuss = sc.nextDouble();
                        System.out.println("Antal säten:");
                        int saten = sc.nextInt();
                        sc.nextLine();
                        fordonsLista.add(new Buss(regBuss, agareBuss, fargBuss, viktBuss, saten));
                        break;

                    case 4:
                        System.out.println("Registreringsnummer:");
                        String regMC = sc.nextLine();
                        System.out.println("Ägare:");
                        String agareMC = sc.nextLine();
                        System.out.println("Färg:");
                        String fargMC = sc.nextLine();
                        System.out.println("Vikt (kg):");
                        double viktMC = sc.nextDouble();
                        sc.nextLine();
                        fordonsLista.add(new Motorcykel(regMC, agareMC, fargMC, viktMC));
                        break;

                    case 5:
                        for (Vagfordon v : fordonsLista) {
                            System.out.println(v);
                        }
                        break;

                    case 6:
                        running = false;
                        break;

                    default:
                        System.out.println("Fel val!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Fel: " + e.getMessage());
                sc.nextLine(); 
            }
        }

        sc.close();
    }
}
