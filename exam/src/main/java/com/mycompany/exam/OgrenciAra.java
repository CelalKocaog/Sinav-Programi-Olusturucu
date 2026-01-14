package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class OgrenciAra extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OgrenciAra.class.getName());

    public OgrenciAra() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        ogrenciNoAlani = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        sonucTablosu = new javax.swing.JTable();
        sonucTablosu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Ad-Soyad", "Ders Adı", "Ders Kodu" }
        ));
        ogrenciNoAra = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Öğrenci Arama Ekranı");

        jLabel2.setText("Öğrenci No Giriniz :");

        sonucTablosu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Ad-Soyad", "Ders Adı", "Ders Kodu"
            }
        ));
        jScrollPane1.setViewportView(sonucTablosu);

        ogrenciNoAra.setText("Ara");
        ogrenciNoAra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciNoAraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(127, 127, 127)
                .addComponent(jLabel1))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(ogrenciNoAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ogrenciNoAra))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel2))
                    .addComponent(ogrenciNoAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ogrenciNoAra))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ogrenciNoAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciNoAraActionPerformed
        String ogrNo = ogrenciNoAlani.getText().trim();

    if (ogrNo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Lütfen öğrenci numarasını girin!");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) sonucTablosu.getModel();
    model.setRowCount(0); // tabloyu temizle

    try (Connection conn = VeritabaniBaglantisi.baglan()) {
        
        //ogrenci tablosundan gösteriyoruz
        String sql = """
    SELECT o.ad_soyad, d.ders_adi, o.ders_kodu
    FROM ogrenci o
    JOIN dersler d ON o.ders_kodu = d.ders_kodu
    WHERE o.ogr_no = ?
""";


        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, ogrNo);
        ResultSet rs = ps.executeQuery();

        int sayac = 0;
        while (rs.next()) {
            Object[] row = {
                rs.getString("ad_soyad"),
                rs.getString("ders_adi"),
                rs.getString("ders_kodu")
            };
            model.addRow(row);
            sayac++;
        }

        if (sayac == 0) {
            JOptionPane.showMessageDialog(this, "Bu numarayla kayıtlı öğrenci bulunamadı!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
    }//GEN-LAST:event_ogrenciNoAraActionPerformed

   
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(() -> new OgrenciAra().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField ogrenciNoAlani;
    private javax.swing.JButton ogrenciNoAra;
    private javax.swing.JTable sonucTablosu;
    // End of variables declaration//GEN-END:variables
}
