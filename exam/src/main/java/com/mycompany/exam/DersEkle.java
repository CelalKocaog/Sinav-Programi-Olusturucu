package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class DersEkle extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DersEkle.class.getName());

    
    private String bolum;
    private DersleriGoruntule parentForm;
    
    private boolean duzenlemeModu = false;
    private String duzenlenecekDersKodu;
    

    
    public DersEkle(String bolum, DersleriGoruntule parent) {
    initComponents();
    this.bolum = bolum;
    this.parentForm = parent;
    this.duzenlemeModu = false;
    kaydetBtn.setText("Ekle");
}   
    public DersEkle(String bolum, DersleriGoruntule parent, boolean duzenlemeModu,
                String dersKodu, String dersAdi, String ogretimElemani, String sinif) {
    initComponents();
    this.bolum = bolum;
    this.parentForm = parent;
    this.duzenlemeModu = duzenlemeModu;
    this.duzenlenecekDersKodu = dersKodu;

    dersKoduAlani.setText(dersKodu);
    dersAdiAlani.setText(dersAdi);
    ogretimElemaniAlani.setText(ogretimElemani);
    sinifAlani.setText(sinif);

    dersKoduAlani.setEnabled(false); // düzenleme modunda ders kodu değişmesin
    kaydetBtn.setText("Düzenle");
}


    public DersEkle() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ogretimElemaniAlani = new javax.swing.JTextField();
        kaydetBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        dersKoduAlani = new javax.swing.JTextField();
        sinifAlani = new javax.swing.JTextField();
        dersAdiAlani = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        kaydetBtn.setText("Ekle");
        kaydetBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kaydetBtnActionPerformed(evt);
            }
        });

        jLabel1.setText("Ders Ekleme Ekranı");

        jLabel2.setText("Sınıf :");

        jLabel3.setText("Ders Adı :");

        jLabel4.setText("Ders Kodu :");

        jLabel5.setText("Öğretim Elemanı :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addComponent(kaydetBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(dersAdiAlani, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                                .addComponent(sinifAlani, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(ogretimElemaniAlani, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(dersKoduAlani)))))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(dersKoduAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(dersAdiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(ogretimElemaniAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sinifAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(36, 36, 36)
                .addComponent(kaydetBtn)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kaydetBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kaydetBtnActionPerformed
    String dersKodu = dersKoduAlani.getText().trim();
    String dersAdi = dersAdiAlani.getText().trim();
    String ogretimElemani = ogretimElemaniAlani.getText().trim();
    String sinif = sinifAlani.getText().trim();

    if (dersKodu.isEmpty() || dersAdi.isEmpty() || ogretimElemani.isEmpty() || sinif.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun!");
        return;
    }

    try (Connection conn = VeritabaniBaglantisi.baglan()) {
        if (duzenlemeModu) {
           
            String sql = """
                UPDATE dersler
                SET ders_adi = ?, ogretim_elemani = ?, sinif = ?
                WHERE ders_kodu = ? AND bolum = ?
            """;
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, dersAdi);
            ps.setString(2, ogretimElemani);
            ps.setString(3, sinif);
            ps.setString(4, duzenlenecekDersKodu);
            ps.setString(5, bolum);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Ders başarıyla güncellendi!");

        } else {
            
            String sql = """
                INSERT INTO dersler (ders_kodu, ders_adi, ogretim_elemani, bolum, sinif)
                VALUES (?, ?, ?, ?, ?)
            """;
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, dersKodu);
            ps.setString(2, dersAdi);
            ps.setString(3, ogretimElemani);
            ps.setString(4, bolum);
            ps.setString(5, sinif);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Yeni ders başarıyla eklendi!");
        }

        parentForm.dersleriGetir(bolum); // tabloyu yenile
        this.dispose();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
    }//GEN-LAST:event_kaydetBtnActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new DersEkle().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField dersAdiAlani;
    private javax.swing.JTextField dersKoduAlani;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JButton kaydetBtn;
    private javax.swing.JTextField ogretimElemaniAlani;
    private javax.swing.JTextField sinifAlani;
    // End of variables declaration//GEN-END:variables
}
