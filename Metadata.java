package model;

import java.util.ArrayList;

/**
 * Klasa Metadata përfaqëson të dhënat shoqëruese të një dokumenti.
 * Përfshin autorin, datën, fjalët kyçe dhe përshkrimin.
 */
public class Metadata {

    private String autori;
    private String dataKrijimit;
    private ArrayList<String> fjaletKyce;
    private String pershkrimi;

    /**
     * Konstruktor për krijimin e metadata.
     */
    public Metadata(String autori, String dataKrijimit, ArrayList<String> fjaletKyce, String pershkrimi) {
        this.autori = autori;
        this.dataKrijimit = dataKrijimit;
        this.fjaletKyce = fjaletKyce;
        this.pershkrimi = pershkrimi;
    }

    public String getAutori() {
        return autori;
    }

    public String getDataKrijimit() {
        return dataKrijimit;
    }

    public ArrayList<String> getFjaletKyce() {
        return fjaletKyce;
    }

    public String getPershkrimi() {
        return pershkrimi;
    }
}
