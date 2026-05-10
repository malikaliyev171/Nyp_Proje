package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

/**
 * Vadesiz hesap; transfer ve kredi karti borcu odeme islemlerini yapar.
 */
public class VadesizHesap extends BankaHesabi {
    private String hesapTuru;

    // Vadesiz hesap nesnesini olusturur ve hesap turunu belirler.
    public VadesizHesap(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Vadesiz Hesap";
    }

    // Hesap turu bilgisini dondurur.
    public String getHesapTuru() {
        return hesapTuru;
    }

    // Hesap turu bilgisini gunceller.
    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }

    // Gonderen hesaptan para dusup alici hesaba transfer eder.
    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        if (aliciHesap == null || gonderenHesap == null) {
            System.out.println("Transfer icin gecerli hesap bilgileri girilmelidir.");
            return;
        }

        if (miktar <= 0) {
            System.out.println("Transfer tutari sifirdan buyuk olmalidir.");
            return;
        }

        if (!gonderenHesap.paraCek(miktar)) {
            return;
        }

        // Gonderenden dusulen tutar, alici hesaba ayni miktarda aktarilir.
        aliciHesap.paraEkle(miktar);
        System.out.println("Hesaplar arasinda " + miktar + " TL transfer gerceklestirildi.");
    }

    // Hesap bakiyesinden kredi karti borcu oder.
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        if (kart == null) {
            System.out.println("Gecerli bir kredi karti secilmelidir.");
            return;
        }

        if (miktar <= 0) {
            System.out.println("Odeme tutari sifirdan buyuk olmalidir.");
            return;
        }

        if (miktar > kart.getGuncelBorc()) {
            System.out.println("Odeme tutari kartin guncel borcundan buyuk olamaz.");
            return;
        }

        if (!paraCek(miktar)) {
            return;
        }

        // Hesaptan dusulen tutar kadar kart borcu kapatilir.
        kart.borcOdeme(miktar);
        System.out.println("Kredi karti borcu icin " + miktar + " TL odeme yapildi.");
    }

    @Override
    // Vadesiz hesap nesnesinin metin temsilini olusturur.
    public String toString() {
        return "VadesizHesap{"
                + "hesapTuru='" + hesapTuru + '\''
                + ", iban='" + getIban() + '\''
                + ", bakiye=" + getBakiye()
                + '}';
    }
}
