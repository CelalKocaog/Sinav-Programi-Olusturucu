package com.mycompany.exam; // Paket adınız

import java.awt.Component;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.Comparator; 
import java.util.List;
import java.util.Locale; 
import java.util.stream.Collectors;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress; 
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelOlustur {

        public static void exportToExcel(List<Sinav> sinavlar, String bolumAdi,String sinavTuru, Component parent) {

        JFileChooser fileChooser = new JFileChooser(javax.swing.filechooser.FileSystemView.getFileSystemView().getHomeDirectory());        fileChooser.setDialogTitle("Excel Raporunu Kaydet");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Excel Dosyası (*.xlsx)", "xlsx"));

        if (fileChooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return; // Kullanıcı iptal etti
        }

        String filePath = fileChooser.getSelectedFile().getAbsolutePath();
        if (!filePath.endsWith(".xlsx")) {
            filePath += ".xlsx";
        }

        // Excel Başlıklarını Oluştur
        String[] headers = {"Tarih", "Sınav Saati", "Ders Adı", "Öğretim Elemanı", "Derslik"};

        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fileOut = new FileOutputStream(filePath)) {

            Sheet sheet = workbook.createSheet("Sınav Programı");

            
            
            // Başlık Stili 
            CellStyle titleStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 16);
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Tablo Başlık Stili 
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);

        
            
            //Ana Başlı
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            String title = bolumAdi.toUpperCase(new Locale("tr", "TR")) + " BÖLÜMÜ " +sinavTuru.toUpperCase(new Locale("tr","TR"))+" SINAV PROGRAMI";
            titleCell.setCellValue(title);
            titleCell.setCellStyle(titleStyle);
            
            // Başlık hücrelerini birleştir 
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));
            
            
            
            //  Tablo Başlıkları
            Row headerRow = sheet.createRow(2); 
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            
            int rowNum = 3; // Veriler 3. satırdan başlasın
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

            // Sınavları tarihe/saate göre sırala
            sinavlar.sort(Comparator.comparing(Sinav::getBaslangic));

            for (Sinav sinav : sinavlar) {
                Row row = sheet.createRow(rowNum++);
                Ders ders = sinav.getDers(); 

                row.createCell(0).setCellValue(sinav.getBaslangic().format(dateFormatter));
                row.createCell(1).setCellValue(sinav.getBaslangic().format(timeFormatter));

                // Ders Adı
                String tamDersAdi = ders.getDersAdi() + " (" + ders.getSinif() + ". Sınıf)";
                row.createCell(2).setCellValue(tamDersAdi);

                // Öğretim Elemanı
                row.createCell(3).setCellValue(sinav.getDers().getOgretimElemani());
                // Derslikler
                String dersliklerStr = sinav.getDerslikler().stream()
                                         .map(Derslik::getDerslikAdi)
                                         .collect(Collectors.joining(" - "));
                row.createCell(4).setCellValue(dersliklerStr);
            }

            // Sütunları otomatik genişlet
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            //  Dosyayı kaydet
            workbook.write(fileOut);
            JOptionPane.showMessageDialog(parent, "Excel raporu başarıyla kaydedildi:\n" + filePath);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(parent, "Excel oluşturulurken bir hata oluştu: " + e.getMessage(), 
                                          "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
}