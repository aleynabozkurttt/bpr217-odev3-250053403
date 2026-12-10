package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Klima extends Cihaz implements SicaklikAyarlanabilir {

    private int sicaklik = 24;

    public Klima(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
    }

    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(getSeriNo() + " " + getAd() + ": Cihaz kapali");
        }

        if (derece < 16 || derece > 30) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": Gecersiz sicaklik");
        }

        sicaklik = derece;
    }

    public int getSicaklik() {
        return sicaklik;
    }
}
