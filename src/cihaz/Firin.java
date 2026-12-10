package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Firin extends Cihaz implements SicaklikAyarlanabilir, Zamanlanabilir {

    private int sicaklik = 180;
    private int kalanDakika = 0;

    public Firin(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
    }

    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(getSeriNo() + " " + getAd() + ": Cihaz kapali");
        }

        if (derece < 50 || derece > 250) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": Gecersiz sicaklik");
        }

        sicaklik = derece;
    }

    public int getSicaklik() {
        return sicaklik;
    }

    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 120) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": Gecersiz dakika");
        }

        kalanDakika = dakika;
    }

    public int getKalanDakika() {
        return kalanDakika;
    }
}
