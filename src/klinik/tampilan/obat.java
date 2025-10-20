/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package klinik.tampilan;

import java.awt.HeadlessException;
import java.awt.print.PrinterException;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 * Form untuk mengelola data obat.
 */
public class obat extends javax.swing.JInternalFrame {

    private DefaultTableModel tabel;

    public obat() {
        initComponents();
        tabel = new DefaultTableModel();
        autoNumber();
        loadData();
        txtKdObat.setEnabled(false);
        kosong();
    }
    
    public void kosong() {
        txtNmObat.setText("");
        txtStokObat.setText("");
        txtHargaObat.setText("");
        txtKetObat.setText("");
        btnTambah.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        autoNumber();
    }
    
    private void autoNumber() {
        String sql = "SELECT MAX(RIGHT(kd_obat, 4)) AS nomor FROM t_obat";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                int no = rs.getInt("nomor") + 1;
                String nomor = String.format("%04d", no);
                txtKdObat.setText("OBT" + nomor);
            } else {
                txtKdObat.setText("OBT0001");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghasilkan nomor otomatis: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadData() {
        String sql = "SELECT kd_obat, nama_obat, stok_obat, harga_obat, keterangan FROM t_obat";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            tableObat.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error memuat data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void simpan() {
        if (txtNmObat.getText().isEmpty() || txtStokObat.getText().isEmpty() || 
            txtHargaObat.getText().isEmpty() || txtKetObat.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO t_obat (kd_obat, nama_obat, stok_obat, harga_obat, keterangan) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, txtKdObat.getText());
            pstmt.setString(2, txtNmObat.getText());
            pstmt.setString(3, txtStokObat.getText());
            pstmt.setString(4, txtHargaObat.getText());
            pstmt.setString(5, txtKetObat.getText());
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil Menambahkan Obat Baru", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal Memasukkan Data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ubah() {
        if (txtNmObat.getText().isEmpty() || txtStokObat.getText().isEmpty() || 
            txtHargaObat.getText().isEmpty() || txtKetObat.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "UPDATE t_obat SET nama_obat = ?, stok_obat = ?, harga_obat = ?, keterangan = ? WHERE kd_obat = ?";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, txtNmObat.getText());
            pstmt.setString(2, txtStokObat.getText());
            pstmt.setString(3, txtHargaObat.getText());
            pstmt.setString(4, txtKetObat.getText());
            pstmt.setString(5, txtKdObat.getText());
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil mengubah data obat", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            btnTambah.setEnabled(true);
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal Mengubah Data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void hapus() {
        int row = tableObat.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang ingin dihapus", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String kd = tableObat.getValueAt(row, 0).toString();
        String sql = "DELETE FROM t_obat WHERE kd_obat = ?";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, kd);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil menghapus data obat", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            btnTambah.setEnabled(true);
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void klik() {
        int row = tableObat.getSelectedRow();
        if (row == -1) return;
        btnTambah.setEnabled(false);
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
        txtKdObat.setText(tableObat.getValueAt(row, 0).toString());
        txtNmObat.setText(tableObat.getValueAt(row, 1).toString());
        txtStokObat.setText(tableObat.getValueAt(row, 2).toString());
        txtHargaObat.setText(tableObat.getValueAt(row, 3).toString());
        txtKetObat.setText(tableObat.getValueAt(row, 4).toString());
    }
    
    private void cetak() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", new Locale("id", "ID"));
            String currentDate = sdf.format(new Date());
            SimpleDateFormat sdfTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String printTime = sdfTime.format(new Date());
            
            StringBuilder html = new StringBuilder();
            html.append("<html><head>")
                .append("<style>")
                .append("body { font-family: Arial, sans-serif; font-size: 9px; margin: 0; padding: 0; }")
                .append("h2, h3 { text-align: center; margin: 2px 0; }")
                .append("table { width: 100%; border-collapse: collapse; margin-top: 5px; }")
                .append("th, td { border: 1px solid #000; padding: 4px; font-size: 8px; }")
                .append("th { background-color: #f2f2f2; }")
                .append("p.footer { margin-top: 20px; text-align: right; font-style: italic; font-size: 8px; }")
                .append("</style>")
                .append("</head><body>");

            html.append("<h2>LAPORAN DATA OBAT</h2>");
            html.append("<h3>Tanggal: ").append(currentDate).append("</h3>");
            html.append("<hr>");

            html.append("<table>");
            html.append("<tr>")
                .append("<th>No</th>")
                .append("<th>Kode Obat</th>")
                .append("<th>Nama Obat</th>")
                .append("<th>Stok Obat</th>")
                .append("<th>Harga Obat</th>")
                .append("<th>Keterangan</th>")
                .append("</tr>");
            
            String sql = "SELECT kd_obat, nama_obat, stok_obat, harga_obat, keterangan FROM t_obat";
            try (Connection conn = klinik.koneksi.koneksi.getDB();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                int no = 1;
                while (rs.next()) {
                    html.append("<tr>")
                        .append("<td align='center'>").append(String.valueOf(no)).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("kd_obat"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("nama_obat"))).append("</td>")
                        .append("<td align='right'>").append(escapeHtml(rs.getString("stok_obat"))).append("</td>")
                        .append("<td align='right'>").append(escapeHtml(rs.getString("harga_obat"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("keterangan"))).append("</td>")
                        .append("</tr>");
                    no++;
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error memuat data untuk laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                Logger.getLogger(obat.class.getName()).log(Level.SEVERE, "SQL Error di cetak", e);
                return;
            }

            html.append("</table>");
            html.append("<p class='footer'>Dicetak pada: ").append(printTime).append("</p>");
            html.append("</body></html>");

            JTextPane textPane = new JTextPane();
            textPane.setContentType("text/html");
            textPane.setText(html.toString());

            boolean done = textPane.print();
            if (done) {
                JOptionPane.showMessageDialog(this, "Laporan berhasil dicetak!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Pencetakan dibatalkan.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(obat.class.getName()).log(Level.SEVERE, "Printer Error di cetak", e);
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(this, "Error saat mencetak laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(obat.class.getName()).log(Level.SEVERE, "Error di cetak", e);
        }
    }
    
    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtKdObat = new javax.swing.JTextField();
        txtNmObat = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnTambah = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtKetObat = new javax.swing.JTextField();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnKosong = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txtStokObat = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtHargaObat = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableObat = new javax.swing.JTable();
        btnLaporan = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Obat Form");
        setPreferredSize(new java.awt.Dimension(1000, 616));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Obat"));
        jPanel1.setToolTipText("");

        jLabel1.setText("Kode Obat");

        txtNmObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNmObatKeyPressed(evt);
            }
        });

        jLabel2.setText("Nama Obat");

        btnTambah.setText("Tambah");
        btnTambah.setPreferredSize(new java.awt.Dimension(97, 48));
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        jLabel5.setText("Keterangan Obat");

        txtKetObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtKetObatKeyPressed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.setPreferredSize(new java.awt.Dimension(97, 48));
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.setPreferredSize(new java.awt.Dimension(97, 48));
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnKosong.setText("Clear");
        btnKosong.setPreferredSize(new java.awt.Dimension(97, 48));
        btnKosong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKosongActionPerformed(evt);
            }
        });

        jLabel3.setText("Harga Obat (Rp)");

        txtStokObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtStokObatKeyPressed(evt);
            }
        });

        jLabel4.setText("Stok Obat");

        txtHargaObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtHargaObatKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnTambah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnKosong, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1)
                            .addComponent(txtNmObat, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                            .addComponent(jLabel2)
                            .addComponent(txtKdObat, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                            .addComponent(jLabel5)
                            .addComponent(txtKetObat, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                            .addComponent(jLabel3)
                            .addComponent(txtStokObat, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                            .addComponent(jLabel4)
                            .addComponent(txtHargaObat))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKdObat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNmObat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtStokObat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHargaObat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKetObat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnKosong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Daftar Obat"));

        tableObat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Kode Petugas", "Nama Petugas", "No Handphone Petugas"
            }
        ));
        tableObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableObatMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableObat);

        btnLaporan.setText("Cetak Laporan");
        btnLaporan.setPreferredSize(new java.awt.Dimension(97, 48));
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 14, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        if(txtKdObat.getText().equals("")|| txtNmObat.getText().equals("")|| txtStokObat.getText().equals("") || txtHargaObat.getText().equals("")||txtKetObat.getText().equals("")){
            JOptionPane.showMessageDialog(rootPane,"Data tidak boleh ada yang kosong","Pemberitahuan",JOptionPane.WARNING_MESSAGE);
        }else{
            simpan();
        }
        loadData();
        autoNumber();
        kosong();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if(txtKdObat.getText().equals("")|| txtNmObat.getText().equals("") || txtStokObat.getText().equals("") || txtHargaObat.getText().equals("") || txtKetObat.getText().equals("")){
            JOptionPane.showMessageDialog(rootPane, "Data tidak boleh ada yang kosong", "Pemberitahuan", JOptionPane.WARNING_MESSAGE);
        }else{
            ubah();
        }
        loadData();
        kosong();
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        try {
            hapus();
            loadData();
            kosong();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Tidak ada data yang dipilih");
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnKosongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKosongActionPerformed
        kosong();
    }//GEN-LAST:event_btnKosongActionPerformed

    private void tableObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableObatMouseClicked
        klik();
    }//GEN-LAST:event_tableObatMouseClicked

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        cetak();
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void txtNmObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNmObatKeyPressed

        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER)
        {
            txtStokObat.requestFocus();
        }
    }//GEN-LAST:event_txtNmObatKeyPressed

    private void txtStokObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtStokObatKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER)
        {
            txtHargaObat.requestFocus();
        }
    }//GEN-LAST:event_txtStokObatKeyPressed

    private void txtHargaObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtHargaObatKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER)
        {
            txtKetObat.requestFocus();
        }
    }//GEN-LAST:event_txtHargaObatKeyPressed

    private void txtKetObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKetObatKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            if (tableObat.getSelectedRow() != -1) {
                btnUbah.doClick();
            } else {
                btnTambah.doClick();
            }
        }
    }//GEN-LAST:event_txtKetObatKeyPressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKosong;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableObat;
    private javax.swing.JTextField txtHargaObat;
    private javax.swing.JTextField txtKdObat;
    private javax.swing.JTextField txtKetObat;
    private javax.swing.JTextField txtNmObat;
    private javax.swing.JTextField txtStokObat;
    // End of variables declaration//GEN-END:variables
}
