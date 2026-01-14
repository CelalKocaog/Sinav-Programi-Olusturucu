package com.mycompany.exam;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import javax.swing.filechooser.FileNameExtensionFilter;

public class OgrenciListeYukle extends javax.swing.JFrame {
    private File selectedFile;
    
    private String bolum; 
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OgrenciListeYukle.class.getName());

    public OgrenciListeYukle(String bolum) {
        initComponents();
        this.bolum = bolum;
    }
    public OgrenciListeYukle() {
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

        jLabel1.setText("Öğrenci Listesi Yükleme Ekranı");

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
        // Eğer bir label veya text field varsa:
        dosyaAdiAlani.setText(selectedFile.getName());  // sadece dosya adı
       }
    }//GEN-LAST:event_dosyaSecBtnActionPerformed

    private void yukleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_yukleBtnActionPerformed
       if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Lütfen bir dosya seçin!");
            return;
        }

        try (FileInputStream fis = new FileInputStream(selectedFile);
             Workbook workbook = new XSSFWorkbook(fis);
             Connection conn = VeritabaniBaglantisi.baglan()) {

            conn.setAutoCommit(true);
            Sheet sheet = workbook.getSheetAt(0);

            int basariSayisi = 0;
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // başlık satırını atla

                String ogrNo = getCellValue(row.getCell(0));
                String adSoyad = getCellValue(row.getCell(1));
                String sinif = getCellValue(row.getCell(2));
                String dersKodu = getCellValue(row.getCell(3));

                if (ogrNo.isEmpty() || adSoyad.isEmpty()) continue;

                String sql = "INSERT INTO ogrenci (ogr_no, ad_soyad, sinif, ders_kodu, bolum) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, ogrNo);
                ps.setString(2, adSoyad);
                ps.setString(3, sinif);
                ps.setString(4, dersKodu);
                ps.setString(5, bolum);
                ps.executeUpdate();

                basariSayisi++;
            }

            JOptionPane.showMessageDialog(this, "✅ " + basariSayisi + " öğrenci başarıyla yüklendi.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Yükleme sırasında hata: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_yukleBtnActionPerformed

   
     private String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC: return String.valueOf((long) cell.getNumericCellValue());
            default: return "";
        }
     }
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(() -> new OgrenciListeYukle().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField dosyaAdiAlani;
    private javax.swing.JButton dosyaSecBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton yukleBtn;
    // End of variables declaration//GEN-END:variables
}
