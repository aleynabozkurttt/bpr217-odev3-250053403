package cihaz;

import hata.GecersizDegerException;

public class CamasirMakinesi extends Cihaz implements Zamanlanabilir {

    private int kalanDakika = 0;

    public CamasirMakinesi(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
    }

    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 180) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": Gecersiz dakika");
        }

        kalanDakika = dakika;
    }

    public int getKalanDakika() {
        return kalanDakika;
    }
}
