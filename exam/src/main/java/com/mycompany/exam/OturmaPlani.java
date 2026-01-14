package com.mycompany.exam; // Paket adınız

import java.util.ArrayList;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.DeviceGray;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.properties.VerticalAlignment;
import java.awt.Component;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.properties.AreaBreakType;
import com.itextpdf.layout.borders.Border;

public class OturmaPlani {

    // ana dizindeki font dosyası
    public static final String FONT_YOLU = "arial.ttf";
    
    // Renkler
    private static final Color RENK_DOLU = new DeviceRgb(144, 238, 144); // Yeşil
    private static final Color RENK_BOS = new DeviceGray(0.85f); // Açık Gri

   
    public static void exportToPdf(List<Sinav> sinavlar, List<Ogrenci> tumOgrenciler, Component parent) {
        
        // Öğrenci No'suna göre hızlı erişim için bir map 
        Map<String, Ogrenci> ogrenciMap = tumOgrenciler.stream()
                .collect(Collectors.toMap(Ogrenci::getOgrNo, ogrenci -> ogrenci, (e1, e2) -> e1)); // Yinelenen no varsa ilkini al

        JFileChooser fileChooser = new JFileChooser(javax.swing.filechooser.FileSystemView.getFileSystemView().getHomeDirectory());        fileChooser.setDialogTitle("Oturma Planı PDF'ini Kaydet");
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Dosyası (*.pdf)", "pdf"));

        if (fileChooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return; // İptal
        }
        String filePath = fileChooser.getSelectedFile().getAbsolutePath();
        if (!filePath.endsWith(".pdf")) filePath += ".pdf";

        try (PdfWriter writer = new PdfWriter(new FileOutputStream(filePath));
             PdfDocument pdf = new PdfDocument(writer);
             Document document = new Document(pdf)) {

            PdfFont font = PdfFontFactory.createFont(FONT_YOLU, PdfEncodings.IDENTITY_H, PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
            document.setFont(font);

            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

            //  Her Sınav için döngüye gir
            for (Sinav sinav : sinavlar) {
                // Sınava atanan öğrencilerin listesini hazırla
                Set<String> ogrNolar = sinav.getOgrenciNumaralari();
                List<Ogrenci> sinavOgrencileri = ogrNolar.stream()
                        .map(ogrenciMap::get) // Haritadan öğrenci nesnesini al
                        .filter(o -> o != null) // Haritada bulunamayanları atla
                        .collect(Collectors.toList());
                
                // Öğrencileri listeye atamak için bir iterator
                Iterator<Ogrenci> ogrenciIterator = sinavOgrencileri.iterator();

                // Her sınav için yeni bir sayfa
                document.add(new Paragraph(sinav.getDers().getDersAdi() + " Sınavı Oturma Planı")
                        .setFontSize(16).setBold().setTextAlignment(TextAlignment.CENTER));
                document.add(new Paragraph(
                        sinav.getBaslangic().format(dateFormatter) + " - " + 
                        sinav.getBaslangic().format(timeFormatter))
                        .setTextAlignment(TextAlignment.CENTER));

             
                // O sınavın her dersliği için döngüye gir
                for (Derslik derslik : sinav.getDerslikler()) {
                    document.add(new Paragraph("Derslik: " + derslik.getDerslikAdi())
                            .setFontSize(12).setBold().setMarginTop(15));

                   
                    int enine = derslik.getEnineSiraSayisi();
                    int boyuna = derslik.getBoyunaSiraSayisi();
                    int siraYapisi = derslik.getSiraYapisi();

                    if (enine == 0 || boyuna == 0 || siraYapisi == 0) {
                        document.add(new Paragraph("DİKKAT: Bu derslik için ('" + derslik.getDerslikAdi() + 
                                "') sıra yapısı bilgisi (en, boy, yapı) veritabanında bulunamadı. Oturma planı çizilemiyor.")
                                .setFontColor(DeviceRgb.RED));
                        continue; // Bu dersliği atla, sonraki dersliğe geç
                    }
                    
                    
                   
                    float seatWidth = 10f;  // Koltuklar için genişlik
                    float aisleWidth = 4f; // Koridorlar için dar genişlik
                    List<Float> columnWidths = new ArrayList<>();
                    
                    int sutunSayaci = 0;
                    for (int j = 1; j <= enine; j++) {
                        // Koridor ekleme mantığı
                        if ((j - 1) % siraYapisi == 0 && j != 1) {
                            columnWidths.add(aisleWidth); // Koridor için dar genişlik
                            sutunSayaci++;
                        }
                        // Koltuk ekleme mantığı
                        columnWidths.add(seatWidth); // Koltuk için geniş genişlik
                        sutunSayaci++;
                    }
                    
                    // List<Float>'ı float[] dizisine çevir
                    float[] columnWidthsArray = new float[columnWidths.size()];
                    for(int i=0; i < columnWidths.size(); i++) {
                        columnWidthsArray[i] = columnWidths.get(i);
                    }

                  
                    // tabloyu bu özel genişlik dizisiyle oluştur
                    Table oturmaPlaniTablosu = new Table(columnWidthsArray);
                    
                    oturmaPlaniTablosu.setWidth(UnitValue.createPercentValue(100)).setMarginBottom(20);

                 
                    int koltukNo = 1;
                    float sabitKoltukYuksekligi = 40f;
                    for (int i = 1; i <= boyuna; i++) { // satırlar
                        for (int j = 1; j <= enine; j++) { // sütunlar
                            
                            // Koridor
                            if ((j - 1) % siraYapisi == 0 && j != 1) {
                                Cell koridorCell = new Cell().setBorder(Border.NO_BORDER);
                                koridorCell.setHeight(sabitKoltukYuksekligi);
                                oturmaPlaniTablosu.addCell(koridorCell);                            }
                            


                            String koltukMetni = "";
                            Color koltukRengi = RENK_BOS;
                            boolean oturacak = false;
                            int grupIciIndex = (j - 1) % siraYapisi;

                         
                            if (siraYapisi == 2) { 
                                oturacak = (grupIciIndex == 0);
                            }  else { 
                                oturacak = (grupIciIndex % 2 == 0);
                            }

                            if (oturacak) {
                                if (ogrenciIterator.hasNext()) {
                                    Ogrenci o = ogrenciIterator.next();
                                    koltukMetni = o.getOgrNo() + "\n" + o.getAdSoyad();
                                    koltukRengi = RENK_DOLU;
                                } else {
                                    koltukMetni = "(BOŞ)"; // Öğrenci bitti ama yer var
                                    koltukRengi = RENK_DOLU; 
                                }
                            } else {
                                koltukMetni = String.valueOf(koltukNo); // Boş koltuk numarası
                            }
                            
                            koltukNo++; // Fiziksel koltuk no artsın
                            Paragraph p = new Paragraph(koltukMetni)
                                    .setFontSize(8)
                                    .setTextAlignment(TextAlignment.CENTER)
                                    .setMarginTop(0) // Paragrafın üst boşluğunu kaldır
                                    .setMarginBottom(0); // Paragrafın alt boşluğunu kaldır    
                            // Hücreyi oluştur ve ekle
                            Cell koltukCell = new Cell().add(p);
                            koltukCell.setBackgroundColor(koltukRengi);
                            koltukCell.setVerticalAlignment(VerticalAlignment.MIDDLE);
                            
                            //  Hücreye sabit yüksekliği ata
                            koltukCell.setHeight(sabitKoltukYuksekligi);
                            oturmaPlaniTablosu.addCell(koltukCell);
                        }
                    }
                    document.add(oturmaPlaniTablosu);
                }
                
                // Sınavlar arasına sayfa sonu ekle (son sınav hariç)
                if (sinavlar.indexOf(sinav) < sinavlar.size() - 1) {
                    document.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
                }
            }
            
            document.close();
            JOptionPane.showMessageDialog(parent, "Oturma planı PDF'i başarıyla kaydedildi:\n" + filePath);

        } catch (java.io.FileNotFoundException e) {
            JOptionPane.showMessageDialog(parent, "FONT HATASI: 'arial.ttf' dosyası projenin ana dizininde bulunamadı.\n" +
                "Lütfen C:\\Windows\\Fonts klasöründen 'arial.ttf' dosyasını kopyalayıp projenizin içine (pom.xml'in yanına) yapıştırın.",
                "Hata", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(parent, "PDF oturma planı oluşturulurken bir hata oluştu: " + e.getMessage(),
                    "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
}