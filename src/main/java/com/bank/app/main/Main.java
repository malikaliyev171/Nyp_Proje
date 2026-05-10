package com.bank.app.main;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.people.Musteri;
import com.bank.app.service.BankaService;

/**
 * Programi calistirip odevde istenen tum senaryolari sirayla test eder.
 */
public class Main {
    // Uygulamanin baslangic noktasi olarak tum ornek islemleri calistirir.
    public static void main(String[] args) {
        BankaService bankaService = new BankaService();

        // Personel ve musteriler olusturularak temel nesneler hazirlanir.
        System.out.println(" PERSONEL VE MUSTERI OLUSTURMA ");
        BankaPersoneli personel = bankaService.personelOlustur("Zeynep", "Yilmaz", "zeynep@bank.com", "5011234567");
        Musteri musteri1 = bankaService.musteriOlustur("Ali", "Demir", "ali@eposta.com", "5321234567");
        Musteri musteri2 = bankaService.musteriOlustur("Ayse", "Kaya", "ayse@eposta.com", "5339876543"); 

        bankaService.personelMusteriEslestir(personel, musteri1);
        bankaService.personelMusteriEslestir(personel, musteri2);

        System.out.println(personel);
        System.out.println(musteri1);
        System.out.println(musteri2);

        // Musteriler adina farkli hesap tipleri acilir.
        System.out.println("\nMUSTERI ADINA HESAP ACMA: ");
        VadesizHesap aliVadesiz = (VadesizHesap) bankaService.hesapAc(musteri1, "Vadesiz");
        YatirimHesabi aliYatirim = (YatirimHesabi) bankaService.hesapAc(musteri1, "Yatirim");
        VadesizHesap ayseVadesiz = (VadesizHesap) bankaService.hesapAc(musteri2, "Vadesiz");

        // Vadesiz hesaba para yuklenerek sonraki islemler icin bakiye olusturulur.
        System.out.println("\nHESABA PARA YATIRMA: ");
        aliVadesiz.paraEkle(5000);

        // Iki hesap arasinda para gonderme islemi test edilir.
        System.out.println("\n HESAPLAR ARASINDA PARA TRANSFERI: ");
        aliVadesiz.paraTransferi(ayseVadesiz, aliVadesiz, 1500);

        // Musteriye kredi karti tanimlanir ve borc olusturmak icin harcama yaptirilir.
        System.out.println("\n MUSTERIYE KREDI KARTI TANIMLAMA: ");
        KrediKarti kart = bankaService.krediKartiTanimla(musteri1, 10000);
        kart.harcamaYap(2500);

        // Kredi karti borcunun bir kismi hesap bakiyesinden odenir.
        System.out.println("\nKREDI KARTI BORCU ODEME: ");
        aliVadesiz.krediKartiBorcOdeme(kart, 1000);

        // Borc varken kart silme kuralinin engel koydugu gosterilir.
        System.out.println("\n BORC VARSA KART SILME ENGELI: ");
        musteri1.krediKartiSil(kart);

        // Kalan borc kapatilip kartin silinebildigi dogrulanir.
        System.out.println("\nKALAN BORCU ODEME VE KART SILME: ");
        aliVadesiz.krediKartiBorcOdeme(kart, 1500);
        musteri1.krediKartiSil(kart);

        // Yatirim hesabinda para ekleme ve cekme davranislari denenir.
        System.out.println("\n YATIRIM HESABINA PARA EKLEME VE CEKME: ");
        aliYatirim.paraEkle(2000);
        aliYatirim.paraCek(500);

        // Bakiyesi kalan hesabin kapatilamayacagi gosterilir.
        System.out.println("\n BAKIYE VARSA HESAP SILME ENGELI: ");
        musteri1.hesapSil(aliVadesiz);

        // Bakiye sifirlandiktan sonra hesap silme kurali test edilir.
        System.out.println("\nBAKIYEYI DIGER HESABA AKTARIP HESAP SILME: ");
        double kalanBakiye = aliVadesiz.getBakiye();
        if (aliVadesiz.paraCek(kalanBakiye)) {
            aliYatirim.paraEkle(kalanBakiye);
        }
        musteri1.hesapSil(aliVadesiz);

        // Senaryo sonunda tum hesap ve kart durumlari raporlanir.
        System.out.println("\nSON DURUM: ");
        bankaService.musteriOzetYazdir(musteri1);
        bankaService.musteriOzetYazdir(musteri2);

        // Ust sinif referansi ile polimorfik listeleme ornegi sunulur.
        System.out.println("\n ORNEK POLIMORFIK LISTELEME: ");
        for (BankaHesabi hesap : musteri1.getHesaplar()) {
            System.out.println(hesap);
        }
    }
}
