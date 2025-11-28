package com.siber.siberharita.model;

public class PhishingSaldirisi extends Saldiri {
    private String phishingTuru;

    public PhishingSaldirisi(int id, String kaynakIp, String hedefIp, String kaynakUlke, String hedefUlke, String detayliKonum, int siddet, String phishingTuru) {
        super(id, kaynakIp, hedefIp, kaynakUlke, hedefUlke, detayliKonum, siddet);
        this.phishingTuru = phishingTuru;
    }

    @Override
    public String detayGetir() {
        return "Phishing - " + phishingTuru;
    }

    public String getPhishingTuru() { return phishingTuru; }
}