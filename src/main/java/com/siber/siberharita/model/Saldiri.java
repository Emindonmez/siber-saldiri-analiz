package com.siber.siberharita.model;

public abstract class Saldiri {
    private int id;
    private String kaynakIp;
    private String hedefIp;
    private String kaynakUlke;
    private String hedefUlke;
    private String detayliKonum; // YENİ: Şehir/İlçe bilgisi burada duracak
    private int siddet;

    // Constructor'ı güncelledik, 'detayliKonum' eklendi
    public Saldiri(int id, String kaynakIp, String hedefIp, String kaynakUlke, String hedefUlke, String detayliKonum, int siddet) {
        this.id = id;
        this.kaynakIp = kaynakIp;
        this.hedefIp = hedefIp;
        this.kaynakUlke = kaynakUlke;
        this.hedefUlke = hedefUlke;
        this.detayliKonum = detayliKonum;
        this.siddet = siddet;
    }

    public abstract String detayGetir();

    // Getter'lar
    public int getId() { return id; }
    public String getKaynakIp() { return kaynakIp; }
    public String getHedefIp() { return hedefIp; }
    public String getKaynakUlke() { return kaynakUlke; }
    public String getHedefUlke() { return hedefUlke; }
    public String getDetayliKonum() { return detayliKonum; } // YENİ GETTER
    public int getSiddet() { return siddet; }
}