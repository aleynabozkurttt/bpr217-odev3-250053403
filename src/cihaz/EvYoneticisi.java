package cihaz;

import java.util.Arrays;
import hata.AsiriYukException;

public class EvYoneticisi {

    private Cihaz[] cihazlar = new Cihaz[20];
    private int cihazSayisi = 0;

    public void cihazEkle(Cihaz cihaz) {
        if (cihazSayisi == 20) {
            throw new IllegalArgumentException("Dizi dolu");
        }

        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].equals(cihaz)) {
                throw new IllegalArgumentException("Ayni seri numarasi: " + cihaz.getSeriNo());
            }
        }

        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }

    public int acikCihazlarinToplamGucu() {
        int toplam = 0;

        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].acikMi()) {
                toplam += cihazlar[i].getGucWatt();
            }
        }

        return toplam;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        for (int i = 0; i < cihazSayisi; i++) {
            Cihaz cihaz = cihazlar[i];

            if (cihaz.getSeriNo().equals(seriNo)) {
                if (cihaz.acikMi()) {
                    return;
                }

                if (acikCihazlarinToplamGucu() + cihaz.getGucWatt() > Cihaz.AZAMI_TOPLAM_GUC) {
                    throw new AsiriYukException(seriNo + " " + cihaz.getAd() + ": Asiri yuk");
                }

                cihaz.ac();
                return;
            }
        }

        throw new IllegalArgumentException("Cihaz bulunamadi: " + seriNo);
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);

        for (Cihaz cihaz : kopya) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[i]);
            }
        }
    }
}
