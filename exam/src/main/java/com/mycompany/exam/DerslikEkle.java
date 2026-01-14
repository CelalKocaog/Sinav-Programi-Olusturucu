package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class DerslikEkle extends javax.swing.JFrame {
    private String bolum;
    private DerslikGoruntule parentForm;
    private boolean duzenlemeModu = false;
    private String mevcutKod = null;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DerslikEkle.class.getName());

 
    public DerslikEkle(String bolum, DerslikGoruntule parent) {
        initComponents();
        this.bolum = bolum;
        this.parentForm = parent;
        ekleButon.setText("Ekle");
    }
     public DerslikEkle(String bolum, DerslikGoruntule parent, String kod, String ad, int enine, int boyuna, String yapi) {
        initComponents();
        this.bolum = bolum;
        this.parentForm = parent;
        this.duzenlemeModu = true;
        this.mevcutKod = kod;

        derslikKoduAlani.setText(kod);
        derslikAdiAlani.setText(ad);
        enineSiraAlani.setText(String.valueOf(enine));
        boyunaSiraAlani.setText(String.valueOf(boyuna));
        siraYapisiAlani.setText(yapi);

        ekleButon.setText("Düzenle");
    }
    public DerslikEkle() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        ekleButon = new javax.swing.JButton();
        derslikKoduAlani = new javax.swing.JTextField();
        derslikAdiAlani = new javax.swing.JTextField();
        enineSiraAlani = new javax.swing.JTextField();
        boyunaSiraAlani = new javax.swing.JTextField();
        siraYapisiAlani = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Derslik Ekleme Ekranı");

        ekleButon.setText("Ekle");
        ekleButon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ekleButonActionPerformed(evt);
            }
        });

        jLabel3.setText("Derslik Kodu :");

        jLabel4.setText("Derslik Adı :");

        jLabel6.setText("Enine Sıra Sayısı :");

        jLabel7.setText("Boyuna Sıra Sayısı :");

        jLabel8.setText("Sıra Yapısı :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(derslikKoduAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(derslikAdiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(enineSiraAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(boyunaSiraAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(siraYapisiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(137, 137, 137)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(121, 121, 121)
                        .addComponent(ekleButon)))
                .addContainerGap(91, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(derslikKoduAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(derslikAdiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(enineSiraAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(boyunaSiraAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(siraYapisiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(ekleButon)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ekleButonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ekleButonActionPerformed
       //  Boş alan kontrolü
    if (derslikKoduAlani.getText().trim().isEmpty() ||
        derslikAdiAlani.getText().trim().isEmpty() ||
        enineSiraAlani.getText().trim().isEmpty() ||
        boyunaSiraAlani.getText().trim().isEmpty() ||
        siraYapisiAlani.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this,
            "Lütfen tüm alanları doldurun!\n(Derslik Kodu, Derslik Adı, Kapasite, Enine, Boyuna, Sıra Yapısı)",
            "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Sayısal alan doğrulaması
    double  enine, boyuna,siraYapisi;
    try {
        
        enine = Integer.parseInt(enineSiraAlani.getText().trim());
        boyuna = Integer.parseInt(boyunaSiraAlani.getText().trim());
        siraYapisi = Integer.parseInt(siraYapisiAlani.getText().trim());
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
             "Enine, Boyuna ve Sıra Yapısı değerleri yalnızca sayı olmalıdır!",
            "Geçersiz Giriş", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    //Sayısal değerleri al
     enine = Double.parseDouble(enineSiraAlani.getText().trim());
     boyuna = Double.parseDouble(boyunaSiraAlani.getText().trim());
     siraYapisi = Double.parseDouble(siraYapisiAlani.getText().trim());

    //Sınav düzenine göre kapasite hesapla
    double aktifYapi = Math.ceil(siraYapisi / 2.0);
    int kapasite = (int) Math.round(boyuna * (enine / siraYapisi) * aktifYapi);

        try (Connection conn = VeritabaniBaglantisi.baglan()) {
            String sql;
            if (duzenlemeModu) {
                sql = "UPDATE derslik SET derslik_adi=?,  enine_sira_sayisi=?, boyuna_sira_sayisi=?,kapasite=?, sira_yapisi=? WHERE derslik_kodu=?";
            } else {
                sql = "INSERT INTO derslik (bolum_adi, derslik_kodu, derslik_adi,  enine_sira_sayisi, boyuna_sira_sayisi,kapasite, sira_yapisi) VALUES (?, ?, ?, ?, ?,?,?)";
            }

            PreparedStatement ps = conn.prepareStatement(sql);
            if (duzenlemeModu) {
                ps.setString(1, derslikAdiAlani.getText());
                ps.setInt(2, Integer.parseInt(enineSiraAlani.getText()));
                ps.setInt(3, Integer.parseInt(boyunaSiraAlani.getText()));
                ps.setInt(4, kapasite);
                ps.setString(5, siraYapisiAlani.getText());
                ps.setString(6, mevcutKod);
            } else {
                ps.setString(1, bolum);
                ps.setString(2, derslikKoduAlani.getText());
                ps.setString(3, derslikAdiAlani.getText());
                ps.setInt(4, Integer.parseInt(enineSiraAlani.getText()));
                ps.setInt(5, Integer.parseInt(boyunaSiraAlani.getText()));
                ps.setInt(6,kapasite);
                ps.setString(7, siraYapisiAlani.getText());
            }

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Derslik başarıyla " + (duzenlemeModu ? "güncellendi" : "eklendi") + "!");
            parentForm.derslikleriGetir(bolum);
            this.dispose();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
        }
    
    }//GEN-LAST:event_ekleButonActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new DerslikEkle().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField boyunaSiraAlani;
    private javax.swing.JTextField derslikAdiAlani;
    private javax.swing.JTextField derslikKoduAlani;
    private javax.swing.JButton ekleButon;
    private javax.swing.JTextField enineSiraAlani;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField siraYapisiAlani;
    // End of variables declaration//GEN-END:variables
}
