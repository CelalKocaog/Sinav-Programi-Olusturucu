package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class OgrenciGoruntule extends javax.swing.JFrame {
        private String bolum;
       

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OgrenciGoruntule.class.getName());

    public OgrenciGoruntule() {
        initComponents();
    }
    public OgrenciGoruntule(String bolum) {
    initComponents();
    this.bolum = bolum;
    ogrencileriGetir(bolum); // tabloyu başlat
}
    public void ogrencileriGetir(String bolum) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // eski satırları temizle

    String sql;
    boolean filtreli = true;

    if (bolum == null || bolum.equalsIgnoreCase("Tümü") || bolum.isEmpty()) {
        sql = "SELECT ogr_no, ad_soyad, sinif, ders_kodu, bolum FROM ogrenci ORDER BY ogr_no";
        filtreli = false;
    } else {
        sql = "SELECT ogr_no, ad_soyad, sinif, ders_kodu, bolum FROM ogrenci WHERE bolum = ?";
    }

    try (Connection conn = VeritabaniBaglantisi.baglan();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        if (filtreli) {
            ps.setString(1, bolum);
        }

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Object[] row = {
                rs.getString("ogr_no"),
                rs.getString("ad_soyad"),
                rs.getString("sinif"),
                rs.getString("ders_kodu"),
            };
            model.addRow(row);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + ex.getMessage());
    }
}



    public javax.swing.JTable getOgrenciTablosu() {
    return jTable1;
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        ogrenciEkle = new javax.swing.JButton();
        ogrenciDuzenle = new javax.swing.JButton();
        ogrenciSil = new javax.swing.JButton();
        ogrenciAra = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Öğrenci NO", "Ad-Soyad", "Sınıf", "Ders Kodu"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        ogrenciEkle.setText("Ekle");
        ogrenciEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciEkleActionPerformed(evt);
            }
        });

        ogrenciDuzenle.setText("Düzenle");
        ogrenciDuzenle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciDuzenleActionPerformed(evt);
            }
        });

        ogrenciSil.setText("Sil");
        ogrenciSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciSilActionPerformed(evt);
            }
        });

        ogrenciAra.setText("Arama");
        ogrenciAra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciAraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(ogrenciEkle)
                .addGap(18, 18, 18)
                .addComponent(ogrenciDuzenle)
                .addGap(18, 18, 18)
                .addComponent(ogrenciSil)
                .addGap(18, 18, 18)
                .addComponent(ogrenciAra))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ogrenciEkle)
                    .addComponent(ogrenciDuzenle)
                    .addComponent(ogrenciSil)
                    .addComponent(ogrenciAra)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ogrenciEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciEkleActionPerformed
    new OgrenciEkle(this.bolum,this).setVisible(true);    }//GEN-LAST:event_ogrenciEkleActionPerformed

    private void ogrenciDuzenleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciDuzenleActionPerformed
        int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen düzenlemek istediğiniz öğrenciyi seçin.");
        return;
    }

    // Tablo modelinden seçili satır bilgilerini al
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    String ogrNo = model.getValueAt(selectedRow, 0).toString();
    String adSoyad = model.getValueAt(selectedRow, 1).toString();
    String sinif = model.getValueAt(selectedRow, 2).toString();
    String dersKodu = model.getValueAt(selectedRow, 3).toString();

    // Yeni formu aç
    OgrenciEkle duzenleForm = new OgrenciEkle(bolum, this, ogrNo, adSoyad, sinif, dersKodu);
    duzenleForm.setVisible(true);
    }//GEN-LAST:event_ogrenciDuzenleActionPerformed

    private void ogrenciSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciSilActionPerformed
int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen silinecek öğrenciyi seçin!");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

    String ogrNo = model.getValueAt(selectedRow, 0).toString();
    String adSoyad = model.getValueAt(selectedRow, 1).toString();

    // Kullanıcıya emin misin sorusu
    int onay = JOptionPane.showConfirmDialog(
            this,
            adSoyad + " adlı öğrenciyi silmek istediğinize emin misiniz?",
            "Onay",
            JOptionPane.YES_NO_OPTION
    );

    if (onay == JOptionPane.YES_OPTION) {
        try (Connection conn = VeritabaniBaglantisi.baglan()) {
            String sql = "DELETE FROM ogrenci WHERE ogr_no = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, ogrNo);
            int sonuc = ps.executeUpdate();

            if (sonuc > 0) {
                JOptionPane.showMessageDialog(this, "Öğrenci başarıyla silindi!");
                model.removeRow(selectedRow); // 🔥 tablodan da kaldır
            } else {
                JOptionPane.showMessageDialog(this, "Silme işlemi başarısız oldu!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
        }
        }    }//GEN-LAST:event_ogrenciSilActionPerformed

    private void ogrenciAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciAraActionPerformed
       new OgrenciAra().setVisible(true);
    }//GEN-LAST:event_ogrenciAraActionPerformed

    
    public static void main(String args[]) {
    
        java.awt.EventQueue.invokeLater(() -> new OgrenciGoruntule().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton ogrenciAra;
    private javax.swing.JButton ogrenciDuzenle;
    private javax.swing.JButton ogrenciEkle;
    private javax.swing.JButton ogrenciSil;
    // End of variables declaration//GEN-END:variables

}