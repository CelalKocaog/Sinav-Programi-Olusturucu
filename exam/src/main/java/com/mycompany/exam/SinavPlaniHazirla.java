package com.mycompany.exam;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

public class SinavPlaniHazirla {

    private String bolum;
    private List<Ders> dersler;
    private List<Ogrenci> ogrenciler;
    private List<Derslik> tumDerslikler;
    private List<String> haricGunler;
    private LocalTime gunBaslangic;
    private LocalTime gunBitis;
    private LocalDate baslangicTarihi;
    private LocalDate bitisTarihi;
    private int beklemeSuresi = 15;
    private boolean ogrenciCakismasiKontrolEdilsin;

    
    public SinavPlaniHazirla(String bolum, List<Ders> dersler, List<Ogrenci> ogrenciler,
                                    List<Derslik> derslikler,
                                    LocalTime gunBaslangic, LocalTime gunBitis,
                                    List<String> haricGunler,
                                    LocalDate baslangicTarihi, LocalDate bitisTarihi,
                                    boolean cakismaKontroluAktif) {
        this.bolum = bolum;
        this.dersler = dersler;
        this.ogrenciler = ogrenciler;
        this.tumDerslikler = derslikler;
        this.gunBaslangic = gunBaslangic;
        this.gunBitis = gunBitis;
        this.baslangicTarihi = baslangicTarihi;
        this.bitisTarihi = bitisTarihi;
        this.haricGunler = haricGunler;
        this.ogrenciCakismasiKontrolEdilsin = cakismaKontroluAktif;
    }


    public List<Sinav> olustur() throws Exception {
        List<Sinav> sinavlar = new ArrayList<>();
        List<Ders> tumDerslerHavuzu = new ArrayList<>(dersler);

        int toplamMusaitGunler = hesaplaMusaitGunSayisi(baslangicTarihi, bitisTarihi);
        if (toplamMusaitGunler == 0) {
            throw new Exception("Sınav yapmak için seçilen tarihler arasında hiç uygun gün bulunamadı.");
        }

        Map<String, Long> sinifToplamSinavSayisi = dersler.stream()
                .collect(Collectors.groupingBy(Ders::getSinif, Collectors.counting()));
        
        for (Map.Entry<String, Long> entry : sinifToplamSinavSayisi.entrySet()) {
            String sinif = entry.getKey();
            long toplamSinav = entry.getValue();
            if (toplamSinav > (long) toplamMusaitGunler * 2) {
                throw new Exception(
                        sinif + ". Sınıf için " + toplamMusaitGunler + " günde " + toplamSinav + " sınav sığdırılamaz. " +
                                "(Günlük '2' sınav limitini aşıyor.)"
                );
            }
        }

        
        // Hangi gün, hangi derslerin yapılacağını tutan ana plan haritası
        Map<LocalDate, List<Ders>> gunlukPlan = new HashMap<>();
        // Hangi gün, hangi sınıftan kaç sınav planlandığını tutan sayaç
        Map<LocalDate, Map<String, Integer>> gunlukSinifSayaci = new HashMap<>();
        // Hangi gün toplam kaç sınav planlandığını tutan yük haritası
        Map<LocalDate, Integer> gunlukToplamYuk = new HashMap<>();
        
        // Kullanılabilir günlerin bir listesini al
        List<LocalDate> musaitGunler = getMusaitGunListesi(baslangicTarihi, bitisTarihi);
        
        // Tüm haritaları boş başlat
        for (LocalDate day : musaitGunler) {
            gunlukPlan.put(day, new ArrayList<>());
            gunlukToplamYuk.put(day, 0);
            gunlukSinifSayaci.put(day, new HashMap<>());
        }

        // Dersleri sınıflara göre grupla, her sınıfın listesini de süreye göre sırala
        Map<String, List<Ders>> siniflaraGoreDersler = dersler.stream() 
            .sorted(Comparator.comparingInt(Ders::getSinavSuresi).reversed()) // Önce süreye göre sırala
            .collect(Collectors.groupingBy(Ders::getSinif)); // Sonra grupla

        // Sınıfları, en çok sınavı olandan en aza doğru sırala
        List<String> siraliSiniflar = siniflaraGoreDersler.keySet().stream()
            .sorted(Comparator.comparingInt(s -> siniflaraGoreDersler.get(s).size()).reversed())
            .collect(Collectors.toList());

        // Ana planlama döngüsü
        for (String sinif : siraliSiniflar) {
            List<Ders> sinifinDersleri = siniflaraGoreDersler.get(sinif);
            
            for (Ders ders : sinifinDersleri) {
                musaitGunler.sort(Comparator
                    .comparingInt(gunlukToplamYuk::get) 
                    .thenComparingInt(gun -> gunlukSinifSayaci.get(gun).getOrDefault(sinif, 0))
                );

                LocalDate enIyiGun = null;
                for (LocalDate gun : musaitGunler) {
                    int buSinifinBuGunkiSayisi = gunlukSinifSayaci.get(gun).getOrDefault(sinif, 0);
                    
                    if (buSinifinBuGunkiSayisi < 2) {
                       
                        enIyiGun = gun;
                        break;
                    }
                }

                if (enIyiGun != null) {
                    // Plan haritasına bu dersi ekle
                    gunlukPlan.get(enIyiGun).add(ders);
                    // O günün toplam yükünü 1 artır
                    gunlukToplamYuk.put(enIyiGun, gunlukToplamYuk.get(enIyiGun) + 1);
                    // O günün o sınıfa ait sayacını 1 artır
                    gunlukSinifSayaci.get(enIyiGun).put(sinif, gunlukSinifSayaci.get(enIyiGun).getOrDefault(sinif, 0) + 1);
                    
                    //Plana giren dersi ana havuzdan çıkar
                    tumDerslerHavuzu.remove(ders); 
                } 
                // else durumu: Ders plana giremedi, tumDerslerHavuzunda kaldı.
            }
        }
        
        // tumDerslerHavuzu sadece plana giremeyen dersleri içeriyor.
        

        //Plana girenleri yerleştir
        LocalDate tarih = baslangicTarihi;
        // Plana giren ama o günün saatlerine sığmayanları takip et
        List<Ders> tumYerlestirilemeyenler = new ArrayList<>(); 

        while (!tarih.isAfter(bitisTarihi)) {

            if (isHaricGun(tarih)) {
                tarih = tarih.plusDays(1);
                continue;
            }

            
            List<Ders> bugunYapilacaklar = gunlukPlan.get(tarih);
            if (bugunYapilacaklar == null || bugunYapilacaklar.isEmpty()) {
                tarih = tarih.plusDays(1);
                continue; 
            }

            // En verimli yerleşim için bugünün planını süreye göre sırala
            bugunYapilacaklar.sort(Comparator.comparingInt(Ders::getSinavSuresi).reversed());

            LocalTime saat = gunBaslangic;
            List<Derslik> musaitDerslikler = new ArrayList<>(tumDerslikler);
            
            // Yerleştiremediklerimizi takip etmek için planın bir kopyasını oluştur
            List<Ders> bugunKalanPlan = new ArrayList<>(bugunYapilacaklar);

            while (saat.isBefore(gunBitis) && !bugunKalanPlan.isEmpty()) {

                Ders ders = bugunKalanPlan.get(0);
                int ogrSayisi = (int) ogrenciler.stream()
                        .filter(o -> o.getDersKodu().equalsIgnoreCase(ders.getDersKodu()))
                        .count();

                List<Derslik> secilenDerslikler = uygunDerslikleriBul(ogrSayisi, musaitDerslikler);
                if (secilenDerslikler.isEmpty()) {
                    saat = saat.plusMinutes(beklemeSuresi);
                    musaitDerslikler = new ArrayList<>(tumDerslikler);
                    continue;
                }

                LocalTime bitis = saat.plusMinutes(ders.getSinavSuresi());
                if (bitis.isAfter(gunBitis)) {
                    break; // Bu ders sığmıyor, günü bitir
                }

                LocalDateTime baslangicZamani = LocalDateTime.of(tarih, saat);
                LocalDateTime bitisZamani = LocalDateTime.of(tarih, bitis);

                Sinav yeniSinav = new Sinav(ders, secilenDerslikler, baslangicZamani, bitisZamani);
                Set<String> ogrNoSet = ogrenciler.stream()
                        .filter(o -> o.getDersKodu().equalsIgnoreCase(ders.getDersKodu()))
                        .map(Ogrenci::getOgrNo)
                        .collect(Collectors.toSet());
                yeniSinav.setOgrenciNumaralari(ogrNoSet);

            
                if (ogrenciCakisiyorMu(yeniSinav, sinavlar)) {
                    saat = saat.plusMinutes(beklemeSuresi);
                    musaitDerslikler = new ArrayList<>(tumDerslikler);
                    continue;
                }

               
                sinavlar.add(yeniSinav);
                bugunKalanPlan.remove(ders);  
                musaitDerslikler.removeAll(secilenDerslikler);
                
               
                // Aynı saatte diğer sınavları da başlat
                for (Ders diger : new ArrayList<>(bugunKalanPlan)) { 
                    if (diger.equals(ders)) continue;

                    int digerOgrSayisi = (int) ogrenciler.stream()
                            .filter(o -> o.getDersKodu().equalsIgnoreCase(diger.getDersKodu()))
                            .count();

                    List<Derslik> digerDerslikler = uygunDerslikleriBul(digerOgrSayisi, musaitDerslikler);
                    
                    Sinav digerSinav = new Sinav(diger, digerDerslikler, baslangicZamani, bitisZamani);
                    Set<String> digerOgrNoSet = ogrenciler.stream()
                            .filter(o -> o.getDersKodu().equalsIgnoreCase(diger.getDersKodu()))
                            .map(Ogrenci::getOgrNo)
                            .collect(Collectors.toSet());
                    digerSinav.setOgrenciNumaralari(digerOgrNoSet);

                    if (!digerDerslikler.isEmpty() &&
                            !ogrenciCakisiyorMu(digerSinav, sinavlar)) {

                        sinavlar.add(digerSinav);
                        bugunKalanPlan.remove(diger); 
                        musaitDerslikler.removeAll(digerDerslikler);
                        
                      }
                } 

                saat = bitis.plusMinutes(beklemeSuresi);
                musaitDerslikler = new ArrayList<>(tumDerslikler);

            }

            // Gün bittiğinde bugunKalanPlanda kalanlar sığmamış demektir.
            if (!bugunKalanPlan.isEmpty()) {
                // Sığmayanları toplam listeye ekle
                tumYerlestirilemeyenler.addAll(bugunKalanPlan);
            }

            tarih = tarih.plusDays(1); 
        
        } 

       
        
        // Plana giren ama sığmayanlar (zaman/yer yetmedi)
        if (!tumYerlestirilemeyenler.isEmpty()) {
            System.err.println("️ UYARI: Takvim bitti ancak " + tumYerlestirilemeyenler.size() + 
                               " ders (ZAMAN YETMEDİĞİ İÇİN) yerleştirilemedi!");
        }
        
        //  Plana hiç giremeyenler (2/sınıf/gün kuralı yüzünden)
        // (tumDerslerHavuzunda kalanlar)
        if (!tumDerslerHavuzu.isEmpty()) {
            System.err.println("️ UYARI: Takvim bitti ancak " + tumDerslerHavuzu.size() + 
                               " ders (GÜNLÜK SINIF LİMİTİ YÜZÜNDEN) plana dahi alınamadı!");
            
            // Toplam sığmayan listesine ekle
            tumYerlestirilemeyenler.addAll(tumDerslerHavuzu);
        }

       
        if (!tumYerlestirilemeyenler.isEmpty()) {
            // Sığmayan derslerin listesini oluştur
            String sığmayanDersAdları = tumYerlestirilemeyenler.stream()
                    .map(Ders::getDersAdi)
                    .collect(Collectors.joining("\n- "));

            javax.swing.JOptionPane.showMessageDialog(null,
                    "Takvim bitti ancak toplam " + tumYerlestirilemeyenler.size() + " ders yerleştirilemedi.\n\n" +
                    "Olası Nedenler:\n" +
                    "1. Günlük sınav saat aralığı (örn: 09:00-17:00) çok dar olabilir.\n" +
                    "2. Günlük 2 sınav/sınıf kuralı, derslerin günlere sığmasını engellemiş olabilir.\n\n" +
                    "Sığmayan Dersler:\n- " + sığmayanDersAdları,
                    "Yerleştirme Uyarısı",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
        }

        return sinavlar;
    }


    private List<Derslik> uygunDerslikleriBul(int ogrSayisi, List<Derslik> musaitDerslikler) {
        List<Derslik> sirali = musaitDerslikler.stream()
                .sorted(Comparator.comparingInt(Derslik::getKapasite).reversed())
                .toList();

        List<Derslik> enUygun = new ArrayList<>();
        int minDerslikSayisi = Integer.MAX_VALUE;
        int minFazlalik = Integer.MAX_VALUE;

        int n = sirali.size();
        for (int i = 1; i < (1 << n); i++) {
            List<Derslik> secilen = new ArrayList<>();
            int toplam = 0;
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    secilen.add(sirali.get(j));
                    toplam += sirali.get(j).getKapasite();
                }
            }

            if (toplam >= ogrSayisi) {
                int derslikSayisi = secilen.size();
                int fazlalık = toplam - ogrSayisi;
                if (derslikSayisi < minDerslikSayisi ||
                        (derslikSayisi == minDerslikSayisi && fazlalık < minFazlalik)) {
                    minDerslikSayisi = derslikSayisi;
                    minFazlalik = fazlalık;
                    enUygun = new ArrayList<>(secilen);
                }
            }
        }
        return enUygun;
    }

   
    private boolean ogrenciCakisiyorMu(Sinav yeni, List<Sinav> mevcut) {
        if (!this.ogrenciCakismasiKontrolEdilsin) {
            return false;
        }

        if (yeni.getOgrenciNumaralari() == null || yeni.getOgrenciNumaralari().isEmpty()) {
            return false;
        }

        for (Sinav s : mevcut) {
            if (!s.getBaslangic().toLocalDate().equals(yeni.getBaslangic().toLocalDate())) continue;
            if (s.getOgrenciNumaralari() == null || s.getOgrenciNumaralari().isEmpty()) {
                continue;
            }

            boolean saatCakisiyor = !(yeni.getBitis().isBefore(s.getBaslangic())
                    || yeni.getBaslangic().isAfter(s.getBitis()));

            if (!saatCakisiyor) continue;

            for (String ogrNo : yeni.getOgrenciNumaralari()) {
                if (s.getOgrenciNumaralari().contains(ogrNo)) {
                    System.out.println("️ ÇAKIŞMA: " + yeni.getDers().getDersKodu() + " ve " + s.getDers().getDersKodu() + " (Öğrenci: " + ogrNo + ")");
                    return true;
                }
            }
        }
        return false;
    }

    
    private boolean isHaricGun(LocalDate tarih) {
        DayOfWeek gun = tarih.getDayOfWeek();
        for (String haric : haricGunler) {
            switch (haric.toLowerCase()) {
                case "pazartesi" -> { if (gun == DayOfWeek.MONDAY) return true; }
                case "salı" -> { if (gun == DayOfWeek.TUESDAY) return true; }
                case "çarşamba" -> { if (gun == DayOfWeek.WEDNESDAY) return true; }
                case "perşembe" -> { if (gun == DayOfWeek.THURSDAY) return true; }
                case "cuma" -> { if (gun == DayOfWeek.FRIDAY) return true; }
                case "cumartesi" -> { if (gun == DayOfWeek.SATURDAY) return true; }
                case "pazar" -> { if (gun == DayOfWeek.SUNDAY) return true; }
            }
        }
        return false;
    }
  
    private int hesaplaMusaitGunSayisi(LocalDate baslangic, LocalDate bitis) {
        int gunSayisi = 0;
        LocalDate tempTarih = baslangic;
        while (!tempTarih.isAfter(bitis)) {
            if (!isHaricGun(tempTarih)) {
                gunSayisi++;
            }
            tempTarih = tempTarih.plusDays(1);
        }
        return gunSayisi;
    }
    
    
    private List<LocalDate> getMusaitGunListesi(LocalDate baslangic, LocalDate bitis) {
        List<LocalDate> gunler = new ArrayList<>();
        LocalDate tempTarih = baslangic;
        while (!tempTarih.isAfter(bitis)) {
            if (!isHaricGun(tempTarih)) {
                gunler.add(tempTarih);
            }
            tempTarih = tempTarih.plusDays(1);
        }
        return gunler;
    }
}