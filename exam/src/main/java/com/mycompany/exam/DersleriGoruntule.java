package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DersleriGoruntule extends javax.swing.JFrame {
    private String bolum;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DersleriGoruntule.class.getName());

    
    public DersleriGoruntule() {
        initComponents();
    }
    public DersleriGoruntule(String bolum) {
    initComponents();
    this.bolum = bolum;
    dersleriGetir(bolum); 
}
    public void dersleriGetir(String bolum) {
    DefaultTableModel model = (DefaultTableModel) dersTablo.getModel();
    model.setRowCount(0);

    String sql = "SELECT ders_kodu, ders_adi, ogretim_elemani, bolum, sinif FROM dersler WHERE bolum = ?";

    try (Connection conn = VeritabaniBaglantisi.baglan();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, bolum); // sadece o bölümün derslerini getir
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Object[] row = {
                rs.getString("ders_kodu"),
                rs.getString("ders_adi"),
                rs.getString("ogretim_elemani"),
                rs.getString("sinif")
            };
            model.addRow(row);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
}



   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        dersTablo = new javax.swing.JTable();
        dersEkle = new javax.swing.JButton();
        dersDuzenle = new javax.swing.JButton();
        dersSil = new javax.swing.JButton();
        dersAra = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        dersTablo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Ders Kodu", "Ders Adı", "Öğretim Elemanı", "Sınıf"
            }
        ));
        jScrollPane1.setViewportView(dersTablo);

        dersEkle.setText("Ekle");
        dersEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersEkleActionPerformed(evt);
            }
        });

        dersDuzenle.setText("Düzenle");
        dersDuzenle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersDuzenleActionPerformed(evt);
            }
        });

        dersSil.setText("Sil");
        dersSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersSilActionPerformed(evt);
            }
        });

        dersAra.setText("Arama");
        dersAra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersAraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(dersEkle)
                .addGap(18, 18, 18)
                .addComponent(dersDuzenle)
                .addGap(18, 18, 18)
                .addComponent(dersSil)
                .addGap(18, 18, 18)
                .addComponent(dersAra)
                .addContainerGap(36, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dersEkle)
                    .addComponent(dersDuzenle)
                    .addComponent(dersSil)
                    .addComponent(dersAra))
                .addGap(0, 8, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void dersEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersEkleActionPerformed
    DersEkle dersEkleForm = new DersEkle(this.bolum, this);
    dersEkleForm.setVisible(true);
    }//GEN-LAST:event_dersEkleActionPerformed

    private void dersDuzenleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersDuzenleActionPerformed
        int selectedRow = dersTablo.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen düzenlenecek dersi seçin!");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) dersTablo.getModel();

    String dersKodu = model.getValueAt(selectedRow, 0).toString();
    String dersAdi = model.getValueAt(selectedRow, 1).toString();
    String ogretimElemani = model.getValueAt(selectedRow, 2).toString();
    String sinif = model.getValueAt(selectedRow, 3).toString();

   
    String bolum = this.bolum;

    // DersEkle formunu düzenleme modunda aç
    DersEkle duzenleForm = new DersEkle(bolum, this, true, dersKodu, dersAdi, ogretimElemani, sinif);
    duzenleForm.setVisible(true);
    }//GEN-LAST:event_dersDuzenleActionPerformed

    private void dersSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersSilActionPerformed
        int selectedRow = dersTablo.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen silinecek dersi seçin!");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) dersTablo.getModel();
    String dersKodu = model.getValueAt(selectedRow, 0).toString();  
    String bolum = this.bolum;

    int confirm = JOptionPane.showConfirmDialog(this,
        dersKodu + " kodlu dersi silmek istediğinize emin misiniz?",
        "Ders Silme Onayı", JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try (Connection conn = VeritabaniBaglantisi.baglan()) {
        String sql = "DELETE FROM dersler WHERE ders_kodu = ? AND bolum = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dersKodu);
        ps.setString(2, bolum);
        ps.executeUpdate();

        JOptionPane.showMessageDialog(this, "Ders başarıyla silindi!");
        dersleriGetir(bolum); // tabloyu yenile

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
    }//GEN-LAST:event_dersSilActionPerformed

    private void dersAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersAraActionPerformed
       new DersAra().setVisible(true);
    }//GEN-LAST:event_dersAraActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new DersleriGoruntule().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dersAra;
    private javax.swing.JButton dersDuzenle;
    private javax.swing.JButton dersEkle;
    private javax.swing.JButton dersSil;
    private javax.swing.JTable dersTablo;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
