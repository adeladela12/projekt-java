package model;

import java.util.ArrayList;

/**
 * Klasa Dokument përfaqëson një dokument me metadata dhe versione.
 */
public class Dokument {

    private int id;
    private String titulli;
    private Metadata metadata;
    private ArrayList<Version> versionet;

    /**
     * Konstruktor për krijimin e dokumentit.
     */
    public Dokument(int id, String titulli, Metadata metadata) {
        this.id = id;
        this.titulli = titulli;
        this.metadata = metadata;
        this.versionet = new ArrayList<>();
    }

    /**
     * Shton një version të ri në dokument.
     */
    public void shtoVersion(Version version) {
        versionet.add(version);
    }

    /**
     * Kthen numrin e versioneve të dokumentit.
     */
    public int getNumriVersioneve() {
        return versionet.size();
    }

    public int getId() {
        return id;
    }

    public String getTitulli() {
        return titulli;
    }

    public Metadata getMetadata() {
        return metadata;
    }

    public ArrayList<Version> getVersionet() {
        return versionet;
    }
}
