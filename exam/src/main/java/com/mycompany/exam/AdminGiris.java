package com.mycompany.exam;


public class AdminGiris extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminGiris.class.getName());

  
    public AdminGiris() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToolBar1 = new javax.swing.JToolBar();
        jLabel1 = new javax.swing.JLabel();
        kordinatorEkle = new javax.swing.JButton();
        ogrenciListeYukle = new javax.swing.JButton();
        ogrenciListeGoruntule = new javax.swing.JButton();
        dersListeYukle = new javax.swing.JButton();
        dersListeGoruntule = new javax.swing.JButton();
        sinavProgramiOlustur = new javax.swing.JButton();
        bolumSec = new javax.swing.JComboBox<>();
        derslikGoruntule = new javax.swing.JButton();

        jToolBar1.setRollover(true);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Admin Ekranı");

        kordinatorEkle.setText("Bölüm Koor. Ekle");
        kordinatorEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kordinatorEkleActionPerformed(evt);
            }
        });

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

        bolumSec.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bilgisayar Müh", "Yazılım Müh", "Elektrik Müh", "Elektronik Müh", "İnşaat Müh" }));
        bolumSec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bolumSecActionPerformed(evt);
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
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(ogrenciListeGoruntule, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ogrenciListeYukle, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(bolumSec, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(derslikGoruntule, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(kordinatorEkle, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(dersListeYukle, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(sinavProgramiOlustur, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 162, Short.MAX_VALUE)
                        .addComponent(dersListeGoruntule, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(131, 131, 131))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bolumSec, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kordinatorEkle))
                .addGap(48, 48, 48)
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
                .addContainerGap(76, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ogrenciListeYukleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciListeYukleActionPerformed
        String secilenBolum = bolumSec.getSelectedItem().toString();
        new OgrenciListeYukle(secilenBolum).setVisible(true);
        
    }//GEN-LAST:event_ogrenciListeYukleActionPerformed

    private void kordinatorEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kordinatorEkleActionPerformed
    String secilenBolum = bolumSec.getSelectedItem().toString();
    new KoorEkle(secilenBolum).setVisible(true);
    }//GEN-LAST:event_kordinatorEkleActionPerformed

    private void ogrenciListeGoruntuleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ogrenciListeGoruntuleActionPerformed
        String secilenBolum = bolumSec.getSelectedItem().toString();
        new OgrenciGoruntule(secilenBolum).setVisible(true);
    }//GEN-LAST:event_ogrenciListeGoruntuleActionPerformed

    private void dersListeYukleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersListeYukleActionPerformed
         String secilenBolum = bolumSec.getSelectedItem().toString();
        new DersListesiYukle(secilenBolum).setVisible(true);
    }//GEN-LAST:event_dersListeYukleActionPerformed

    private void dersListeGoruntuleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dersListeGoruntuleActionPerformed
        String secilenBolum=bolumSec.getSelectedItem().toString();
        new DersleriGoruntule(secilenBolum).setVisible(true);
    }//GEN-LAST:event_dersListeGoruntuleActionPerformed

    private void sinavProgramiOlusturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sinavProgramiOlusturActionPerformed
    String secilenBolum = bolumSec.getSelectedItem().toString();
SinavProgramiOlustur ekran = new SinavProgramiOlustur(secilenBolum);
ekran.setVisible(true);

    }//GEN-LAST:event_sinavProgramiOlusturActionPerformed

    private void bolumSecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bolumSecActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bolumSecActionPerformed

    private void derslikGoruntuleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_derslikGoruntuleActionPerformed
         String secilenBolum = bolumSec.getSelectedItem().toString();
        new DerslikGoruntule(secilenBolum).setVisible(true);
    }//GEN-LAST:event_derslikGoruntuleActionPerformed

 
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new AdminGiris().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> bolumSec;
    private javax.swing.JButton dersListeGoruntule;
    private javax.swing.JButton dersListeYukle;
    private javax.swing.JButton derslikGoruntule;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JButton kordinatorEkle;
    private javax.swing.JButton ogrenciListeGoruntule;
    private javax.swing.JButton ogrenciListeYukle;
    private javax.swing.JButton sinavProgramiOlustur;
    // End of variables declaration//GEN-END:variables
}
