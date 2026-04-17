package view;

import controller.DokumentController;
import model.Dokument;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Klasa ConsoleView ofron ndërfaqen tekstuale të aplikacionit.
 */
public class ConsoleView {

    private DokumentController controller;
    private Scanner scanner;

    public ConsoleView() {
        controller = new DokumentController();
        scanner = new Scanner(System.in);
    }

    /**
     * Nis menunë kryesore të aplikacionit console.
     */
    public void shfaqMenu() {
        int zgjedhja;

        do {
            System.out.println("\n===== ARKIVI I DOKUMENTEVE =====");
            System.out.println("1. Shto dokument");
            System.out.println("2. Shfaq të gjithë dokumentet");
            System.out.println("3. Kërko sipas autorit");
            System.out.println("4. Fshi dokument");
            System.out.println("0. Dil");
            System.out.print("Zgjedhja juaj: ");

            try {
                zgjedhja = Integer.parseInt(scanner.nextLine());

                switch (zgjedhja) {
                    case 1:
                        shtoDokument();
                        break;
                    case 2:
                        shfaqDokumentet();
                        break;
                    case 3:
                        kerkoDokument();
                        break;
                    case 4:
                        fshiDokument();
                        break;
                    case 0:
                        System.out.println("Programi u mbyll.");
                        break;
                    default:
                        System.out.println("Zgjedhje e pavlefshme!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Gabim: Ju lutem shkruani një numër!");
                zgjedhja = -1;
            }

        } while (zgjedhja != 0);
    }

    private void shtoDokument() {
        try {
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Titulli: ");
            String titulli = scanner.nextLine();

            System.out.print("Autori: ");
            String autori = scanner.nextLine();

            System.out.print("Data (p.sh 2024-01-10): ");
            String data = scanner.nextLine();

            System.out.print("Fjalë kyçe (ndarë me presje): ");
            String fkInput = scanner.nextLine();

            ArrayList<String> fjaletKyce = new ArrayList<>();
            for (String fjale : fkInput.split(",")) {
                fjaletKyce.add(fjale.trim());
            }

            System.out.print("Përshkrimi: ");
            String pershkrimi = scanner.nextLine();

            controller.shtoDokument(id, titulli, autori, data, fjaletKyce, pershkrimi);
            System.out.println("Dokumenti u shtua me sukses!");

        } catch (Exception e) {
            System.out.println("Gabim gjatë shtimit të dokumentit!");
        }
    }

    private void shfaqDokumentet() {
        ArrayList<Dokument> lista = controller.merrTeGjithaDokumentet();

        if (lista.isEmpty()) {
            System.out.println("Nuk ka dokumente në arkiv.");
            return;
        }

        System.out.println("\n--- LISTA E DOKUMENTEVE ---");
        for (Dokument d : lista) {
            System.out.println("ID: " + d.getId()
                    + " | Titulli: " + d.getTitulli()
                    + " | Autori: " + d.getMetadata().getAutori());
        }
    }

    private void kerkoDokument() {
        System.out.print("Shkruani autorin: ");
        String autori = scanner.nextLine();

        ArrayList<Dokument> rezultate = controller.kerkoSipasAutorit(autori);

        if (rezultate.isEmpty()) {
            System.out.println("Nuk u gjet asnjë dokument për këtë autor.");
        } else {
            System.out.println("\nRezultatet:");
            for (Dokument d : rezultate) {
                System.out.println("ID: " + d.getId() + " | Titulli: " + d.getTitulli());
            }
        }
    }

    private void fshiDokument() {
        try {
            System.out.print("Shkruani ID e dokumentit për fshirje: ");
            int id = Integer.parseInt(scanner.nextLine());

            boolean uFshi = controller.fshiDokument(id);

            if (uFshi) {
                System.out.println("Dokumenti u fshi me sukses.");
            } else {
                System.out.println("Nuk u gjet dokument me këtë ID.");
            }

        } catch (Exception e) {
            System.out.println("Gabim në fshirje.");
        }
    }
}
