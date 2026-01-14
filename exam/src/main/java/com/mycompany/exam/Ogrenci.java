package com.mycompany.exam;

public class Ogrenci {
    private int id;
    private String ogrNo;
    private String adSoyad;
    private String sinif;
    private String dersKodu;
    private String bolum;

    public Ogrenci(int id, String ogrNo, String adSoyad, String sinif, String dersKodu, String bolum) {
        this.id = id;
        this.ogrNo = ogrNo;
        this.adSoyad = adSoyad;
        this.sinif = sinif;
        this.dersKodu = dersKodu;
        this.bolum = bolum;
    }

    public int getId() { return id; }
    public String getOgrNo() { return ogrNo; }
    public String getAdSoyad() { return adSoyad; }
    public String getSinif() { return sinif; }
    public String getDersKodu() { return dersKodu; }
    public String getBolum() { return bolum; }

    @Override
    public String toString() {
        return ogrNo + " - " + adSoyad + " (" + sinif + ")";
    }
}
