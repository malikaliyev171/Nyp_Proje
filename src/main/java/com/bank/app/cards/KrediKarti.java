package com.bank.app.cards;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Kredi kartinin limit, borc ve kullanilabilir limit bilgisini yonetir.
 */
public class KrediKarti {
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanilabilirLimit;

    // Kredi kartini limit ve baslangic borcu ile olusturur.
    public KrediKarti(double limit, double guncelBorc) {
        this.kartNumarasi = generateKartNumarasi();
        this.limit = Math.max(0, limit);
        this.guncelBorc = Math.max(0, guncelBorc);
        refreshKullanilabilirLimit();
    }

    // Kart icin rastgele numara uretir.
    private static String generateKartNumarasi() {
        return generateDigits(4) + "-" + generateDigits(4) + "-" + generateDigits(4) + "-" + generateDigits(4);
    }

    // Verilen uzunlukta rakamlardan olusan metin uretir.
    private static String generateDigits(int digitCount) {
        StringBuilder builder = new StringBuilder(digitCount);
        for (int i = 0; i < digitCount; i++) {
            builder.append(ThreadLocalRandom.current().nextInt(10));
        }
        return builder.toString();
    }

    // Kart numarasini dondurur.
    public String getKartNumarasi() {
        return kartNumarasi;
    }

    // Kart numarasini gunceller.
    public void setKartNumarasi(String kartNumarasi) {
        this.kartNumarasi = kartNumarasi;
    }

    // Kart limit bilgisini dondurur.
    public double getLimit() {
        return limit;
    }

    // Kart limitini gunceller ve kullanilabilir limiti yeniden hesaplar.
    public void setLimit(double limit) {
        this.limit = Math.max(0, limit);
        refreshKullanilabilirLimit();
    }

    // Kartin guncel borcunu dondurur.
    public double getGuncelBorc() {
        return guncelBorc;
    }

    // Kartin guncel borcunu gunceller ve kullanilabilir limiti yeniler.
    public void setGuncelBorc(double guncelBorc) {
        this.guncelBorc = Math.max(0, guncelBorc);
        refreshKullanilabilirLimit();
    }

    // Kartin kullanilabilir limitini dondurur.
    public double getKullanilabilirLimit() {
        return kullanilabilirLimit;
    }

    // Kartin kullanilabilir limitini gunceller.
    public void setKullanilabilirLimit(double kullanilabilirLimit) {
        this.kullanilabilirLimit = Math.max(0, kullanilabilirLimit);
    }

    // Kredi karti ile harcama yaparak borcu arttirir.
    public boolean harcamaYap(double miktar) {
        if (miktar <= 0) {
            System.out.println("Harcama tutari sifirdan buyuk olmalidir.");
            return false;
        }

        if (miktar > kullanilabilirLimit) {
            System.out.println("Kart limitiniz yetersiz.");
            return false;
        }

        // Harcama yapildiginda guncel borc artar, kullanilabilir limit azalir.
        guncelBorc += miktar;
        refreshKullanilabilirLimit();
        System.out.println("Kredi karti ile " + miktar + " TL harcama yapildi.");
        return true;
    }

    // Kredi karti borcunu odeme islemini gerceklestirir.
    public boolean borcOdeme(double miktar) {
        if (miktar <= 0) {
            System.out.println("Odeme tutari sifirdan buyuk olmalidir.");
            return false;
        }

        if (miktar > guncelBorc) {
            System.out.println("Odeme tutari guncel borctan buyuk olamaz.");
            return false;
        }

        // Borc odendikce kullanilabilir limit yeniden hesaplanir.
        guncelBorc -= miktar;
        refreshKullanilabilirLimit();
        return true;
    }

    // Kullanilabilir limit bilgisini mevcut borca gore yeniler.
    private void refreshKullanilabilirLimit() {
        kullanilabilirLimit = Math.max(0, limit - guncelBorc);
    }

    @Override
    // Kredi karti nesnesinin metin temsilini olusturur.
    public String toString() {
        return "KrediKarti{"
                + "kartNumarasi='" + kartNumarasi + '\''
                + ", limit=" + limit
                + ", guncelBorc=" + guncelBorc
                + ", kullanilabilirLimit=" + kullanilabilirLimit
                + '}';
    }
}
