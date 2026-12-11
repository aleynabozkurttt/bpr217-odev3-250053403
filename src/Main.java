import cihaz.*;
import hata.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("BPR217 Ödev 3 | Aleyna Bozkurt | 250053403");

        EvYoneticisi ev = new EvYoneticisi();

        AkilliLamba lamba = new AkilliLamba("AE-0001", "Lamba", 50);
        Klima klima = new Klima("AE-0002", "Klima", "Salon", 1000);
        CamasirMakinesi makine = new CamasirMakinesi("AE-0003", "Makine", "Banyo", 1500);
        Firin firin = new Firin("AE-0004", "Firin", "Mutfak", 2000);
        AkilliLamba lamba2 = new AkilliLamba("AE-0005", "Lamba 2", 60);
        AkilliLamba lamba3 = new AkilliLamba("AE-0006", "Lamba 3", 40);

        Cihaz[] cihazlar = {lamba, klima, makine, firin, lamba2, lamba3};

        for (Cihaz cihaz : cihazlar) {
            ev.cihazEkle(cihaz);
        }

        System.out.println("Cihaz sayisi: " + Cihaz.getCihazSayisi());

        AkilliLamba ayniLamba = new AkilliLamba("AE-0001", "Lamba", 50);

        System.out.println(lamba == ayniLamba);
        System.out.println(lamba.equals(ayniLamba));

        try {
            ev.cihazEkle(ayniLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }

        for (Cihaz cihaz : cihazlar) {
            try {
                ev.cihazAc(cihaz.getSeriNo());
            } catch (AsiriYukException hata) {
                System.out.println(hata.getMessage());
            }
        }

        klima.kapat();

        try {
            klima.sicaklikAyarla(25);
        } catch (CihazKapaliException hata) {
            System.out.println(hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        try {
            ev.cihazAc(klima.getSeriNo());
        } catch (AsiriYukException hata) {
            System.out.println(hata.getMessage());
        }

        try {
            klima.sicaklikAyarla(25);
        } catch (CihazKapaliException hata) {
            System.out.println(hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        try {
            lamba.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println(hata.getMessage());
        }

        SicaklikAyarlanabilir[] sicaklikCihazlari = {klima, firin};
        int[] dereceler = {26, 180};

        for (int i = 0; i < sicaklikCihazlari.length; i++) {
            try {
                sicaklikCihazlari[i].sicaklikAyarla(dereceler[i]);
            } catch (CihazKapaliException hata) {
                System.out.println(hata.getMessage());
            }
        }

        ev.gucuneGoreSiraliYazdir();
        ev.sicaklikAyarlanabilenleriYazdir();
    }
}
