package com.mycompany.exam;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import java.util.Iterator;
import javax.swing.filechooser.FileNameExtensionFilter;


public class DersListesiYukle extends javax.swing.JFrame {
     
    private File selectedFile;
     
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DersListesiYukle.class.getName());

    
    private String bolum; 

public DersListesiYukle(String bolum) {
    initComponents();
    this.bolum = bolum;
}
    public DersListesiYukle() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        dosyaSecBtn = new javax.swing.JButton();
        dosyaAdiAlani = new javax.swing.JTextField();
        yukleBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Ders Listesi Yükleme Ekranı");

        dosyaSecBtn.setText("Dosya Seç");
        dosyaSecBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dosyaSecBtnActionPerformed(evt);
            }
        });

        yukleBtn.setText("Yükle");
        yukleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                yukleBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(dosyaSecBtn)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(yukleBtn)
                            .addComponent(dosyaAdiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dosyaSecBtn)
                    .addComponent(dosyaAdiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addComponent(yukleBtn)
                .addContainerGap(119, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void dosyaSecBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dosyaSecBtnActionPerformed
       File desktopDir = new File(System.getProperty("user.home"), "Desktop");
    JFileChooser fileChooser = new JFileChooser(desktopDir);
    fileChooser.setFileFilter(new FileNameExtensionFilter("Excel/CSV Dosyaları", "csv", "xlsx"));

    int result = fileChooser.showOpenDialog(this);
    
    if (result == JFileChooser.APPROVE_OPTION) {
        selectedFile = fileChooser.getSelectedFile();
       
        dosyaAdiAlani.setText(selectedFile.getName());  
       }
    }//GEN-LAST:event_dosyaSecBtnActionPerformed

    private void yukleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_yukleBtnActionPerformed
        if (selectedFile == null) {
        JOptionPane.showMessageDialog(this, "Lütfen önce bir Excel dosyası seçin!");
        return;
    }

    try (FileInputStream fis = new FileInputStream(selectedFile);
         Workbook workbook = new XSSFWorkbook(fis);
         Connection conn = VeritabaniBaglantisi.baglan()) {

        Sheet sheet = workbook.getSheetAt(0); // ilk sayfa
        Iterator<Row> rowIterator = sheet.iterator();

        // Başlık satırlarını atla 
       String aktifSinif = ""; // geçerli sınıfı tut

while (rowIterator.hasNext()) {
    Row row = rowIterator.next();
    Cell firstCell = row.getCell(0);
    if (firstCell == null) continue;

    String cellValue = firstCell.toString().trim();

    // Sınıf başlıklarını yakala
    if (cellValue.matches(".*[1-4]\\.\\s*Sınıf.*")) { 
        aktifSinif = cellValue;
        System.out.println("🔸 Yeni sınıf: " + aktifSinif);
        continue;
    }

    // Seçmeli / Seçimlik başlıklarını yakala
    if (cellValue.toLowerCase().contains("seçmeli")) {
        aktifSinif = "Seçmeli Ders";
        System.out.println("🔸 Yeni sınıf: " + aktifSinif);
        continue;
    }
     if (cellValue.toLowerCase().contains("seçimlik")) {
        aktifSinif = "Seçimlik Ders";
        System.out.println("🔸 Yeni sınıf: " + aktifSinif);
        continue;
    }

    // "DERS KODU" yazan başlıkları atla
    if (cellValue.equalsIgnoreCase("DERS KODU")) continue;

    // Boş satırları atla
    if (cellValue.isEmpty()) continue;

    // Şimdi hücreleri oku
    String dersKodu = getCellValue(row.getCell(0));
    String dersAdi = getCellValue(row.getCell(1));
    String ogretimElemani = getCellValue(row.getCell(2));

    // Eğer ders kodu veya adı boşsa geç
    if (dersKodu.isEmpty() || dersAdi.isEmpty()) continue;

    // Veritabanına kaydet
    String sql = "INSERT INTO dersler (ders_kodu, ders_adi, ogretim_elemani, bolum, sinif) VALUES (?, ?, ?, ?, ?)";
    PreparedStatement ps = conn.prepareStatement(sql);
    ps.setString(1, dersKodu);
    ps.setString(2, dersAdi);
    ps.setString(3, ogretimElemani);
    ps.setString(4, bolum); 
    ps.setString(5, aktifSinif); 
    ps.executeUpdate();
}

        JOptionPane.showMessageDialog(this, "Excel verileri başarıyla yüklendi!");

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Yükleme sırasında hata: " + e.getMessage());
    }
    }//GEN-LAST:event_yukleBtnActionPerformed
private String getCellValue(Cell cell) {
    if (cell == null) return "";
    switch (cell.getCellType()) {
        case STRING:
            return cell.getStringCellValue().trim();
        case NUMERIC:
            return String.valueOf((int) cell.getNumericCellValue());
        default:
            return "";
    }
}
   
    public static void main(String args[]) {
       
      
        java.awt.EventQueue.invokeLater(() -> new DersListesiYukle().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField dosyaAdiAlani;
    private javax.swing.JButton dosyaSecBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton yukleBtn;
    // End of variables declaration//GEN-END:variables
}
