package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Klima extends Cihaz implements SicaklikAyarlanabilir {
    private int sicaklik;

    public Klima(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
        this.sicaklik = 24;
    }

    @Override
    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(getSeriNo() + " " + getAd() + ": Cihaz kapalıyken sıcaklık ayarlanamaz");
        }
        if (derece < 16 || derece > 30) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": " + derece + " derece geçersiz, aralık 16-30");
        }
        this.sicaklik = derece;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }
}
