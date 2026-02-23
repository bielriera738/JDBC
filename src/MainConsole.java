import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VisitaMedicaRepository repo = new VisitaMedicaRepository();
        int opcio = 0;

        do {
            System.out.println("\n--- CRUD VISITES MÈDIQUES ---");
            System.out.println("1. Afegir Visita");
            System.out.println("2. Veure totes les visites");
            System.out.println("3. Sortir");
            System.out.print("Tria una opció: ");
            
            try {
                opcio = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer

                switch (opcio) {
                    case 1:
                        afegirVisita(scanner, repo);
                        break;
                    case 2:
                        veureTotes(repo);
                        break;
                    case 3:
                        System.out.println("Sortint...");
                        break;
                    default:
                        System.out.println("Opció invàlida. Introdueix un número entre 1-3.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("❌ Error: Introdueix un número vàlid (1-3).");
                if (scanner.hasNextLine()) {
                    scanner.nextLine(); // Limpiar el buffer
                }
                opcio = 0;
            } catch (java.util.NoSuchElementException e) {
                System.out.println("\n✅ Programa tancat.");
                opcio = 3;
            } catch (Exception e) {
                System.out.println("❌ Error inespesat: " + e.getMessage());
                opcio = 3;
            }
        } while (opcio != 3);
        
        scanner.close();
    }

    private static void afegirVisita(Scanner scanner, VisitaMedicaRepository repo) {
        try {
            System.out.print("Nom del pacient: ");
            String pacient = scanner.nextLine().trim();
            if (pacient.isEmpty()) {
                System.out.println("❌ El nom del pacient no pot estar buit.");
                return;
            }

            System.out.print("Nom del metge: ");
            String metge = scanner.nextLine().trim();
            if (metge.isEmpty()) {
                System.out.println("❌ El nom del metge no pot estar buit.");
                return;
            }

            LocalDate data = null;
            boolean dataValida = false;
            while (!dataValida) {
                System.out.print("Data (YYYY-MM-DD): ");
                try {
                    data = LocalDate.parse(scanner.nextLine().trim());
                    dataValida = true;
                } catch (DateTimeParseException e) {
                    System.out.println("❌ Format invàlid. Utilitza el format YYYY-MM-DD (exemple: 2026-02-23)");
                }
            }

            System.out.print("Diagnòstic: ");
            String diag = scanner.nextLine().trim();
            if (diag.isEmpty()) {
                System.out.println("❌ El diagnòstic no pot estar buit.");
                return;
            }

            VisitaMedica novaVisita = new VisitaMedica(pacient, metge, data, diag);
            repo.crear(novaVisita);
            System.out.println("✅ Visita afegida correctament.");
        } catch (Exception e) {
            System.out.println("❌ Error grave al afegir la visita:");
            System.out.println("   Tipo: " + e.getClass().getSimpleName());
            System.out.println("   Missatge: " + e.getMessage());
            System.out.println("\n⚠️  Verifica:");
            System.out.println("   1. ¿MySQL está ejecutándose?");
            System.out.println("   2. ¿La base de datos C2526_M0486_RA2 existe?");
            System.out.println("   3. ¿La contraseña es correcta en ConexioDB.java?");
            e.printStackTrace();
        }
    }

    private static void veureTotes(VisitaMedicaRepository repo) {
        try {
            var visites = repo.obtenirTotes();
            if (visites.isEmpty()) {
                System.out.println("ℹ️ No hi ha visites guardades.");
            } else {
                System.out.println("\n--- LLISTAT DE VISITES ---");
                for (VisitaMedica v : visites) {
                    System.out.println(v);
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Error al recuperar les visites: " + e.getMessage());
        }
    }
}