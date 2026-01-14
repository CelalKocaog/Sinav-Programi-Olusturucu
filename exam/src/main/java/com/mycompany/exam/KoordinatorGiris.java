
package com.mycompany.exam;

public class KoordinatorGiris extends javax.swing.JFrame {
    private String bolumAdi;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KoordinatorGiris.class.getName());

    public KoordinatorGiris(String bolumAdi) {
        initComponents();
        this.bolumAdi = bolumAdi;
    bolumBaslikLabel.setText(bolumAdi + " Koordinatörü Ekranı");
    }
    public KoordinatorGiris() {
    initComponents();
    this.bolumAdi = "Bölüm Bilgisi Yok";
    bolumBaslikLabel.setText("Bölüm Koordinatörü Ekranı");
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bolumBaslikLabel = new javax.swing.JLabel();
        ogrenciListeYukle = new javax.swing.JButton();
        ogrenciListeGoruntule = new javax.swing.JButton();
        dersListeYukle = new javax.swing.JButton();
        dersListeGoruntule = new javax.swing.JButton();
        sinavProgramiOlustur = new javax.swing.JButton();
        derslikGoruntule = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        bolumBaslikLabel.setText("Bölüm Koordinatörü Ekranı");

        ogrenciListeYukle.setText("Öğrenci Listesi Yükle");
        ogrenciListeYukle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciListeYukleActionPerformed(evt);
            }
        });

        ogrenciListeGoruntule.setText("Öğrenci Listesi Görüntüle");
        ogrenciListeGoruntule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ogrenciListeGoruntuleActionPerformed(evt);
            }
        });

        dersListeYukle.setText("Ders Listesi Yükle");
        dersListeYukle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersListeYukleActionPerformed(evt);
            }
        });

        dersListeGoruntule.setText("Ders Listesi Görüntüle");
        dersListeGoruntule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dersListeGoruntuleActionPerformed(evt);
            }
        });

        sinavProgramiOlustur.setText("Sınav Programı Oluştur");
        sinavProgramiOlustur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sinavProgramiOlusturActionPerformed(evt);
            }
        });

        derslikGoruntule.setText("Derslik Görüntüle");
        derslikGoruntule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                derslikGoruntuleActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ogrenciListeYukle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ogrenciListeGoruntule, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(derslikGoruntule, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dersListeGoruntule, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dersListeYukle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sinavProgramiOlustur, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
            .addGroup(layout.createSequentialGroup()
                .addGap(133, 133, 133)
                .addComponent(bolumBaslikLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(bolumBaslikLabel)
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ogrenciListeYukle)
                    .addComponent(dersListeYukle))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ogrenciListeGoruntule)
                    .addComponent(dersListeGoruntule))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(derslikGoruntule)
                    .addComponent(sinavProgramiOlustur))
                .addContainerGap(83, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ogrenciListeYukleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciListeYukleActionPerformed
        new OgrenciListeYukle(this.bolumAdi).setVisible(true);
        
    }//GEN-LAST:event_ogrenciListeYukleActionPerformed

    private void ogrenciListeGoruntuleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciListeGoruntuleActionPerformed
       new OgrenciGoruntule(this.bolumAdi).setVisible(true);
    }//GEN-LAST:event_ogrenciListeGoruntuleActionPerformed

    private void dersListeGoruntuleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersListeGoruntuleActionPerformed
        new DersleriGoruntule(this.bolumAdi).setVisible(true);
    }//GEN-LAST:event_dersListeGoruntuleActionPerformed

    private void dersListeYukleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersListeYukleActionPerformed
        new DersListesiYukle(this.bolumAdi).setVisible(true);
    }//GEN-LAST:event_dersListeYukleActionPerformed

    private void sinavProgramiOlusturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sinavProgramiOlusturActionPerformed
        new SinavProgramiOlustur(this.bolumAdi).setVisible(true);
    }//GEN-LAST:event_sinavProgramiOlusturActionPerformed

    private void derslikGoruntuleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_derslikGoruntuleActionPerformed
        new DerslikGoruntule(this.bolumAdi).setVisible(true);
    }//GEN-LAST:event_derslikGoruntuleActionPerformed
                                             

    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(() -> new KoordinatorGiris().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bolumBaslikLabel;
    private javax.swing.JButton dersListeGoruntule;
    private javax.swing.JButton dersListeYukle;
    private javax.swing.JButton derslikGoruntule;
    private javax.swing.JButton ogrenciListeGoruntule;
    private javax.swing.JButton ogrenciListeYukle;
    private javax.swing.JButton sinavProgramiOlustur;
    // End of variables declaration//GEN-END:variables
}
