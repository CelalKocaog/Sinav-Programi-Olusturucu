package com.mycompany.exam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;


public class OgrenciEkle extends javax.swing.JFrame {
    
    private String bolum;
    private boolean duzenlemeModu = false;
    private String duzenlenecekOgrNo;
    private OgrenciGoruntule parentForm;
    private String eskiDersKodu;

    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(OgrenciEkle.class.getName());

    public OgrenciEkle() {
        initComponents();
    }
    // Ekleme için (boş form)
public OgrenciEkle(String bolum, OgrenciGoruntule parent) {
    initComponents();
    this.bolum = bolum;
    this.parentForm = parent;
    kaydetBtn.setText("Ekle");
}


//  DÜZENLEME için constructor
public OgrenciEkle(String bolum, OgrenciGoruntule parent, 
                   String ogrNo, String adSoyad, String sinif, String dersKodu) {
    initComponents();
    this.bolum = bolum;
    this.parentForm = parent;
    this.duzenlemeModu = true; // düzenleme modunu aktif ediyoruz
    this.duzenlenecekOgrNo = ogrNo;
    this.eskiDersKodu = dersKodu;

    ogrenciNoAlani.setText(ogrNo);
    adSoyadAlani.setText(adSoyad);
    sinifAlani.setText(sinif);
    dersKoduAlani.setText(dersKodu);
    kaydetBtn.setText("Düzenle");
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ogrenciNoAlani = new javax.swing.JTextField();
        sinifAlani = new javax.swing.JTextField();
        adSoyadAlani = new javax.swing.JTextField();
        dersKoduAlani = new javax.swing.JTextField();
        kaydetBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        kaydetBtn.setText("Ekle");
        kaydetBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kaydetBtnActionPerformed(evt);
            }
        });

        jLabel1.setText("Öğrenci Ekleme Ekranı");

        jLabel2.setText("Sınıf :");

        jLabel3.setText("Ad-Soyad :");

        jLabel4.setText("Öğrenci NO :");

        jLabel5.setText("Ders Kodu :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(128, 128, 128)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(kaydetBtn)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(dersKoduAlani, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE)
                            .addComponent(ogrenciNoAlani)
                            .addComponent(adSoyadAlani, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sinifAlani, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(64, 64, 64))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel1)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(ogrenciNoAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(adSoyadAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(sinifAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(dersKoduAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(kaydetBtn)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kaydetBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kaydetBtnActionPerformed
      String ogrNo = ogrenciNoAlani.getText();
    String adSoyad = adSoyadAlani.getText();
    String sinif = sinifAlani.getText();
    String dersKodu = dersKoduAlani.getText();
     String ogrNoYeni = ogrenciNoAlani.getText();
    String adSoyadYeni = adSoyadAlani.getText();
    String sinifYeni = sinifAlani.getText();
    String dersKoduYeni = dersKoduAlani.getText();

    try (Connection conn = VeritabaniBaglantisi.baglan()) {

        if (duzenlemeModu) {
            // DÜZENLEME KISMI
            // Ortak bilgiler tüm derslerde değişsin
        String sqlGenel = "UPDATE ogrenci SET ogr_no=?, ad_soyad=?, sinif=? WHERE ogr_no=?";
        PreparedStatement psGenel = conn.prepareStatement(sqlGenel);
        psGenel.setString(1, ogrNoYeni);
        psGenel.setString(2, adSoyadYeni);
        psGenel.setString(3, sinifYeni);
        psGenel.setString(4, duzenlenecekOgrNo);
        psGenel.executeUpdate();

        // Ders kodu sadece o derste değişsin
        String sqlDers = "UPDATE ogrenci SET ders_kodu=? WHERE ogr_no=? AND ders_kodu=?";
        PreparedStatement psDers = conn.prepareStatement(sqlDers);
        psDers.setString(1, dersKoduYeni);
        psDers.setString(2, ogrNoYeni);
        psDers.setString(3, eskiDersKodu);
        psDers.executeUpdate();
            JOptionPane.showMessageDialog(this, "Öğrenci bilgileri güncellendi!");

        } else {
   // Öğrenci numarasına göre kontrol
    String checkSql = "SELECT ad_soyad FROM ogrenci WHERE ogr_no = ?";
    PreparedStatement checkPs = conn.prepareStatement(checkSql);
    checkPs.setString(1, ogrNo);
    ResultSet rs = checkPs.executeQuery();

    boolean ayniIsimleKayitVar = false;

    // Aynı numarada kayıt varsa kontrol et
    while (rs.next()) {
        String mevcutAd = rs.getString("ad_soyad");
        if (!mevcutAd.equalsIgnoreCase(adSoyad)) {
            JOptionPane.showMessageDialog(this,
                "Bu öğrenci numarası zaten farklı bir isimle kayıtlı!\nKayıt yapılamaz.",
                "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        } else {
            ayniIsimleKayitVar = true;
        }
    }

    // Aynı öğrenci aynı derse kayıtlı
    String duplicateSql = "SELECT * FROM ogrenci WHERE ogr_no = ? AND ad_soyad = ? AND ders_kodu = ?";
    PreparedStatement dupPs = conn.prepareStatement(duplicateSql);
    dupPs.setString(1, ogrNo);
    dupPs.setString(2, adSoyad);
    dupPs.setString(3, dersKodu);
    ResultSet rsDup = dupPs.executeQuery();

    if (rsDup.next()) {
        JOptionPane.showMessageDialog(this,
            "Bu öğrenci bu derse zaten kayıtlı!",
            "Uyarı", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Buraya geldiyse ekleme yapılabilir
    String sql = "INSERT INTO ogrenci (ogr_no, ad_soyad, sinif, ders_kodu, bolum) VALUES (?, ?, ?, ?, ?)";
    PreparedStatement ps = conn.prepareStatement(sql);
    ps.setString(1, ogrNo);
    ps.setString(2, adSoyad);
    ps.setString(3, sinif);
    ps.setString(4, dersKodu);
    ps.setString(5, bolum);
    ps.executeUpdate();

    JOptionPane.showMessageDialog(this, "Öğrenci başarıyla eklendi!");
    parentForm.ogrencileriGetir(bolum);
    this.dispose(); }

        // tabloyu güncelle
if (parentForm != null) {
    if (bolum == null || bolum.isEmpty()) {
        parentForm.ogrencileriGetir(null); // adminse tüm öğrenciler
    } else {
        parentForm.ogrencileriGetir(bolum); // koordinatörse kendi bölümü
    }
}
      

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
}
    }//GEN-LAST:event_kaydetBtnActionPerformed

    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new OgrenciEkle().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField adSoyadAlani;
    private javax.swing.JTextField dersKoduAlani;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JButton kaydetBtn;
    private javax.swing.JTextField ogrenciNoAlani;
    private javax.swing.JTextField sinifAlani;
    // End of variables declaration//GEN-END:variables
}
