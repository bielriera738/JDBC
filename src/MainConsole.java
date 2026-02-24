import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MainConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VisitaMedicaRepository repo = new VisitaMedicaRepository();
        int opcio = 0;

        do {
            System.out.println("\n╔═════════════════════════════════════╗");
            System.out.println("║     CRUD VISITES MÈDIQUES          ║");
            System.out.println("╠═════════════════════════════════════╣");
            System.out.println("║ 1. Afegir Visita                    ║");
            System.out.println("║ 2. Veure totes les visites          ║");
            System.out.println("║ 3. Buscar visita per ID             ║");
            System.out.println("║ 4. Actualitzar Visita               ║");
            System.out.println("║ 5. Eliminar Visita                  ║");
            System.out.println("║ 6. Sortir                           ║");
            System.out.println("╚═════════════════════════════════════╝");
            System.out.print("Tria una opció (1-6): ");
            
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
                        buscarPerID(scanner, repo);
                        break;
                    case 4:
                        actualitzarVisita(scanner, repo);
                        break;
                    case 5:
                        eliminarVisita(scanner, repo);
                        break;
                    case 6:
                        System.out.println("✅ Sortint...");
                        break;
                    default:
                        System.out.println("❌ Opció invàlida. Introdueix un número entre 1-6.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("❌ Error: Introdueix un número vàlid (1-6).");
                if (scanner.hasNextLine()) {
                    scanner.nextLine(); // Limpiar el buffer
                }
                opcio = 0;
            } catch (java.util.NoSuchElementException e) {
                System.out.println("\n✅ Programa tancat.");
                opcio = 6;
            } catch (Exception e) {
                System.out.println("❌ Error inespesat: " + e.getMessage());
                opcio = 6;
            }
        } while (opcio != 6);
        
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

    private static void buscarPerID(Scanner scanner, VisitaMedicaRepository repo) {
        try {
            System.out.print("Introdueix l'ID de la visita: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            VisitaMedica visita = repo.obtenirPerID(id);
            if (visita != null) {
                System.out.println("\n--- VISITA TROBADA ---");
                System.out.println(visita);
            } else {
                System.out.println("❌ No es va trobar cap visita amb ID: " + id);
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ L'ID ha de ser un número enter vàlid.");
            scanner.nextLine(); // Limpiar el buffer
        } catch (Exception e) {
            System.out.println("❌ Error al buscar la visita: " + e.getMessage());
        }
    }

    private static void actualitzarVisita(Scanner scanner, VisitaMedicaRepository repo) {
        try {
            System.out.print("Introdueix l'ID de la visita a actualitzar: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            VisitaMedica visitaExistent = repo.obtenirPerID(id);
            if (visitaExistent == null) {
                System.out.println("❌ No es va trobar cap visita amb ID: " + id);
                return;
            }

            System.out.println("\n--- DADES ACTUALS ---");
            System.out.println(visitaExistent);
            System.out.println("\n--- INTRODUEIX LES NOVES DADES ---");

            System.out.print("Nom del pacient (ENTER per mantenir '" + visitaExistent.getNomPacient() + "'): ");
            String pacient = scanner.nextLine().trim();
            if (pacient.isEmpty()) {
                pacient = visitaExistent.getNomPacient();
            }

            System.out.print("Nom del metge (ENTER per mantenir '" + visitaExistent.getNomMetge() + "'): ");
            String metge = scanner.nextLine().trim();
            if (metge.isEmpty()) {
                metge = visitaExistent.getNomMetge();
            }

            LocalDate data = visitaExistent.getData();
            boolean dataValida = false;
            while (!dataValida) {
                System.out.print("Data (YYYY-MM-DD, ENTER per mantenir '" + data + "'): ");
                String dataStr = scanner.nextLine().trim();
                if (dataStr.isEmpty()) {
                    dataValida = true;
                } else {
                    try {
                        data = LocalDate.parse(dataStr);
                        dataValida = true;
                    } catch (DateTimeParseException e) {
                        System.out.println("❌ Format invàlid. Utilitza YYYY-MM-DD");
                    }
                }
            }

            System.out.print("Diagnòstic (ENTER per mantenir '" + visitaExistent.getDiagnostic() + "'): ");
            String diag = scanner.nextLine().trim();
            if (diag.isEmpty()) {
                diag = visitaExistent.getDiagnostic();
            }

            VisitaMedica visitaActualitzada = new VisitaMedica(id, pacient, metge, data, diag);
            repo.actualitzar(visitaActualitzada);
            System.out.println("✅ Visita actualitzada correctament.");

        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ Error: L'ID ha de ser un número enter vàlid.");
            scanner.nextLine(); // Limpiar el buffer
        } catch (Exception e) {
            System.out.println("❌ Error al actualitzar la visita: " + e.getMessage());
        }
    }

    private static void eliminarVisita(Scanner scanner, VisitaMedicaRepository repo) {
        try {
            System.out.print("Introdueix l'ID de la visita a eliminar: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            VisitaMedica visita = repo.obtenirPerID(id);
            if (visita == null) {
                System.out.println("❌ No es va trobar cap visita amb ID: " + id);
                return;
            }

            System.out.println("\n--- VISITA A ELIMINAR ---");
            System.out.println(visita);
            System.out.print("\n¿Estàs segur que vols eliminar aquesta visita? (S/N): ");
            String confirmacio = scanner.nextLine().trim().toUpperCase();

            if (confirmacio.equals("S")) {
                repo.eliminar(id);
                System.out.println("✅ Visita eliminada correctament.");
            } else {
                System.out.println("ℹ️ Operació cancel·lada.");
            }

        } catch (java.util.InputMismatchException e) {
            System.out.println("❌ Error: L'ID ha de ser un número enter vàlid.");
            scanner.nextLine(); // Limpiar el buffer
        } catch (Exception e) {
            System.out.println("❌ Error al eliminar la visita: " + e.getMessage());
        }
    }
}