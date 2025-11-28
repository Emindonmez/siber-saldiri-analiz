package com.siber.siberharita.model;

public class DdosSaldirisi extends Saldiri {
    private int paketBoyutu;

    public DdosSaldirisi(int id, String kaynakIp, String hedefIp, String kaynakUlke, String hedefUlke, String detayliKonum, int siddet, int paketBoyutu) {
        // super() içine 'detayliKonum' eklendi
        super(id, kaynakIp, hedefIp, kaynakUlke, hedefUlke, detayliKonum, siddet);
        this.paketBoyutu = paketBoyutu;
    }

    @Override
    public String detayGetir() {
        return "DDoS - " + paketBoyutu + " kbps";
    }

    public int getPaketBoyutu() { return paketBoyutu; }
}