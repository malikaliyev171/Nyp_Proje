package com.bank.app.people;

/**
 * Banka personeli ve musterilerin ortak kimlik ve iletisim bilgilerini tutar.
 */
public class Kisi {
    private String ad;
    private String soyad;
    private String email;
    private String telefonNumarasi;

    // Kisi nesnesini temel iletisim bilgileriyle olusturur.
    public Kisi(String ad, String soyad, String email, String telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = validateTelefonNumarasi(telefonNumarasi);
    }

    // Kisinin ad bilgisini dondurur.
    public String getAd() {
        return ad;
    }

    // Kisinin ad bilgisini gunceller.
    public void setAd(String ad) {
        this.ad = ad;
    }

    // Kisinin soyad bilgisini dondurur.
    public String getSoyad() {
        return soyad;
    }

    // Kisinin soyad bilgisini gunceller.
    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    // Kisinin e-posta bilgisini dondurur.
    public String getEmail() {
        return email;
    }

    // Kisinin e-posta bilgisini gunceller.
    public void setEmail(String email) {
        this.email = email;
    }

    // Kisinin telefon numarasini dondurur.
    public String getTelefonNumarasi() {
        return telefonNumarasi;
    }

    // Kisinin telefon numarasini gunceller.
    public void setTelefonNumarasi(String telefonNumarasi) {
        this.telefonNumarasi = validateTelefonNumarasi(telefonNumarasi);
    }

    // Telefon bilgisinin 10 rakamdan olustugunu kontrol eder.
    private String validateTelefonNumarasi(String telefonNumarasi) {
        if (telefonNumarasi == null || !telefonNumarasi.matches("\\d{10}")) {
            throw new IllegalArgumentException("Telefon numarasi 10 haneli olmalidir.");
        }

        return telefonNumarasi;
    }

    @Override
    // Nesnenin okunabilir metin temsilini olusturur.
    public String toString() {
        return "Kisi{"
                + "ad='" + ad + '\''
                + ", soyad='" + soyad + '\''
                + ", email='" + email + '\''
                + ", telefonNumarasi=" + telefonNumarasi
                + '}';
    }
}
