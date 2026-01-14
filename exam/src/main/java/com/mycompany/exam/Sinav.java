package com.mycompany.exam;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.HashSet;
import java.util.List;

public class Sinav {
    private Ders ders;
    private List<Derslik> derslikler;
    private LocalDateTime baslangic;
    private LocalDateTime bitis;
    
    private Set<String> ogrenciNumaralari = new HashSet<>();


    public Sinav(Ders ders, List<Derslik> derslikler, LocalDateTime baslangic, LocalDateTime bitis) {
        this.ders = ders;
        this.derslikler = derslikler;
        this.baslangic = baslangic;
        this.bitis = bitis;
    }

    public Ders getDers() { return ders; }
    public List<Derslik> getDerslikler() { return derslikler; }
    public LocalDateTime getBaslangic() { return baslangic; }
    public LocalDateTime getBitis() { return bitis; }
    
    public void setOgrenciNumaralari(Set<String> ogrenciNumaralari) {
        this.ogrenciNumaralari = ogrenciNumaralari;
    }

    public Set<String> getOgrenciNumaralari() {
        return ogrenciNumaralari;
    }
    

    @Override
    public String toString() {
        return ders.getDersAdi() + " | " +
                baslangic.toLocalTime() + " - " +
                bitis.toLocalTime() + " | " +
                derslikler.stream().map(Derslik::getDerslikAdi).toList();
    }
}
