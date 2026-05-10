package com.bank.app.people;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Banka personelini ve temsil ettigi musteri listesini modeller.
 */
public class BankaPersoneli extends Kisi {
    private String personelID;
    private ArrayList<Musteri> musteriler;

    // Personel nesnesini olusturur ve musteri listesini baslatir.
    public BankaPersoneli(String ad, String soyad, String email, String telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.personelID = generatePersonelId();
        this.musteriler = new ArrayList<>();
    }

    // Personel icin rastgele kimlik degeri uretir.
    private static String generatePersonelId() {
        return "PER" + generateDigits(6);
    }

    // Verilen uzunlukta rakamsal metin olusturur.
    private static String generateDigits(int digitCount) {
        StringBuilder builder = new StringBuilder(digitCount);
        for (int i = 0; i < digitCount; i++) {
            builder.append(ThreadLocalRandom.current().nextInt(10));
        }
        return builder.toString();
    }

    // Personel kimligini dondurur.
    public String getPersonelID() {
        return personelID;
    }

    // Personel kimligini gunceller.
    public void setPersonelID(String personelID) {
        this.personelID = personelID;
    }

    // Personelin sorumlu oldugu musteri listesini dondurur.
    public ArrayList<Musteri> getMusteriler() {
        return musteriler;
    }

    // Personelin sorumlu oldugu musteri listesini gunceller.
    public void setMusteriler(ArrayList<Musteri> musteriler) {
        this.musteriler = musteriler;
    }

    // Verilen musteriyi personelin temsil ettigi listeye ekler.
    public void musteriEkle(Musteri musteri) {
        if (musteri == null) {
            System.out.println("Temsil edilecek musteri bos olamaz.");
            return;
        }

        // Personelin sorumlu oldugu musteriler bellekte tutulur.
        musteriler.add(musteri);
        System.out.println(getAd() + " isimli personel " + musteri.getAd() + " isimli musterinin temsilcisi oldu.");
    }

    @Override
    // Personel nesnesinin ozet bilgisini metin olarak dondurur.
    public String toString() {
        return "BankaPersoneli{"
                + "personelID='" + personelID + '\''
                + ", ad='" + getAd() + '\''
                + ", soyad='" + getSoyad() + '\''
                + ", email='" + getEmail() + '\''
                + ", telefonNumarasi=" + getTelefonNumarasi()
                + ", musteriSayisi=" + musteriler.size()
                + '}';
    }
}
