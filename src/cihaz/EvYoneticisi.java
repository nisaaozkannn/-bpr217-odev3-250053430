package cihaz;

import hata.AsiriYukException;
import java.util.Arrays;

public class EvYoneticisi {
    private Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        this.cihazlar = new Cihaz[20];
        this.cihazSayisi = 0;
    }

    public void cihazEkle(Cihaz cihaz) {
        if (cihaz == null) {
            throw new IllegalArgumentException("Eklenecek cihaz null olamaz.");
        }
        if (cihazSayisi >= 20) {
            throw new IllegalArgumentException("Cihaz kapasitesi dolu (en fazla 20 cihaz eklenebilir).");
        }
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].equals(cihaz)) {
                throw new IllegalArgumentException(cihaz.getSeriNo() + " seri numaralı cihaz zaten sistemde kayıtlı.");
            }
        }
        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz hedefCihaz = null;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].getSeriNo().equals(seriNo)) {
                hedefCihaz = cihazlar[indeks];
                break;
            }
        }

        if (hedefCihaz == null) {
            throw new IllegalArgumentException(seriNo + " seri numaralı cihaz bulunamadı.");
        }

        if (hedefCihaz.acikMi()) {
            return; // Zaten açıksa hiçbir şey yapma
        }

        int mevcutGuc = acikCihazlarinToplamGucu();
        if (mevcutGuc + hedefCihaz.getGucWatt() > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(hedefCihaz.getSeriNo() + " " + hedefCihaz.getAd() +
                    " açılırsa toplam güç (" + (mevcutGuc + hedefCihaz.getGucWatt()) +
                    " W) sınırı (" + Cihaz.AZAMI_TOPLAM_GUC + " W) aşacak!");
        }

        hedefCihaz.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplamGuc = 0;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].acikMi()) {
                toplamGuc += cihazlar[indeks].getGucWatt();
            }
        }
        return toplamGuc;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopyaDizi = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopyaDizi);
        for (Cihaz cihaz : kopyaDizi) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[indeks]);
            }
        }
    }
}
