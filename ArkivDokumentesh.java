package model;

import java.util.ArrayList;

/**
 * Klasa ArkivDokumentesh menaxhon listën e dokumenteve.
 */
public class ArkivDokumentesh {

    private ArrayList<Dokument> dokumentet;

    public ArkivDokumentesh() {
        dokumentet = new ArrayList<>();
    }

    /**
     * Shton një dokument të ri në arkiv.
     */
    public void shtoDokument(Dokument dokument) {
        dokumentet.add(dokument);
    }

    /**
     * Fshin dokument sipas ID.
     */
    public boolean fshiDokument(int id) {
        return dokumentet.removeIf(d -> d.getId() == id);
    }

    /**
     * Gjen dokument sipas ID.
     */
    public Dokument gjejDokumentSipasId(int id) {
        for (Dokument d : dokumentet) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    /**
     * Shton version të ri për një dokument ekzistues.
     */
    public boolean shtoVersionNeDokument(int idDokumenti, String permbajtja, String dataRuajtjes) {
        Dokument d = gjejDokumentSipasId(idDokumenti);
        if (d == null) return false;

        int numerVersioni = d.getNumriVersioneve() + 1;
        Version v = new Version(numerVersioni, permbajtja, dataRuajtjes);
        d.shtoVersion(v);
        return true;
    }

    /**
     * Kërkon dokumente sipas autorit.
     */
    public ArrayList<Dokument> kerkoSipasAutorit(String autori) {
        ArrayList<Dokument> rezultate = new ArrayList<>();
        for (Dokument d : dokumentet) {
            if (d.getMetadata().getAutori().equalsIgnoreCase(autori)) {
                rezultate.add(d);
            }
        }
        return rezultate;
    }

    /**
     * Kërkon dokumente sipas datës së krijimit (p.sh. 2024-01-10).
     */
    public ArrayList<Dokument> kerkoSipasDates(String data) {
        ArrayList<Dokument> rezultate = new ArrayList<>();
        for (Dokument d : dokumentet) {
            if (d.getMetadata().getDataKrijimit().equalsIgnoreCase(data)) {
                rezultate.add(d);
            }
        }
        return rezultate;
    }

    /**
     * Kërkon dokumente që përmbajnë një fjalë kyçe.
     */
    public ArrayList<Dokument> kerkoSipasFjaleveKyce(String fjaleKyce) {
        ArrayList<Dokument> rezultate = new ArrayList<>();
        String target = fjaleKyce == null ? "" : fjaleKyce.trim().toLowerCase();

        for (Dokument d : dokumentet) {
            for (String fk : d.getMetadata().getFjaletKyce()) {
                if (fk != null && fk.trim().toLowerCase().contains(target)) {
                    rezultate.add(d);
                    break;
                }
            }
        }
        return rezultate;
    }

    public ArrayList<Dokument> getDokumentet() {
        return dokumentet;
    }
}
