package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DerslikGoruntule extends javax.swing.JFrame {
    private String bolum;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DerslikGoruntule.class.getName());

  
    public DerslikGoruntule(){
        initComponents(); 
    }
    public DerslikGoruntule(String bolum) {
    initComponents();
    this.bolum = bolum;
    derslikleriGetir(bolum); 
}

    public void derslikleriGetir(String bolum) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);

    try (Connection conn = VeritabaniBaglantisi.baglan()) {
        String sql = "SELECT derslik_kodu, derslik_adi, kapasite, enine_sira_sayisi, boyuna_sira_sayisi, sira_yapisi FROM derslik WHERE bolum_adi = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, bolum);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("derslik_kodu"),
                rs.getString("derslik_adi"),
                rs.getInt("kapasite"),
                rs.getInt("enine_sira_sayisi"),
                rs.getInt("boyuna_sira_sayisi"),
                rs.getString("sira_yapisi")
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
}


   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        derslikEkle = new javax.swing.JButton();
        derslikDüzenle = new javax.swing.JButton();
        derslikSil = new javax.swing.JButton();
        derslikAra = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Derslik Kodu", "Derslik Adı", "Oturabilen", "En", "Boy", "Sıra Yapısı"
            }
        ));
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable1.setColumnSelectionAllowed(true);
        jScrollPane1.setViewportView(jTable1);
        jTable1.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        derslikEkle.setText("Ekle");
        derslikEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                derslikEkleActionPerformed(evt);
            }
        });

        derslikDüzenle.setText("Düzenle");
        derslikDüzenle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                derslikDüzenleActionPerformed(evt);
            }
        });

        derslikSil.setText("Sil");
        derslikSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                derslikSilActionPerformed(evt);
            }
        });

        derslikAra.setText("Arama");
        derslikAra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                derslikAraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(derslikEkle)
                .addGap(18, 18, 18)
                .addComponent(derslikDüzenle)
                .addGap(18, 18, 18)
                .addComponent(derslikSil)
                .addGap(18, 18, 18)
                .addComponent(derslikAra)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 18, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 289, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(derslikEkle)
                    .addComponent(derslikDüzenle)
                    .addComponent(derslikSil)
                    .addComponent(derslikAra))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void derslikDüzenleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_derslikDüzenleActionPerformed
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen düzenlemek için bir derslik seçin.");
        return;
    }

    // Tablo sütunlarından değerleri al
    String kod = jTable1.getValueAt(selectedRow, 0).toString();
    String ad = jTable1.getValueAt(selectedRow, 1).toString();
    int kapasite = Integer.parseInt(jTable1.getValueAt(selectedRow, 2).toString());
    int enine = Integer.parseInt(jTable1.getValueAt(selectedRow, 3).toString());
    int boyuna = Integer.parseInt(jTable1.getValueAt(selectedRow, 4).toString());
    String siraYapisi = jTable1.getValueAt(selectedRow, 5).toString();

    // Düzenleme ekranını aç 
    DerslikEkle derslikEkle = new DerslikEkle(bolum, this, kod, ad, enine, boyuna, siraYapisi);
    derslikEkle.setVisible(true);
    }//GEN-LAST:event_derslikDüzenleActionPerformed

    private void derslikEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_derslikEkleActionPerformed
     DerslikEkle derslikEkle = new DerslikEkle(bolum, this);
    derslikEkle.setVisible(true);
    }//GEN-LAST:event_derslikEkleActionPerformed

    private void derslikSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_derslikSilActionPerformed
        int selectedRow = jTable1.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Lütfen silmek için bir derslik seçin.");
        return;
    }

    String kod = jTable1.getValueAt(selectedRow, 0).toString();
    int confirm = JOptionPane.showConfirmDialog(this, "Bu dersliği silmek istediğinize emin misiniz?", "Onay", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    try (Connection conn = VeritabaniBaglantisi.baglan()) {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM derslik WHERE derslik_kodu=?");
        ps.setString(1, kod);
        ps.executeUpdate();
        derslikleriGetir(bolum);
        JOptionPane.showMessageDialog(this, "Derslik silindi.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
    }//GEN-LAST:event_derslikSilActionPerformed

    private void derslikAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_derslikAraActionPerformed
       DerslikAra derslikAra = new DerslikAra(bolum); 
    derslikAra.setVisible(true);
    }//GEN-LAST:event_derslikAraActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new DerslikGoruntule().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton derslikAra;
    private javax.swing.JButton derslikDüzenle;
    private javax.swing.JButton derslikEkle;
    private javax.swing.JButton derslikSil;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
