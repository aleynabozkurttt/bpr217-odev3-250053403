package cihaz;

import hata.GecersizDegerException;

public abstract class Cihaz implements Comparable<Cihaz> {

    private final String seriNo;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik = false;

    private static int cihazSayisi = 0;
    public static final int AZAMI_TOPLAM_GUC = 3500;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (seriNo == null || !seriNo.matches("AE-[0-9]{4}")) {
            throw new GecersizDegerException(ad + ": Gecersiz seri no " + seriNo);
        }

        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(seriNo + " " + ad + ": Gecersiz guc");
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        cihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public static int getCihazSayisi() {
        return cihazSayisi;
    }

    public void ac() {
        acik = true;
    }

    public void kapat() {
        acik = false;
    }

    public boolean acikMi() {
        return acik;
    }

    @Override
    public boolean equals(Object nesne) {
        if (nesne instanceof Cihaz) {
            Cihaz cihaz = (Cihaz) nesne;
            return seriNo.equals(cihaz.seriNo);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return seriNo.hashCode();
    }

    @Override
    public int compareTo(Cihaz cihaz) {
        return gucWatt - cihaz.gucWatt;
    }

    @Override
    public String toString() {
        return seriNo + " " + ad + " " + oda + " " + gucWatt
                + " W " + (acik ? "Acik" : "Kapali");
    }
}
