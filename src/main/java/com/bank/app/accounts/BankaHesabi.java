package com.bank.app.accounts;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Musteriye bagli hesaplar icin ortak bakiye ve IBAN davranisini saglar.
 */
public class BankaHesabi {
    private String iban;
    private double bakiye;

    // Hesabi baslangic bakiyesi ile olusturur ve IBAN atar.
    public BankaHesabi(double bakiye) {
        this.iban = generateIban();
        this.bakiye = Math.max(0, bakiye);
    }

    // Hesap icin rastgele IBAN degeri uretir.
    private static String generateIban() {
        return "TR" + generateDigits(24);
    }

    // Verilen uzunlukta rakamsal metin olusturur.
    private static String generateDigits(int digitCount) {
        StringBuilder builder = new StringBuilder(digitCount);
        for (int i = 0; i < digitCount; i++) {
            builder.append(ThreadLocalRandom.current().nextInt(10));
        }
        return builder.toString();
    }

    // Hesabin IBAN bilgisini dondurur.
    public String getIban() {
        return iban;
    }

    // Hesabin IBAN bilgisini gunceller.
    public void setIban(String iban) {
        this.iban = iban;
    }

    // Hesabin guncel bakiyesini dondurur.
    public double getBakiye() {
        return bakiye;
    }

    // Hesabin bakiyesini negatif olmayacak sekilde gunceller.
    public void setBakiye(double bakiye) {
        this.bakiye = Math.max(0, bakiye);
    }

    // Hesaba para yatirir ve bakiyeyi artirir.
    public void paraEkle(double miktar) {
        if (miktar <= 0) {
            System.out.println("Yatirilacak tutar sifirdan buyuk olmalidir.");
            return;
        }

        bakiye += miktar;
        System.out.println(miktar + " TL hesaba yatirildi. Guncel bakiye: " + bakiye + " TL");
    }

    // Hesaptan para ceker ve islem sonucunu true/false olarak dondurur.
    public boolean paraCek(double miktar) {
        if (miktar <= 0) {
            System.out.println("Cekilecek tutar sifirdan buyuk olmalidir.");
            return false;
        }

        if (miktar > bakiye) {
            System.out.println("Yetersiz bakiye.");
            return false;
        }

        bakiye -= miktar;
        System.out.println(miktar + " TL hesaptan cekildi. Guncel bakiye: " + bakiye + " TL");
        return true;
    }

    @Override
    // Banka hesabi nesnesinin metin temsilini olusturur.
    public String toString() {
        return "BankaHesabi{"
                + "iban='" + getIban() + '\''
                + ", bakiye=" + getBakiye()
                + '}';
    }
}
