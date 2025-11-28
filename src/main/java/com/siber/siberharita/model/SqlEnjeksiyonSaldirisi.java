package com.siber.siberharita.model;

public class SqlEnjeksiyonSaldirisi extends Saldiri {
    private String veritabaniTuru;
    private String sqlSorgusu;

    public SqlEnjeksiyonSaldirisi(int id, String kaynakIp, String hedefIp, String kaynakUlke, String hedefUlke, String detayliKonum, int siddet, String veritabaniTuru, String sqlSorgusu) {
        super(id, kaynakIp, hedefIp, kaynakUlke, hedefUlke, detayliKonum, siddet);
        this.veritabaniTuru = veritabaniTuru;
        this.sqlSorgusu = sqlSorgusu;
    }

    @Override
    public String detayGetir() {
        return "SQL Inj - " + veritabaniTuru;
    }

    public String getVeritabaniTuru() { return veritabaniTuru; }
    public String getSqlSorgusu() { return sqlSorgusu; }
}