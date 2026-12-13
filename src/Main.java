import cihaz.*;
import hata.*;

public class Main {
    public static void main(String[] args) {
        // 1. Programın ilk satırı
        System.out.println("BPR217 Ödev 3 | Hayriye Nisa Özkan| 250053430");
        System.out.println("--------------------------------------------------");

        EvYoneticisi evYoneticisi = new EvYoneticisi();

        // 2. Her türden en az bir, toplam 6 cihaz oluşturma (hepsi açılınca 3500 W'ı aşacak şekilde)
        AkilliLamba salonLambasi = new AkilliLamba("AE-1001", "Salon Avize", 100); // Kısa yapıcı (Salon)
        AkilliLamba mutfakLambasi = new AkilliLamba("AE-1002", "Mutfak LED", "Mutfak", 50);
        Klima salonKlimasi = new Klima("AE-2001", "Salon Klima", "Salon", 1500);
        CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-3001", "Çamaşır Makinesi", "Banyo", 1200);
        Firin ankastreFirin = new Firin("AE-4001", "Ankastre Fırın", "Mutfak", 2000);
        Klima yatakOdasiKlimasi = new Klima("AE-2002", "Yatak Odası Klima", "Yatak Odası", 1100);

        evYoneticisi.cihazEkle(salonLambasi);
        evYoneticisi.cihazEkle(mutfakLambasi);
        evYoneticisi.cihazEkle(salonKlimasi);
        evYoneticisi.cihazEkle(camasirMakinesi);
        evYoneticisi.cihazEkle(ankastreFirin);
        evYoneticisi.cihazEkle(yatakOdasiKlimasi);

        System.out.println("Oluşturulan toplam cihaz sayısı: " + Cihaz.getOlusturulanCihazSayisi());
        System.out.println("--------------------------------------------------");

        // 3. Aynı seri numaralı ikinci bir cihazı ekleme denemesi ve == / equals kontrolü
        AkilliLamba kopyaLamba = new AkilliLamba("AE-1001", "Yedek Lamba", "Hol", 60);
        System.out.println("== karşılaştırma sonucu: " + (salonLambasi == kopyaLamba));
        System.out.println("equals karşılaştırma sonucu: " + salonLambasi.equals(kopyaLamba));

        try {
            evYoneticisi.cihazEkle(kopyaLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("Yakalanan Ekleme Hatası: " + hata.getMessage());
        }
        System.out.println("--------------------------------------------------");

        // 4. Cihazları sırayla açma ve AsiriYukException yakalama
        String[] acilacakSeriNolar = {"AE-1001", "AE-2001", "AE-3001", "AE-4001"};
        for (String seriNo : acilacakSeriNolar) {
            try {
                evYoneticisi.cihazAc(seriNo);
                System.out.println(seriNo + " açıldı. Güncel toplam güç: " + evYoneticisi.acikCihazlarinToplamGucu() + " W");
            } catch (AsiriYukException hata) {
                System.out.println("Aşırı Yük Uyarısı -> " + hata.getMessage());
            }
        }
        System.out.println("--------------------------------------------------");

        // 5. Klimayı kapatıp sıcaklık ayarlama (try-catch-finally) ve ardından açıp tekrar deneme
        salonKlimasi.kapat();
        System.out.println("Deneme 1 (Klima kapalıyken):");
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " °C");
        } catch (CihazKapaliException hata) {
            System.out.println("Yakalanan Hata: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        salonKlimasi.ac();
        System.out.println("\nDeneme 2 (Klima açıkken):");
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " °C");
        } catch (CihazKapaliException hata) {
            System.out.println("Yakalanan Hata: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }
        System.out.println("--------------------------------------------------");

        // 6. Geçersiz parlaklık değeri verme ve GecersizDegerException yakalama
        try {
            salonLambasi.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("Yakalanan Değer Hatası: " + hata.getMessage());
        }
        System.out.println("--------------------------------------------------");

        // 7. SicaklikAyarlanabilir dizisi ile polimorfizm ve döngü içi try-catch
        // (Klima açık olduğu için ayarlanacak, Fırın kapalı olduğu için hata yakalanıp devam edilecek)
        SicaklikAyarlanabilir[] sicaklikCihazlari = {salonKlimasi, ankastreFirin};
        for (SicaklikAyarlanabilir cihaz : sicaklikCihazlari) {
            try {
                cihaz.sicaklikAyarla(25);
                System.out.println(((Cihaz) cihaz).getAd() + " yeni sıcaklığı: " + cihaz.getSicaklik() + " °C");
            } catch (CihazKapaliException hata) {
                System.out.println("Döngü İçi Hata Yakalandı: " + hata.getMessage());
            }
        }
        System.out.println("--------------------------------------------------");

        // 8. Cihazları güce göre sıralı yazdırma
        System.out.println("Güce Göre Sıralı Cihaz Listesi (Küçükten Büyüğe):");
        evYoneticisi.gucuneGoreSiraliYazdir();
    }
}
