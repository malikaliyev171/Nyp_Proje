package com.bank.app.service;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.people.Musteri;

/**
 * Uygulamanin is akislarini nesneler arasinda koordine eder.
 */
public class BankaService {
    // Yeni bir musteri nesnesi olusturur.
    public Musteri musteriOlustur(String ad, String soyad, String email, String telefonNumarasi) {
        return new Musteri(ad, soyad, email, telefonNumarasi);
    }

    // Yeni bir banka personeli nesnesi olusturur.
    public BankaPersoneli personelOlustur(String ad, String soyad, String email, String telefonNumarasi) {
        return new BankaPersoneli(ad, soyad, email, telefonNumarasi);
    }

    // Personel ile musteriyi temsil iliskisi icinde eslestirir.
    public void personelMusteriEslestir(BankaPersoneli personel, Musteri musteri) {
        if (personel == null || musteri == null) {
            System.out.println("Personel ve musteri bilgileri bos olamaz.");
            return;
        }

        // Personel ile musteri arasindaki temsil iliskisi burada kurulur.
        personel.musteriEkle(musteri);
    }

    // Musteri icin yeni hesap acip olusan hesabi geri dondurur.
    public BankaHesabi hesapAc(Musteri musteri, String hesapTuru) {
        if (musteri == null) {
            System.out.println("Hesap acilacak musteri bulunamadi.");
            return null;
        }

        int oncekiAdet = musteri.getHesaplar().size();
        musteri.hesapEkle(hesapTuru);

        if (musteri.getHesaplar().size() == oncekiAdet) {
            return null;
        }

        // Yeni olusan hesap listeden geri dondurulerek ana senaryoda kullanilir.
        return musteri.getHesaplar().get(musteri.getHesaplar().size() - 1);
    }

    // Musteriye yeni kredi karti tanimlayip kart nesnesini dondurur.
    public KrediKarti krediKartiTanimla(Musteri musteri, double limit) {
        if (musteri == null) {
            System.out.println("Kart tanimlanacak musteri bulunamadi.");
            return null;
        }

        int oncekiAdet = musteri.getKrediKartlari().size();
        musteri.krediKartiEkle(limit);

        if (musteri.getKrediKartlari().size() == oncekiAdet) {
            return null;
        }

        return musteri.getKrediKartlari().get(musteri.getKrediKartlari().size() - 1);
    }

    // Musterinin hesap ve kart bilgilerini konsola ozet olarak yazar.
    public void musteriOzetYazdir(Musteri musteri) {
        if (musteri == null) {
            System.out.println("Ozeti yazdirilacak musteri bulunamadi.");
            return;
        }

        System.out.println(musteri);
        System.out.println("Hesaplar:");
        for (BankaHesabi hesap : musteri.getHesaplar()) {
            System.out.println(" - " + hesap);
        }

        System.out.println("Kredi Kartlari:");
        for (KrediKarti krediKarti : musteri.getKrediKartlari()) {
            System.out.println(" - " + krediKarti);
        }
    }
}
