package com.mycompany.exam;

public class Derslik {
    private int id;
    private String bolumAdi;
    private String derslikKodu;
    private String derslikAdi;
    private int kapasite;
    private int enineSiraSayisi;
    private int boyunaSiraSayisi;
    private int siraYapisi;

    public Derslik(int id, String bolumAdi, String derslikKodu, String derslikAdi,
                   int kapasite, int enineSiraSayisi, int boyunaSiraSayisi, int siraYapisi) {
        this.id = id;
        this.bolumAdi = bolumAdi;
        this.derslikKodu = derslikKodu;
        this.derslikAdi = derslikAdi;
        this.kapasite = kapasite;
        this.enineSiraSayisi = enineSiraSayisi;
        this.boyunaSiraSayisi = boyunaSiraSayisi;
        this.siraYapisi = siraYapisi;
    }

    public int getId() { return id; }
    public String getBolumAdi() { return bolumAdi; }
    public String getDerslikKodu() { return derslikKodu; }
    public String getDerslikAdi() { return derslikAdi; }
    public int getKapasite() { return kapasite; }
    public int getEnineSiraSayisi() { return enineSiraSayisi; }
    public int getBoyunaSiraSayisi() { return boyunaSiraSayisi; }
    public int getSiraYapisi() { return siraYapisi; }

    @Override
    public String toString() {
        return derslikAdi + "("+kapasite+")";
    }
}
