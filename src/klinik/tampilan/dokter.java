package klinik.tampilan;

import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JTextPane;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;

/**
 * Form untuk mengelola data dokter.
 */

public class dokter extends javax.swing.JInternalFrame {

    private DefaultTableModel tabel;

    public dokter() {
        initComponents();
        tabel = new DefaultTableModel();
        autoNumber();
        loadData();
        txtKdDokter.setEnabled(false);
        kosong();
    }
    
    public void kosong() {
        txtNmDokter.setText("");
        txtHpDokter.setText("");
        cmbJenisKelamin.setSelectedIndex(0);
        cmbSpesialis.setSelectedIndex(0);
        btnTambah.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        autoNumber();
    }
    
    private void autoNumber() {
        String sql = "SELECT MAX(CAST(SUBSTR(kd_dokter, 3) AS UNSIGNED)) AS nomor FROM t_dokter";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            String nextKode = "DR0001"; // Nilai default
            if (rs.next()) {
                Object result = rs.getObject("nomor");
                if (result != null) {
                    int no = rs.getInt("nomor") + 1;
                    nextKode = String.format("DR%04d", no);
                }
            }
            txtKdDokter.setText(nextKode);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghasilkan nomor otomatis: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadData() {
        String sql = "SELECT kd_dokter, nama_dokter, jenis_kelamin, no_hp, spesialis FROM t_dokter";
        try (Connection conn = klinik.koneksi.koneksi.getDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            tableDokter.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error memuat data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void simpan() {
        if (txtNmDokter.getText().isEmpty() || txtHpDokter.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Dokter dan No HP tidak boleh kosong", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO t_dokter (kd_dokter, nama_dokter, jenis_kelamin, no_hp, spesialis) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = klinik.koneksi.koneksi.getDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, txtKdDokter.getText());
            pstmt.setString(2, txtNmDokter.getText());
            pstmt.setString(3, cmbJenisKelamin.getSelectedItem().toString());
            pstmt.setString(4, txtHpDokter.getText());
            pstmt.setString(5, cmbSpesialis.getSelectedItem().toString());

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil menambahkan dokter baru", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memasukkan data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubah() {
        if (txtNmDokter.getText().isEmpty() || txtHpDokter.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Dokter dan No HP tidak boleh kosong", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin mengubah data dokter ini?", "Konfirmasi Ubah", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        String sql = "UPDATE t_dokter SET nama_dokter = ?, jenis_kelamin = ?, no_hp = ?, spesialis = ? WHERE kd_dokter = ?";
        int paramIndex = 1;

        try (Connection conn = klinik.koneksi.koneksi.getDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(paramIndex++, txtNmDokter.getText());
            pstmt.setString(paramIndex++, cmbJenisKelamin.getSelectedItem().toString());
            pstmt.setString(paramIndex++, txtHpDokter.getText());
            pstmt.setString(paramIndex++, cmbSpesialis.getSelectedItem().toString());

            pstmt.setString(paramIndex, txtKdDokter.getText()); 

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil mengubah data dokter", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            btnTambah.setEnabled(true);
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapus() {
        int row = tableDokter.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang ingin dihapus", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data dokter ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        String kd = tableDokter.getValueAt(row, 0).toString();
        String sql = "DELETE FROM t_dokter WHERE kd_dokter = ?";

        try (Connection conn = klinik.koneksi.koneksi.getDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, kd);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil menghapus data dokter", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            btnTambah.setEnabled(true);
            loadData();
            kosong();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void klik() {
        int row = tableDokter.getSelectedRow();
        if (row == -1) return;
        btnTambah.setEnabled(false);
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
        txtKdDokter.setText(tableDokter.getValueAt(row, 0).toString());
        txtNmDokter.setText(tableDokter.getValueAt(row, 1).toString());
        cmbJenisKelamin.setSelectedItem(tableDokter.getValueAt(row, 2).toString());
        txtHpDokter.setText(tableDokter.getValueAt(row, 3).toString());
        cmbSpesialis.setSelectedItem(tableDokter.getValueAt(row, 4).toString());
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

            html.append("<h2>LAPORAN DATA DOKTER</h2>");
            html.append("<h3>Tanggal: ").append(currentDate).append("</h3>");
            html.append("<hr>");

            html.append("<table>");
            html.append("<tr>")
                .append("<th>No</th>")
                .append("<th>Kode Dokter</th>")
                .append("<th>Nama Dokter</th>")
                .append("<th>Jenis Kelamin</th>")
                .append("<th>No HP</th>")
                .append("<th>Spesialis</th>")
                .append("</tr>");

            String sql = "SELECT kd_dokter, nama_dokter, jenis_kelamin, no_hp, spesialis FROM t_dokter";
            try (Connection conn = klinik.koneksi.koneksi.getDB();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                int no = 1;
                while (rs.next()) {
                    html.append("<tr>")
                        .append("<td align='center'>").append(String.valueOf(no)).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("kd_dokter"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("nama_dokter"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("jenis_kelamin"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("no_hp"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("spesialis"))).append("</td>")
                        .append("</tr>");
                    no++;
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error memuat data untuk laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saat mencetak laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
        txtKdDokter = new javax.swing.JTextField();
        txtNmDokter = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnTambah = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtHpDokter = new javax.swing.JTextField();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnKosong = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        cmbSpesialis = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbJenisKelamin = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableDokter = new javax.swing.JTable();
        btnLaporan = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Dokter Form");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Dokter"));

        jLabel1.setText("Kode Dokter");

        txtNmDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNmDokterKeyPressed(evt);
            }
        });

        jLabel2.setText("Nama Dokter");

        btnTambah.setText("Tambah");
        btnTambah.setPreferredSize(new java.awt.Dimension(97, 48));
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        jLabel5.setText("Nomor Handphone Dokter");

        txtHpDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtHpDokterKeyPressed(evt);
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

        jLabel6.setText("Spesialis Dokter");

        cmbSpesialis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Umum", "Spesialis THT", "Spesialis Gigi" }));
        cmbSpesialis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbSpesialisKeyPressed(evt);
            }
        });

        jLabel3.setText("Jenis Kelamin");

        cmbJenisKelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Laki-Laki", "Perempuan" }));
        cmbJenisKelamin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cmbJenisKelaminKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnTambah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKosong, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSpesialis, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel1)
                        .addComponent(txtNmDokter, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addComponent(txtKdDokter, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addComponent(txtHpDokter, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addComponent(jLabel3)
                        .addComponent(cmbJenisKelamin, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKdDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNmDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHpDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbSpesialis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnKosong, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Daftar Dokter"));

        tableDokter.setModel(new javax.swing.table.DefaultTableModel(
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
        tableDokter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableDokterMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableDokter);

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
                    .addComponent(btnLaporan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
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
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        if(txtKdDokter.getText().equals("")|| txtNmDokter.getText().equals("")||txtHpDokter.getText().equals("")){
            JOptionPane.showMessageDialog(rootPane,"Data tidak boleh ada yang kosong","Pemberitahuan",JOptionPane.WARNING_MESSAGE);
        }else{
            simpan();
        }
        loadData();
        autoNumber();
        txtNmDokter.setText("");
        txtHpDokter.setText("");
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if(txtKdDokter.getText().equals("")|| txtNmDokter.getText().equals("")){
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

    private void tableDokterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableDokterMouseClicked
        klik();
    }//GEN-LAST:event_tableDokterMouseClicked

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        cetak();
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void txtNmDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNmDokterKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            cmbJenisKelamin.requestFocus();
        };
    }//GEN-LAST:event_txtNmDokterKeyPressed

    private void cmbJenisKelaminKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbJenisKelaminKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER)
        {
            txtHpDokter.requestFocus();
        }
    }//GEN-LAST:event_cmbJenisKelaminKeyPressed

    private void txtHpDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtHpDokterKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER)
        {
            cmbSpesialis.requestFocus();
        }
    }//GEN-LAST:event_txtHpDokterKeyPressed

    private void cmbSpesialisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbSpesialisKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            if (tableDokter.getSelectedRow() != -1) {
                btnUbah.doClick();
            } else {
                btnTambah.doClick();
            }
        }
    }//GEN-LAST:event_cmbSpesialisKeyPressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKosong;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbJenisKelamin;
    private javax.swing.JComboBox<String> cmbSpesialis;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableDokter;
    private javax.swing.JTextField txtHpDokter;
    private javax.swing.JTextField txtKdDokter;
    private javax.swing.JTextField txtNmDokter;
    // End of variables declaration//GEN-END:variables
}
