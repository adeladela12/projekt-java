package model;

/**
 * Klasa Version përfaqëson një version të dokumentit.
 */
public class Version {

    private int numerVersioni;
    private String permbajtja;
    private String dataRuajtjes;

    /**
     * Konstruktor për krijimin e versionit.
     */
    public Version(int numerVersioni, String permbajtja, String dataRuajtjes) {
        this.numerVersioni = numerVersioni;
        this.permbajtja = permbajtja;
        this.dataRuajtjes = dataRuajtjes;
    }

    public int getNumerVersioni() {
        return numerVersioni;
    }

    public String getPermbajtja() {
        return permbajtja;
    }

    public String getDataRuajtjes() {
        return dataRuajtjes;
    }
}
