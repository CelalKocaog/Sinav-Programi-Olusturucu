package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DersAra extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DersAra.class.getName());

    public DersAra() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dersKoduAlani = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        sonucTablosu = new javax.swing.JTable();
        sonucTablosu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Ad-Soyad", "Ders Adı", "Ders Kodu" }
        ));
        dersKoduAra = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        sonucTablosu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Ders Adı", "Öğrenci NO", "Ad-Soyad"
            }
        ));
        jScrollPane1.setViewportView(sonucTablosu);

        dersKoduAra.setText("Ara");
        dersKoduAra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersKoduAraActionPerformed(evt);
            }
        });

        jLabel1.setText("Ders Arama Ekranı");

        jLabel2.setText("Ders Kodu Giriniz :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(dersKoduAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(dersKoduAra)))))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel1)
                        .addGap(37, 37, 37)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(dersKoduAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dersKoduAra)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void dersKoduAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersKoduAraActionPerformed
          String dersKodu = dersKoduAlani.getText().trim();

    if (dersKodu.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Lütfen bir ders kodu girin!");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) sonucTablosu.getModel();
    model.setRowCount(0);

    try (Connection conn = VeritabaniBaglantisi.baglan()) {

        // 🔍 Dersi alan öğrencileri bul ve ders adını getir
        String sql = """
            SELECT d.ders_adi, o.ad_soyad, o.ogr_no
            FROM ogrenci o
            JOIN dersler d ON o.ders_kodu = d.ders_kodu
            WHERE o.ders_kodu = ?
            ORDER BY o.ogr_no
        """;

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dersKodu);
        ResultSet rs = ps.executeQuery();

        boolean found = false;
        while (rs.next()) {
            found = true;
            Object[] row = {
                rs.getString("ders_adi"),
                rs.getString("ogr_no"),
                rs.getString("ad_Soyad")
            };
            model.addRow(row);
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "⚠️ Bu dersi alan öğrenci bulunamadı!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
        e.printStackTrace();
    }
    }//GEN-LAST:event_dersKoduAraActionPerformed

  
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(() -> new DersAra().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField dersKoduAlani;
    private javax.swing.JButton dersKoduAra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable sonucTablosu;
    // End of variables declaration//GEN-END:variables
}
