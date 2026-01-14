package com.mycompany.exam;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;


public class DerslikAra extends javax.swing.JFrame {

private String bolum;

   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DerslikAra.class.getName());


  public DerslikAra() {
        initComponents();
        setTitle("Derslik Arama Ekranı");
        derslikBilgiTablo.setEnabled(false); // tabloyu sadece okunabilir yap
        
    }

public DerslikAra(String bolum) {
    initComponents();  
    this.bolum = bolum; 
    derslikBilgiTablo.setEnabled(false); // tabloyu sadece okunabilir yap
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DerslikAra().setVisible(true));
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        aramaBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        derslikAdiAlani = new javax.swing.JTextField();
        pnlIzgara = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        derslikBilgiTablo = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        aramaBtn.setText("Ara");
        aramaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aramaBtnActionPerformed(evt);
            }
        });

        jLabel2.setText("Derslik Arama Ekranı");

        jLabel3.setText("Derslik Adı Giriniz :");

        javax.swing.GroupLayout pnlIzgaraLayout = new javax.swing.GroupLayout(pnlIzgara);
        pnlIzgara.setLayout(pnlIzgaraLayout);
        pnlIzgaraLayout.setHorizontalGroup(
            pnlIzgaraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 375, Short.MAX_VALUE)
        );
        pnlIzgaraLayout.setVerticalGroup(
            pnlIzgaraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 230, Short.MAX_VALUE)
        );

        derslikBilgiTablo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Kodu", "Adı", "Kapasite", "En", "Boy", "Sıra Yapısı"
            }
        ));
        jScrollPane1.setViewportView(derslikBilgiTablo);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(derslikAdiAlani, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(aramaBtn)
                .addGap(35, 35, 35))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlIzgara, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(123, 123, 123)
                        .addComponent(jLabel2))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(jLabel2)
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(derslikAdiAlani, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(aramaBtn))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlIzgara, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void aramaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aramaBtnActionPerformed
       String derslikAdi = derslikAdiAlani.getText().trim();
    if (derslikAdi.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Lütfen bir derslik adı girin!");
        return;
    }
    derslikBilgileriniCek(derslikAdi);
    }//GEN-LAST:event_aramaBtnActionPerformed
    
    private void derslikBilgileriniCek(String derslikAdi) {
    try (Connection conn = VeritabaniBaglantisi.baglan()) {
        String sql = "SELECT * FROM derslik WHERE derslik_adi = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, derslikAdi);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int enine = rs.getInt("enine_sira_sayisi");
            int boyuna = rs.getInt("boyuna_sira_sayisi");
            int siraYapisi = rs.getInt("sira_yapisi");
            int kapasite = rs.getInt("kapasite");
            String kod = rs.getString("derslik_kodu");
            
            
            DefaultTableModel model = (DefaultTableModel) derslikBilgiTablo.getModel();
    model.setRowCount(0); // Eski verileri temizle
    model.addRow(new Object[]{kod, derslikAdi, kapasite, enine, boyuna, siraYapisi});

            
            derslikBilgiTablo.setModel(model);
            
            
            pnlIzgara.removeAll(); // Önceki içeriği temizle
            pnlIzgara.setLayout(new GridLayout(boyuna, enine + (enine / siraYapisi) - 1, 5, 5));

            int toplam = enine * boyuna;
            int koltukNo = 1; // Gerçek koltuk numarası
             int oturanSayisi = 0;
            for (int i = 1; i <= boyuna; i++) { // satırlar
    for (int j = 1; j <= enine; j++) { // sütunlar
        // Her sıra yapısı sonrasında bir boşluk ekle
        if ((j - 1) % siraYapisi == 0 && j != 1) {
            JLabel bosluk = new JLabel(); // boş alan
            bosluk.setOpaque(false);
            pnlIzgara.add(bosluk);
        }

        JButton koltuk = new JButton(String.valueOf(koltukNo++));
        koltuk.setEnabled(false);

        int grupIciIndex = (j - 1) % siraYapisi;
        boolean oturacak = false;


                // Oturma mantığı
                if (siraYapisi == 2) {
                    
                    oturacak = (grupIciIndex == 0);
                } else {
                  
                    oturacak = (grupIciIndex % 2 == 0);
                }

                // Renk ata
                if (oturacak) {
                    koltuk.setBackground(Color.GREEN); // Öğrenci oturuyor
                    oturanSayisi++;
                } else {
                    koltuk.setBackground(Color.LIGHT_GRAY); // Boş koltuk
                }

                pnlIzgara.add(koltuk);
            }
            }
            pnlIzgara.revalidate();
            pnlIzgara.repaint();
        } else {
            JOptionPane.showMessageDialog(this, "Derslik bulunamadı!");
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Veritabanı hatası: " + e.getMessage());
    }
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton aramaBtn;
    private javax.swing.JTextField derslikAdiAlani;
    private javax.swing.JTable derslikBilgiTablo;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlIzgara;
    // End of variables declaration//GEN-END:variables
}
