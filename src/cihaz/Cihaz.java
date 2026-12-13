package cihaz;

import hata.GecersizDegerException;
import java.util.Objects;

public abstract class Cihaz implements Comparable<Cihaz> {
    private final String seriNo;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik;

    private static int olusturulanCihazSayisi = 0;
    public static final int AZAMI_TOPLAM_GUC = 3500;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(seriNo)) {
            throw new GecersizDegerException(seriNo + " Cihaz: Geçersiz seri numarası formatı (Örn: AE-0042)");
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(seriNo + " " + ad + ": " + gucWatt + " W geçersiz güç değeri, aralık 1-3000");
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false;

        olusturulanCihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private boolean seriNoGecerliMi(String seriNo) {
        if (seriNo == null || seriNo.length() != 7 || !seriNo.startsWith("AE-")) {
            return false;
        }
        for (int indeks = 3; indeks < 7; indeks++) {
            if (!Character.isDigit(seriNo.charAt(indeks))) {
                return false;
            }
        }
        return true;
    }

    public static int getOlusturulanCihazSayisi() {
        return olusturulanCihazSayisi;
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

    public boolean isAcik() {
        return acik;
    }

    public void ac() {
        this.acik = true;
    }

    public void kapat() {
        this.acik = false;
    }

    public boolean acikMi() {
        return acik;
    }

    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) return true;
        if (nesne == null || getClass() != nesne.getClass()) {
            // Farklı alt sınıflar bile aynı seri numarasına sahipse eşit sayılması için instanceof kontrolü daha güvenlidir:
            if (!(nesne instanceof Cihaz)) return false;
        }
        Cihaz digerCihaz = (Cihaz) nesne;
        return Objects.equals(seriNo, digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seriNo);
    }

    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }

    @Override
    public String toString() {
        String durum = acik ? "Açık" : "Kapalı";
        return seriNo + " | " + ad + " (" + oda + ") - " + gucWatt + " W [" + durum + "]";
    }
}
