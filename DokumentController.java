package controller;

import model.*;

import java.util.ArrayList;

/**
 * Klasa DokumentController menaxhon lidhjen midis View dhe Model.
 */
public class DokumentController {

    private ArkivDokumentesh arkivi;

    public DokumentController() {
        arkivi = new ArkivDokumentesh();
    }

    /**
     * Shton një dokument të ri në arkiv.
     */
    public void shtoDokument(int id, String titulli, String autori, String data,
                             ArrayList<String> fjaletKyce, String pershkrimi) {
        Metadata metadata = new Metadata(autori, data, fjaletKyce, pershkrimi);
        Dokument dokument = new Dokument(id, titulli, metadata);
        arkivi.shtoDokument(dokument);
    }

    /**
     * Fshin dokument sipas ID.
     */
    public boolean fshiDokument(int id) {
        return arkivi.fshiDokument(id);
    }

    /**
     * Shton version për dokument sipas ID.
     */
    public boolean shtoVersion(int idDokumenti, String permbajtja, String dataRuajtjes) {
        return arkivi.shtoVersionNeDokument(idDokumenti, permbajtja, dataRuajtjes);
    }

    /**
     * Kërkon dokumente sipas autorit.
     */
    public ArrayList<Dokument> kerkoSipasAutorit(String autori) {
        return arkivi.kerkoSipasAutorit(autori);
    }

    /**
     * Kërkon dokumente sipas datës.
     */
    public ArrayList<Dokument> kerkoSipasDates(String data) {
        return arkivi.kerkoSipasDates(data);
    }

    /**
     * Kërkon dokumente sipas fjalëve kyçe.
     */
    public ArrayList<Dokument> kerkoSipasFjaleveKyce(String fjaleKyce) {
        return arkivi.kerkoSipasFjaleveKyce(fjaleKyce);
    }

    /**
     * Kthen të gjithë dokumentet.
     */
    public ArrayList<Dokument> merrTeGjithaDokumentet() {
        return arkivi.getDokumentet();
    }
}
