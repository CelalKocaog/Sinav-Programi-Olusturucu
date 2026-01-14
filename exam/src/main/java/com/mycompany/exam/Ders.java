package com.mycompany.exam;

public class Ders {
    private String dersKodu;
    private String dersAdi;
    private String ogretimElemani;
    private String bolum;
    private String sinif;
    private int sinavSuresi;

    public Ders(String dersKodu, String dersAdi, String ogretimElemani, String bolum, String sinif, int sinavSuresi) {
        this.dersKodu = dersKodu;
        this.dersAdi = dersAdi;
        this.ogretimElemani = ogretimElemani;
        this.bolum = bolum;
        this.sinif = sinif;
        this.sinavSuresi = sinavSuresi;
    }

    public String getDersKodu() { return dersKodu; }
    public String getDersAdi() { return dersAdi; }
    public String getOgretimElemani() { return ogretimElemani; }
    public String getBolum() { return bolum; }
    public String getSinif() { return sinif; }
    public int getSinavSuresi() { return sinavSuresi; }

    public void setSinavSuresi(int sure) { this.sinavSuresi = sure; }

    @Override
    public String toString() {
        return dersAdi + " (" + dersKodu + ")";
    }
}
