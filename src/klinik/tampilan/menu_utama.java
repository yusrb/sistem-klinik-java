/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package klinik.tampilan;

import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 *
 * @author yusrb
 */
public class menu_utama extends javax.swing.JFrame {
    
    int waktumulai = 0;
    int detik, menit, jam, hari, tanggal, bulan, tahun;
    private String role;
    private String kdPetugas;
    
    public menu_utama(String role, String kdPetugas) {
        initComponents();
        this.role = role;
        this.kdPetugas = kdPetugas;
        setButtonVisibility();
        
        java.net.URL imageUrl = getClass().getResource("/klinik/gambar/akun.png");
        if (imageUrl != null) {
        javax.swing.ImageIcon originalIcon = new javax.swing.ImageIcon(imageUrl);
        java.awt.Image img = originalIcon.getImage();

        java.awt.Image resizedImage = img.getScaledInstance(20, 20, java.awt.Image.SCALE_SMOOTH);
        profil.setIcon(new javax.swing.ImageIcon(resizedImage));
        }
       new Thread(){
           @Override
           public void run(){              
               GregorianCalendar date = new GregorianCalendar();
               String namabulan[] = {"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"};
               String[] hari_hari = new String[] { "Minggu", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };
               hari = date.get(Calendar.DAY_OF_WEEK) - 1;
               tanggal = date.get(Calendar.DAY_OF_MONTH);
               bulan = date.get(Calendar.MONTH);
               tahun = date.get(Calendar.YEAR);
               txtDate.setText(hari_hari[hari] +", "+tanggal + " " + namabulan[bulan]+ " " + tahun);
               System.out.println("Tanggal sekarang: "+hari+" "+namabulan[bulan]+" "+tahun);
               while(waktumulai == 0){
                   Calendar kalender = new GregorianCalendar();
                   int jam = kalender.get(Calendar.HOUR);
                   int menit = kalender.get(Calendar.MINUTE);
                   int detik = kalender.get(Calendar.SECOND);
                   int AM_PM = kalender.get(Calendar.AM_PM);
                   String siang_malam ="";
                   if(AM_PM == 1){
                       siang_malam="PM"; 
                   }else{
                       siang_malam = "AM";   
                   }
                   String waktu = jam + ":" + menit + ":" + detik + " " + siang_malam;
                   txtJam.setText(waktu);               
                }  
           }
       }.start();
        setExtendedState(menu_utama.MAXIMIZED_BOTH);
    }
    
    private void setButtonVisibility() {
        if (role.equalsIgnoreCase("admin")) {
            btnDokter.setVisible(true);
            btnObat.setVisible(true);
            btnTindakan.setVisible(true);
            btnPasien.setVisible(true);
            btnKunjungan.setVisible(false);
            btnMedis.setVisible(false);
            btnUser.setVisible(true);
            txtTransaksi.setVisible(false);
        } else if (role.equalsIgnoreCase("resepsionis")) {
            btnDokter.setVisible(false);
            btnObat.setVisible(false);
            btnTindakan.setVisible(false);
            btnPasien.setVisible(true);
            btnKunjungan.setVisible(true);
            btnMedis.setVisible(false);
            btnUser.setVisible(false);
            txtMaster.setVisible(true);
            txtMaster.setText("Data Pasien");
        } else if (role.equalsIgnoreCase("manager")) {
            btnDokter.setVisible(true);
            btnObat.setVisible(true);
            btnTindakan.setVisible(true);
            btnPasien.setVisible(true);
            btnKunjungan.setVisible(true);
            btnMedis.setVisible(true);
            txtTransaksi.setVisible(true);
            btnUser.setVisible(true);
            txtMaster.setVisible(true);
            txtMaster.setText("Semua Data");
        } else if (role.equalsIgnoreCase("dokter")) {
            btnDokter.setVisible(false);
            btnObat.setVisible(false);
            btnTindakan.setVisible(false);
            btnPasien.setVisible(false);
            btnKunjungan.setVisible(false);
            btnMedis.setVisible(true);
            txtTransaksi.setVisible(true);
            btnUser.setVisible(false);
            txtMaster.setVisible(false);
            txtMaster.setText("Data Pasien");
        } else {
            btnDokter.setVisible(false);
            btnObat.setVisible(false);
            btnTindakan.setVisible(false);
            btnPasien.setVisible(false);
            btnKunjungan.setVisible(false);
            btnMedis.setVisible(false);
            txtTransaksi.setVisible(false);
            txtMaster.setVisible(false);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        desktop = new javax.swing.JDesktopPane();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnDokter = new javax.swing.JButton();
        btnPasien = new javax.swing.JButton();
        btnKunjungan = new javax.swing.JButton();
        btnTindakan = new javax.swing.JButton();
        btnObat = new javax.swing.JButton();
        btnMedis = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtMaster = new javax.swing.JLabel();
        txtTransaksi = new javax.swing.JLabel();
        btnKeluar = new javax.swing.JButton();
        txtDate = new javax.swing.JLabel();
        txtJam = new javax.swing.JLabel();
        btnUser = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        profil = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard");

        desktop.setBackground(new java.awt.Color(255, 255, 255));
        desktop.setAutoscrolls(true);
        desktop.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabel2.setBackground(new java.awt.Color(51, 51, 51));
        jLabel2.setFont(new java.awt.Font("Agency FB", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("<html>Selamat Datang <br>di Sistem Informasi <br> Klinik</html>");

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        desktop.setLayer(jLabel2, javax.swing.JLayeredPane.DEFAULT_LAYER);
        desktop.setLayer(jLabel4, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout desktopLayout = new javax.swing.GroupLayout(desktop);
        desktop.setLayout(desktopLayout);
        desktopLayout.setHorizontalGroup(
            desktopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 725, Short.MAX_VALUE)
            .addGroup(desktopLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        desktopLayout.setVerticalGroup(
            desktopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(desktopLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 718, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(0, 0, 0))
        );

        jPanel1.setBackground(new java.awt.Color(167, 199, 231));

        btnDokter.setBackground(new java.awt.Color(143, 179, 217));
        btnDokter.setForeground(new java.awt.Color(255, 255, 255));
        btnDokter.setText("Dokter");
        btnDokter.setBorderPainted(false);
        btnDokter.setMaximumSize(new java.awt.Dimension(129, 41));
        btnDokter.setMinimumSize(new java.awt.Dimension(129, 41));
        btnDokter.setPreferredSize(new java.awt.Dimension(129, 41));
        btnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDokterActionPerformed(evt);
            }
        });

        btnPasien.setBackground(new java.awt.Color(143, 179, 217));
        btnPasien.setForeground(new java.awt.Color(255, 255, 255));
        btnPasien.setText("Pasien");
        btnPasien.setBorderPainted(false);
        btnPasien.setMaximumSize(new java.awt.Dimension(129, 41));
        btnPasien.setMinimumSize(new java.awt.Dimension(129, 41));
        btnPasien.setPreferredSize(new java.awt.Dimension(129, 41));
        btnPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPasienActionPerformed(evt);
            }
        });

        btnKunjungan.setBackground(new java.awt.Color(143, 179, 217));
        btnKunjungan.setForeground(new java.awt.Color(255, 255, 255));
        btnKunjungan.setText("Kunjungan Pasien");
        btnKunjungan.setBorderPainted(false);
        btnKunjungan.setMaximumSize(new java.awt.Dimension(129, 41));
        btnKunjungan.setMinimumSize(new java.awt.Dimension(129, 41));
        btnKunjungan.setPreferredSize(new java.awt.Dimension(129, 41));
        btnKunjungan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKunjunganActionPerformed(evt);
            }
        });

        btnTindakan.setBackground(new java.awt.Color(143, 179, 217));
        btnTindakan.setForeground(new java.awt.Color(255, 255, 255));
        btnTindakan.setText("Tindakan");
        btnTindakan.setBorderPainted(false);
        btnTindakan.setMaximumSize(new java.awt.Dimension(129, 41));
        btnTindakan.setMinimumSize(new java.awt.Dimension(129, 41));
        btnTindakan.setPreferredSize(new java.awt.Dimension(129, 41));
        btnTindakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTindakanActionPerformed(evt);
            }
        });

        btnObat.setBackground(new java.awt.Color(143, 179, 217));
        btnObat.setForeground(new java.awt.Color(255, 255, 255));
        btnObat.setText("Obat");
        btnObat.setBorderPainted(false);
        btnObat.setMaximumSize(new java.awt.Dimension(129, 41));
        btnObat.setMinimumSize(new java.awt.Dimension(129, 41));
        btnObat.setPreferredSize(new java.awt.Dimension(129, 41));
        btnObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObatActionPerformed(evt);
            }
        });

        btnMedis.setBackground(new java.awt.Color(143, 179, 217));
        btnMedis.setForeground(new java.awt.Color(255, 255, 255));
        btnMedis.setText("Rekam Medis ");
        btnMedis.setBorderPainted(false);
        btnMedis.setMaximumSize(new java.awt.Dimension(129, 41));
        btnMedis.setMinimumSize(new java.awt.Dimension(129, 41));
        btnMedis.setPreferredSize(new java.awt.Dimension(129, 41));
        btnMedis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMedisActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Lucida Grande", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Menu");

        txtMaster.setFont(new java.awt.Font("Lucida Grande", 1, 18)); // NOI18N
        txtMaster.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMaster.setText("Master");

        txtTransaksi.setFont(new java.awt.Font("Lucida Grande", 1, 18)); // NOI18N
        txtTransaksi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtTransaksi.setText("Transaksi");

        btnKeluar.setBackground(new java.awt.Color(143, 179, 217));
        btnKeluar.setForeground(new java.awt.Color(255, 255, 255));
        btnKeluar.setText("Keluar");
        btnKeluar.setBorderPainted(false);
        btnKeluar.setMaximumSize(new java.awt.Dimension(129, 41));
        btnKeluar.setMinimumSize(new java.awt.Dimension(129, 41));
        btnKeluar.setPreferredSize(new java.awt.Dimension(129, 41));
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        txtDate.setFont(new java.awt.Font("Lucida Sans", 0, 12)); // NOI18N
        txtDate.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtDate.setText("Rabu, 24 September 2025");

        txtJam.setFont(new java.awt.Font("Lato", 1, 24)); // NOI18N
        txtJam.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtJam.setText("12:02:32");

        btnUser.setBackground(new java.awt.Color(143, 179, 217));
        btnUser.setForeground(new java.awt.Color(255, 255, 255));
        btnUser.setText("User");
        btnUser.setBorderPainted(false);
        btnUser.setMaximumSize(new java.awt.Dimension(129, 41));
        btnUser.setMinimumSize(new java.awt.Dimension(129, 41));
        btnUser.setPreferredSize(new java.awt.Dimension(129, 41));
        btnUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUserActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtMaster, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtJam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDokter, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnObat, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTindakan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPasien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnKunjungan, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnMedis, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnKeluar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnUser, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMaster)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnObat, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTindakan, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(txtTransaksi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnKunjungan, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMedis, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel5)
                .addGap(16, 16, 16)
                .addComponent(btnUser, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(txtDate)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtJam)
                .addGap(36, 36, 36))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        profil.setBackground(new java.awt.Color(255, 255, 255));
        profil.setContentAreaFilled(false);
        profil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profilActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Agency FB", 1, 32)); // NOI18N
        jLabel1.setText("Klinikku");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(profil))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(profil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(desktop))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(desktop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        new klinik.login().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDokterActionPerformed
        dokter form_dokter = new dokter();
        desktop.add(form_dokter);
        form_dokter.setVisible(true);
    }//GEN-LAST:event_btnDokterActionPerformed

    private void btnPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPasienActionPerformed
        pasien form_pasien = new pasien();
        desktop.add(form_pasien);
        form_pasien.setVisible(true);
    }//GEN-LAST:event_btnPasienActionPerformed

    private void btnKunjunganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKunjunganActionPerformed
        kunjungan form_kunjungan = new kunjungan();
        desktop.add(form_kunjungan);
        form_kunjungan.setVisible(true);
    }//GEN-LAST:event_btnKunjunganActionPerformed

    private void btnTindakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTindakanActionPerformed
        tindakan form_tindakan = new tindakan();
        desktop.add(form_tindakan);
        form_tindakan.setVisible(true);
    }//GEN-LAST:event_btnTindakanActionPerformed

    private void btnObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObatActionPerformed
        obat form_obat = new obat();
        desktop.add(form_obat);
        form_obat.setVisible(true);
    }//GEN-LAST:event_btnObatActionPerformed

    private void btnMedisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMedisActionPerformed
        rekam form_rekam_medis = new rekam();
        desktop.add(form_rekam_medis);
        form_rekam_medis.setVisible(true);
    }//GEN-LAST:event_btnMedisActionPerformed

    private void btnUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserActionPerformed
        // TODO add your handling code here:
        user form_user = new user();
        desktop.add(form_user);
        form_user.setVisible(true);
    }//GEN-LAST:event_btnUserActionPerformed

    private void profilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profilActionPerformed
        // TODO add your handling code here:
        profil form_profil = new profil(kdPetugas);
        desktop.add(form_profil);
        form_profil.setVisible(true);
    }//GEN-LAST:event_profilActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(menu_utama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(menu_utama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(menu_utama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(menu_utama.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new menu_utama("", null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDokter;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKunjungan;
    private javax.swing.JButton btnMedis;
    private javax.swing.JButton btnObat;
    private javax.swing.JButton btnPasien;
    private javax.swing.JButton btnTindakan;
    private javax.swing.JButton btnUser;
    private javax.swing.JDesktopPane desktop;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton profil;
    private javax.swing.JLabel txtDate;
    private javax.swing.JLabel txtJam;
    private javax.swing.JLabel txtMaster;
    private javax.swing.JLabel txtTransaksi;
    // End of variables declaration//GEN-END:variables
}
