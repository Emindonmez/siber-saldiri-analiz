package com.siber.siberharita.service;

import com.siber.siberharita.model.Saldiri;
import com.siber.siberharita.model.DdosSaldirisi;
import com.siber.siberharita.model.PhishingSaldirisi;
import com.siber.siberharita.model.SqlEnjeksiyonSaldirisi;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

@Service
public class SimulasyonServisi {

    private ArrayList<String> ulkeler;
    // Her ülkenin detaylı konumlarını tutan harita (Map) yapısı
    // Anahtar: Ülke İsmi, Değer: O ülkenin şehir/ilçe listesi
    private HashMap<String, List<String>> ulkeDetaylari;

    private ArrayList<String> phishingCesitleri;
    private ArrayList<String> sqlPayloadlari;
    private ArrayList<String> veritabanlari;

    private Random rastgeleSayiUretici;
    private int sayac = 0;

    public SimulasyonServisi() {
        rastgeleSayiUretici = new Random();
        ulkeler = new ArrayList<>();
        ulkeDetaylari = new HashMap<>();

        // --- TÜRKİYE VE İLÇELERİ ---
        ulkeler.add("Türkiye");
        List<String> trLokasyon = new ArrayList<>();
        trLokasyon.add("İstanbul - Zeytinburnu"); // Efsane burada :D
        trLokasyon.add("İstanbul - Esenyurt");
        trLokasyon.add("Ankara - Kızılay");
        trLokasyon.add("Adana - Hürriyet Mah.");
        trLokasyon.add("İzmir - Alsancak");
        ulkeDetaylari.put("Türkiye", trLokasyon);

        // --- ABD ---
        ulkeler.add("ABD");
        List<String> usLokasyon = new ArrayList<>();
        usLokasyon.add("New York - Manhattan");
        usLokasyon.add("California - Silicon Valley");
        usLokasyon.add("Washington DC - Pentagon Area");
        usLokasyon.add("Texas - Houston");
        ulkeDetaylari.put("ABD", usLokasyon);

        // --- ÇİN ---
        ulkeler.add("Çin");
        List<String> cnLokasyon = new ArrayList<>();
        cnLokasyon.add("Beijing - Chaoyang");
        cnLokasyon.add("Shanghai - Pudong");
        cnLokasyon.add("Wuhan - Lab District");
        ulkeDetaylari.put("Çin", cnLokasyon);

        // --- RUSYA ---
        ulkeler.add("Rusya");
        List<String> ruLokasyon = new ArrayList<>();
        ruLokasyon.add("Moscow - Kremlin Area");
        ruLokasyon.add("St. Petersburg");
        ruLokasyon.add("Siberia - Secret Server Farm");
        ulkeDetaylari.put("Rusya", ruLokasyon);

        // --- ALMANYA ---
        ulkeler.add("Almanya");
        List<String> deLokasyon = new ArrayList<>();
        deLokasyon.add("Berlin - Mitte");
        deLokasyon.add("Frankfurt - Data Center Hub");
        deLokasyon.add("Münih");
        ulkeDetaylari.put("Almanya", deLokasyon);

        // --- BREZİLYA ---
        ulkeler.add("Brezilya");
        List<String> brLokasyon = new ArrayList<>();
        brLokasyon.add("Rio - Favelas");
        brLokasyon.add("Sao Paulo");
        brLokasyon.add("Brasilia - Gov Center");
        ulkeDetaylari.put("Brezilya", brLokasyon);

        // --- FRANSA ---
        ulkeler.add("Fransa");
        List<String> frLokasyon = new ArrayList<>();
        frLokasyon.add("Paris - Champs-Élysées");
        frLokasyon.add("Marseille");
        frLokasyon.add("Lyon");
        ulkeDetaylari.put("Fransa", frLokasyon);

        // --- İRAN ---
        ulkeler.add("İran");
        List<String> irLokasyon = new ArrayList<>();
        irLokasyon.add("Tahran - Cyber Corps");
        irLokasyon.add("Tebriz");
        ulkeDetaylari.put("İran", irLokasyon);

        // --- KUZEY KORE ---
        ulkeler.add("Kuzey Kore");
        List<String> nkLokasyon = new ArrayList<>();
        nkLokasyon.add("Pyongyang - Bureau 121");
        nkLokasyon.add("Kaesong");
        ulkeDetaylari.put("Kuzey Kore", nkLokasyon);


        // --- SALDIRI DETAYLARI ---
        phishingCesitleri = new ArrayList<>();
        phishingCesitleri.add("Mail - Sahte Banka Dekontu");
        phishingCesitleri.add("SMS - Kargo Takip Linki");
        phishingCesitleri.add("Web - Sahte Login Sayfası");

        sqlPayloadlari = new ArrayList<>();
        sqlPayloadlari.add("' OR 1=1 --");
        sqlPayloadlari.add("UNION SELECT user, pass FROM admin");
        sqlPayloadlari.add("DROP TABLE users; --");

        veritabanlari = new ArrayList<>();
        veritabanlari.add("MySQL"); veritabanlari.add("PostgreSQL");
        veritabanlari.add("Oracle");
    }

    public Saldiri rastgeleSaldiriUret() {
        sayac++;

        // 1. Rastgele Kaynak Ülke Seç
        String kaynakUlke = ulkeler.get(rastgeleSayiUretici.nextInt(ulkeler.size()));

        // 2. Seçilen ülkenin detay listesini çek ve oradan rastgele bir yer seç
        List<String> olasiKonumlar = ulkeDetaylari.get(kaynakUlke);
        String detayliKonum = olasiKonumlar.get(rastgeleSayiUretici.nextInt(olasiKonumlar.size()));

        // 3. Rastgele Hedef Ülke Seç
        String hedefUlke;
        while(true) {
            hedefUlke = ulkeler.get(rastgeleSayiUretici.nextInt(ulkeler.size()));
            if(!kaynakUlke.equals(hedefUlke)) break;
        }

        String ip1 = rastgeleSayiUretici.nextInt(255) + "." + rastgeleSayiUretici.nextInt(255) + ".x.x";
        String ip2 = rastgeleSayiUretici.nextInt(255) + "." + rastgeleSayiUretici.nextInt(255) + ".x.x";
        int siddet = rastgeleSayiUretici.nextInt(5)+1;

        int secim = rastgeleSayiUretici.nextInt(3);

        if (secim == 0) {
                // DDoS
            int boyut = rastgeleSayiUretici.nextInt(50000) + 1000;
            return new DdosSaldirisi(sayac, ip1, ip2, kaynakUlke, hedefUlke, detayliKonum, siddet, boyut);
        } else if (secim == 1) {
            // Phishing
            String tur = phishingCesitleri.get(rastgeleSayiUretici.nextInt(phishingCesitleri.size()));
            return new PhishingSaldirisi(sayac, ip1, ip2, kaynakUlke, hedefUlke, detayliKonum, siddet, tur);
        } else {
            // SQL
            String db = veritabanlari.get(rastgeleSayiUretici.nextInt(veritabanlari.size()));
            String kod = sqlPayloadlari.get(rastgeleSayiUretici.nextInt(sqlPayloadlari.size()));
            return new SqlEnjeksiyonSaldirisi(sayac, ip1, ip2, kaynakUlke, hedefUlke, detayliKonum, siddet, db, kod);
        }
    }
}