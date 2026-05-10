package com.bank.app.accounts;

/**
 * Yatirim hesabi; temel para ekleme ve cekme kurallarini ozellestirir.
 */
public class YatirimHesabi extends BankaHesabi {
    private String hesapTuru;

    // Yatirim hesabi nesnesini olusturur ve hesap turunu belirler.
    public YatirimHesabi(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Yatirim Hesabi";
    }

    // Hesap turu bilgisini dondurur.
    public String getHesapTuru() {
        return hesapTuru;
    }

    // Hesap turu bilgisini gunceller.
    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }

    @Override
    // Yatirim hesabina para ekler.
    public void paraEkle(double miktar) {
        if (miktar <= 0) {
            System.out.println("Yatirim hesabina eklenecek tutar sifirdan buyuk olmalidir.");
            return;
        }

        super.paraEkle(miktar);
    }

    @Override
    // Yatirim hesabindan para ceker.
    public boolean paraCek(double miktar) {
        if (miktar <= 0) {
            System.out.println("Yatirim hesabindan cekilecek tutar sifirdan buyuk olmalidir.");
            return false;
        }

        return super.paraCek(miktar);
    }

    @Override
    // Yatirim hesabi nesnesinin metin temsilini olusturur.
    public String toString() {
        return "YatirimHesabi{"
                + "hesapTuru='" + hesapTuru + '\''
                + ", iban='" + getIban() + '\''
                + ", bakiye=" + getBakiye()
                + '}';
    }
}
