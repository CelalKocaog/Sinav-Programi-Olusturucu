package com.mycompany.exam;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class SinavProgramiOlustur extends javax.swing.JFrame {
    
    private String bolum;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SinavProgramiOlustur.class.getName());

    private List<String> haricGunler = new ArrayList<>();
    private List<String> cikartilacakDersler = new ArrayList<>();
    
  public SinavProgramiOlustur(){
      initComponents();
  }
   
    public SinavProgramiOlustur(String bolum) {
        initComponents();
        this.bolum=bolum;
        setTitle("Sınav Programı Oluşturma Ekranı");
        setLocationRelativeTo(null);
    
        beklemeSuresiAlani.setText("15");
        baslangicSaatiAlani.setText("09:00");
        bitisSaatiAlani.setText("17:00");

        haricGunlerAlani.removeAllItems();
        haricGunlerAlani.addItem("Pazartesi");
        haricGunlerAlani.addItem("Salı");
        haricGunlerAlani.addItem("Çarşamba");
        haricGunlerAlani.addItem("Perşembe");
        haricGunlerAlani.addItem("Cuma");
        haricGunlerAlani.addItem("Cumartesi");
        haricGunlerAlani.addItem("Pazar");

       
        sinavTuruAlani.removeAllItems();
        sinavTuruAlani.addItem("Vize");
        sinavTuruAlani.addItem("Final");
        sinavTuruAlani.addItem("Bütünleme");

        dersleriYukle();
        sinavSureDersiYukle();

        // ComboBox seçim değiştiğinde o dersin süresi yazılsın
        sinavSureDersi.addActionListener(e -> secilenDersinSuresiniYazdir());
    
    }
    private void dersleriYukle() {
        try (Connection conn = VeritabaniBaglantisi.baglan()) {
            String sql = "SELECT ders_adi FROM dersler";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            dersAdi.removeAllItems();
            while (rs.next()) {
                dersAdi.addItem(rs.getString("ders_adi"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ders listesi yüklenemedi: " + e.getMessage());
        }
    }
    
    private void sinavSureDersiYukle() {
        try (Connection conn = VeritabaniBaglantisi.baglan()) {
            String sql = "SELECT \"ders_adi\" FROM dersler";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            sinavSureDersi.removeAllItems();
            while (rs.next()) {
                sinavSureDersi.addItem(rs.getString("ders_adi"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Sınav süresi ders listesi yüklenemedi: " + e.getMessage());
        }
    }

    private void secilenDersinSuresiniYazdir() {
        String secilenDers = (String) sinavSureDersi.getSelectedItem();
        if (secilenDers == null) return;

        try (Connection con = VeritabaniBaglantisi.baglan()) {
            String sql = "SELECT \"sinav_suresi\" FROM dersler WHERE \"ders_adi\" = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, secilenDers);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int sure = rs.getInt("sinav_suresi");
                sinavSureAlani.setText(String.valueOf(sure));
            } else {
                sinavSureAlani.setText("75"); 
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Süre bilgisi alınamadı: " + e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToolBar1 = new javax.swing.JToolBar();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        bitisTarihiAlani = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        gunEkleBtn = new javax.swing.JButton();
        gunKaldirBtn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        cikarilacakEkleBtn = new javax.swing.JButton();
        cikarilacakKaldirBtn = new javax.swing.JButton();
        baslangicTarihiAlani = new com.toedter.calendar.JDateChooser();
        haricGunlerAlani = new javax.swing.JComboBox<>();
        sinavTuruAlani = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        sinavSureAlani = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        beklemeSuresiAlani = new javax.swing.JTextField();
        cakismaKontrol = new javax.swing.JCheckBox();
        dersAdi = new javax.swing.JComboBox<>();
        sinavSureDersi = new javax.swing.JComboBox<>();
        sureGuncelleBtn = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        baslangicSaatiAlani = new javax.swing.JFormattedTextField();
        bitisSaatiAlani = new javax.swing.JFormattedTextField();
        programOlusturBtn = new javax.swing.JButton();

        jToolBar1.setRollover(true);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Sınav Programı Oluşturma Ekranı");

        jLabel2.setText("Tarih Aralığı :");

        jLabel3.setText("Hariç Günler :");

        gunEkleBtn.setText("Ekle");
        gunEkleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gunEkleBtnActionPerformed(evt);
            }
        });

        gunKaldirBtn.setText("Kaldır");
        gunKaldirBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gunKaldirBtnActionPerformed(evt);
            }
        });

        jLabel4.setText("Çıkarılacak Dersler :");

        cikarilacakEkleBtn.setText("Ekle");
        cikarilacakEkleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cikarilacakEkleBtnActionPerformed(evt);
            }
        });

        cikarilacakKaldirBtn.setText("Kaldır");
        cikarilacakKaldirBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cikarilacakKaldirBtnActionPerformed(evt);
            }
        });

        haricGunlerAlani.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        sinavTuruAlani.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setText("Sınav Türü :");

        jLabel6.setText("Sınav Süresi :");

        sinavSureAlani.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sinavSureAlaniActionPerformed(evt);
            }
        });

        jLabel7.setText("Bekleme Süresi :");

        beklemeSuresiAlani.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                beklemeSuresiAlaniActionPerformed(evt);
            }
        });

        cakismaKontrol.setText("Sınavların Aynı Zamana Denk Gelmemesi");

        dersAdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        dersAdi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersAdiActionPerformed(evt);
            }
        });

        sinavSureDersi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        sureGuncelleBtn.setText("Ayarla");
        sureGuncelleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sureGuncelleBtnActionPerformed(evt);
            }
        });

        jLabel8.setText("Saat Aralığı :");

        programOlusturBtn.setText("Oluştur");
        programOlusturBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                programOlusturBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(41, 41, 41)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel3)
                                .addComponent(jLabel2)))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jLabel4)))
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sinavTuruAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(baslangicTarihiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(21, 21, 21)
                                    .addComponent(bitisTarihiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(dersAdi, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(21, 21, 21)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(cikarilacakEkleBtn)
                                        .addComponent(cikarilacakKaldirBtn)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(bitisSaatiAlani, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
                                                .addComponent(sinavSureAlani, javax.swing.GroupLayout.Alignment.LEADING))
                                            .addGap(18, 18, 18)
                                            .addComponent(sureGuncelleBtn))))))
                        .addGap(0, 73, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sinavSureDersi, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(haricGunlerAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(gunEkleBtn)
                                    .addComponent(gunKaldirBtn)))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(baslangicSaatiAlani, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
                                .addComponent(beklemeSuresiAlani, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(cakismaKontrol)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(140, 140, 140)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(178, 178, 178)
                        .addComponent(programOlusturBtn)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(bitisTarihiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(baslangicTarihiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel2))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(haricGunlerAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(gunEkleBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(gunKaldirBtn)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(cikarilacakEkleBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cikarilacakKaldirBtn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(dersAdi, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sinavTuruAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(sinavSureDersi, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sinavSureAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sureGuncelleBtn))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(beklemeSuresiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(baslangicSaatiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bitisSaatiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(cakismaKontrol)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(programOlusturBtn)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    

    private void beklemeSuresiAlaniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_beklemeSuresiAlaniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_beklemeSuresiAlaniActionPerformed

    private void gunEkleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gunEkleBtnActionPerformed
       String gun = haricGunlerAlani.getSelectedItem().toString();
        if (!haricGunler.contains(gun)) {
            haricGunler.add(gun);
            JOptionPane.showMessageDialog(this, gun + " hariç günlere eklendi.");
        } else {
            JOptionPane.showMessageDialog(this, gun + " zaten eklenmiş.");
        }
    
    }//GEN-LAST:event_gunEkleBtnActionPerformed

    private void gunKaldirBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gunKaldirBtnActionPerformed
        String gun = haricGunlerAlani.getSelectedItem().toString();
         haricGunler.remove(gun);
       JOptionPane.showMessageDialog(this, gun + " listeden çıkarıldı.");
    }//GEN-LAST:event_gunKaldirBtnActionPerformed

    private void cikarilacakEkleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cikarilacakEkleBtnActionPerformed
          String ders = dersAdi.getSelectedItem().toString();
        if (!cikartilacakDersler.contains(ders)) {
            cikartilacakDersler.add(ders);
            JOptionPane.showMessageDialog(this, ders + " sınav dışı bırakıldı.");
        } else {
            JOptionPane.showMessageDialog(this, ders + " zaten çıkarılmış.");
        }
    }//GEN-LAST:event_cikarilacakEkleBtnActionPerformed

    private void cikarilacakKaldirBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cikarilacakKaldirBtnActionPerformed
       String ders = haricGunlerAlani.getSelectedItem().toString();
        cikartilacakDersler.remove(ders);
        JOptionPane.showMessageDialog(this, ders + " yeniden dahil edildi.");
    
    }//GEN-LAST:event_cikarilacakKaldirBtnActionPerformed

    private void dersAdiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersAdiActionPerformed
        try (Connection conn = VeritabaniBaglantisi.baglan()) {
        String sql = "SELECT ders_adi FROM dersler";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            dersAdi.addItem(rs.getString("ders_adi"));
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Ders listesi yüklenemedi: " + e.getMessage());
    }
    }//GEN-LAST:event_dersAdiActionPerformed

    private void programOlusturBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_programOlusturBtnActionPerformed
        String sinavTuru=sinavTuruAlani.getSelectedItem().toString();

        try {
        System.out.println("Aktif Bölüm: " + bolum);
        
        String baslangicStr = baslangicSaatiAlani.getText(); 
        String bitisStr = bitisSaatiAlani.getText();         
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime gunBaslangic = LocalTime.parse(baslangicStr, formatter);
        LocalTime gunBitis = LocalTime.parse(bitisStr, formatter);
          
        LocalDate baslangicTarihi = baslangicTarihiAlani.getDate()
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        LocalDate bitisTarihi = bitisTarihiAlani.getDate()
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        
    
        List<Ders> dersler = VerileriAl.dersleriCek(bolum);
        List<Ogrenci> ogrenciler = VerileriAl.ogrencileriCek(bolum);
        List<Derslik> derslikler = VerileriAl.derslikleriCek(bolum);
        boolean cakismaKontroluAktif = cakismaKontrol.isSelected();
        
        SinavPlaniHazirla olusturucu =
            new SinavPlaniHazirla(bolum, dersler, ogrenciler, derslikler,gunBaslangic, gunBitis,haricGunler,  baslangicTarihi,bitisTarihi,cakismaKontroluAktif);

       
        List<Sinav> sinavlar = olusturucu.olustur();

       

        if (sinavlar != null && !sinavlar.isEmpty()) {
            
           
            ExcelOlustur.exportToExcel(sinavlar,bolum,sinavTuru,this);
            OturmaPlani.exportToPdf(sinavlar, ogrenciler, this);
            
        } else {
            JOptionPane.showMessageDialog(this, "Yerleştirilecek sınav bulunamadı.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Hata: " + e.getMessage());
        e.printStackTrace();
    }
    }//GEN-LAST:event_programOlusturBtnActionPerformed

    private void sinavSureAlaniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sinavSureAlaniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sinavSureAlaniActionPerformed

    private void sureGuncelleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sureGuncelleBtnActionPerformed
        String secilenDers = (String) sinavSureDersi.getSelectedItem();
        if (secilenDers == null) {
            JOptionPane.showMessageDialog(this, "Lütfen bir ders seçin!");
            return;
        }

        try {
            int yeniSure = Integer.parseInt(sinavSureAlani.getText());
            try (Connection con = VeritabaniBaglantisi.baglan()) {
                String sql = "UPDATE dersler SET \"sinav_suresi\" = ? WHERE \"ders_adi\" = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, yeniSure);
                ps.setString(2, secilenDers);
                int etkilenen = ps.executeUpdate();

                if (etkilenen > 0)
                    JOptionPane.showMessageDialog(this, "Süre başarıyla güncellendi!");
                else
                    JOptionPane.showMessageDialog(this, "Süre güncellenemedi!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Lütfen geçerli bir sayı girin!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
        }
    
    }//GEN-LAST:event_sureGuncelleBtnActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new SinavProgramiOlustur().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JFormattedTextField baslangicSaatiAlani;
    private com.toedter.calendar.JDateChooser baslangicTarihiAlani;
    private javax.swing.JTextField beklemeSuresiAlani;
    private javax.swing.JFormattedTextField bitisSaatiAlani;
    private com.toedter.calendar.JDateChooser bitisTarihiAlani;
    private javax.swing.JCheckBox cakismaKontrol;
    private javax.swing.JButton cikarilacakEkleBtn;
    private javax.swing.JButton cikarilacakKaldirBtn;
    private javax.swing.JComboBox<String> dersAdi;
    private javax.swing.JButton gunEkleBtn;
    private javax.swing.JButton gunKaldirBtn;
    private javax.swing.JComboBox<String> haricGunlerAlani;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JButton programOlusturBtn;
    private javax.swing.JTextField sinavSureAlani;
    private javax.swing.JComboBox<String> sinavSureDersi;
    private javax.swing.JComboBox<String> sinavTuruAlani;
    private javax.swing.JButton sureGuncelleBtn;
    // End of variables declaration//GEN-END:variables
}
