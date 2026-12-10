package cihaz;

import hata.GecersizDegerException;

public class AkilliLamba extends Cihaz {

    private int parlaklik = 50;

    public AkilliLamba(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
    }

    public AkilliLamba(String seriNo, String ad, int gucWatt) {
        super(seriNo, ad, gucWatt);
    }

    public int getParlaklik() {
        return parlaklik;
    }

    public void setParlaklik(int parlaklik) {
        if (parlaklik < 0 || parlaklik > 100) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": Gecersiz parlaklik");
        }
        this.parlaklik = parlaklik;
    }
}
