package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Musteri nesnesi; hesap ve kredi karti koleksiyonlarini yonetir.
 */
public class Musteri extends Kisi {
    private String musteriNumarasi;
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, String telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.musteriNumarasi = generateMusteriNumarasi();
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    private static String generateMusteriNumarasi() {
        return "MUS" + generateDigits(6);
    }

    private static String generateDigits(int digitCount) {
        StringBuilder builder = new StringBuilder(digitCount);
        for (int i = 0; i < digitCount; i++) {
            builder.append(ThreadLocalRandom.current().nextInt(10));
        }
        return builder.toString();
    }

    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }

    public void setMusteriNumarasi(String musteriNumarasi) {
        this.musteriNumarasi = musteriNumarasi;
    }

    public ArrayList<BankaHesabi> getHesaplar() {
        return hesaplar;
    }

    public void setHesaplar(ArrayList<BankaHesabi> hesaplar) {
        this.hesaplar = hesaplar;
    }

    public ArrayList<KrediKarti> getKrediKartlari() {
        return krediKartlari;
    }

    public void setKrediKartlari(ArrayList<KrediKarti> krediKartlari) {
        this.krediKartlari = krediKartlari;
    }

    public void hesapEkle(String hesapTuru) {
        if (hesapTuru == null || hesapTuru.isBlank()) {
            System.out.println("Hesap turu bos birakilamaz.");
            return;
        }

        // Girilen hesap turune gore ilgili alt siniftan nesne uretilir.
        String normalizedType = hesapTuru.toLowerCase(Locale.ROOT);
        BankaHesabi yeniHesap;

        if (normalizedType.contains("vadesiz")) {
            yeniHesap = new VadesizHesap(0);
        } else if (normalizedType.contains("yatirim")) {
            yeniHesap = new YatirimHesabi(0);
        } else {
            System.out.println("Desteklenmeyen hesap turu: " + hesapTuru);
            return;
        }

        hesaplar.add(yeniHesap);
        System.out.println(getAd() + " adina yeni hesap olusturuldu: " + yeniHesap);
    }

    public void krediKartiEkle(double limit) {
        // Her yeni kart random kart numarasi ve belirtilen limit ile olusturulur.
        KrediKarti yeniKart = new KrediKarti(limit, 0);
        krediKartlari.add(yeniKart);
        System.out.println(getAd() + " adina kredi karti tanimlandi: " + yeniKart);
    }

    public void hesapSil(BankaHesabi hesap) {
        if (hesap == null || !hesaplar.contains(hesap)) {
            System.out.println("Silinecek hesap bulunamadi.");
            return;
        }

        if (hesap.getBakiye() > 0) {
            System.out.println("Lutfen oncelikle bakiyenizi baska bir hesaba aktariniz.");
            return;
        }

        // Sadece bakiyesi sifir olan hesap kapatilabilir.
        hesaplar.remove(hesap);
        System.out.println("Hesap silme islemi basariyla tamamlandi.");
    }

    public void krediKartiSil(KrediKarti kart) {
        if (kart == null || !krediKartlari.contains(kart)) {
            System.out.println("Silinecek kredi karti bulunamadi.");
            return;
        }

        if (kart.getGuncelBorc() != 0) {
            System.out.println("lutfen oncelikle borc odemesi yapiniz");
            return;
        }

        // Borcu tamamen kapanan kart koleksiyondan silinir.
        krediKartlari.remove(kart);
        System.out.println("Kredi karti silme islemi basariyla tamamlandi.");
    }

    @Override
    public String toString() {
        return "Musteri{"
                + "musteriNumarasi='" + musteriNumarasi + '\''
                + ", ad='" + getAd() + '\''
                + ", soyad='" + getSoyad() + '\''
                + ", email='" + getEmail() + '\''
                + ", telefonNumarasi=" + getTelefonNumarasi()
                + ", hesapSayisi=" + hesaplar.size()
                + ", krediKartiSayisi=" + krediKartlari.size()
                + '}';
    }
}

