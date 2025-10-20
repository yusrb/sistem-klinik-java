/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package klinik.tampilan;

import java.awt.print.PrinterException;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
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
 *
 * @author yusrb
 */
public class kunjungan extends javax.swing.JInternalFrame {

    /** Creates new form kunjungan */
    DefaultTableModel tabel = new DefaultTableModel();
    DefaultTableModel tabel2 = new DefaultTableModel();
    DefaultTableModel tabel3 = new DefaultTableModel();
    public kunjungan() {
        initComponents();
        autoNumber();
        loadData();
        disable();
        kosong();
        tanggal();
    }
    
    public void disable(){
        txtKdKunjungan.setEnabled(false);
        txtTglKunjungan.setEnabled(false);
        txtKdDokter.setEnabled(false);
        txtNmDokter.setEnabled(false);
        txtJkDokter.setEnabled(false);
        txtSpesialisDokter.setEnabled(false);
        txtKdPasien.setEnabled(false);
        txtNmPasien.setEnabled(false);
        txtJkPasien.setEnabled(false);
        txtUmurPasien.setEnabled(false);
        txtHpPasien.setEnabled(false);
        btnStruk.setEnabled(false);
    }
    
    public void kosong() {
        txtTglKunjungan.setText("");
        txtKdPasien.setText("");
        txtNmPasien.setText("");
        txtJkPasien.setText("");
        txtUmurPasien.setText("");
        txtHpPasien.setText("");
        txtKeluhanPasien.setText("");
        txtKdDokter.setText("");
        txtNmDokter.setText("");
        txtJkDokter.setText("");
        txtSpesialisDokter.setText("");
        txtJkPasien.setEnabled(false);
        txtUmurPasien.setEnabled(false);
        txtHpPasien.setEnabled(false);
        btnTambah.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        btnStruk.setEnabled(false);
        
        autoNumber();
        tanggal();
    }
    
    private void tanggal(){
        Calendar kal = new GregorianCalendar();
        int tahun = kal.get(Calendar.YEAR);
        int bulan = kal.get(Calendar.MONTH);
        int tanggal = kal.get(Calendar.DAY_OF_MONTH);
        txtTglKunjungan.setText(tahun+"-"+(bulan+1)+"-"+tanggal);
    }
    
   private void autoNumber() {
    try (Connection line_konek = klinik.koneksi.koneksi.getDB();
         Statement line_statemen = line_konek.createStatement();
         ResultSet line_result = line_statemen.executeQuery("SELECT MAX(RIGHT(kd_kunjungan,4)) AS nomor FROM t_kunjungan")) {
        
        // Use next() to move to the first (and only) row
        if (line_result.next()) {
            // Use getInt(1) to get the MAX value. 
            // The result is NULL if no records exist, which getInt() handles as 0.
            int max_number = line_result.getInt(1);
            
            // Check if max_number is 0 (meaning no records or MAX returned NULL)
            if (line_result.wasNull()) {
                // No records found, set the first number
                txtKdKunjungan.setText("KNJ0001");
            } else {
                int no = max_number + 1;
                String nomor = String.valueOf(no);
                
                // Logic to pad with leading zeros (0001, 0010, 0100, 1000)
                nomor = String.format("%04d", no); 
                
                txtKdKunjungan.setText("KNJ" + nomor);
            }
        } else {
            // This case should not happen with a MAX() query, but good practice
            txtKdKunjungan.setText("KNJ0001"); 
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal menghasilkan kode kunjungan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
   
    private void loadData(){
        tabel.getDataVector().removeAllElements();
        tabel.fireTableDataChanged();
        try{
            Connection conn = klinik.koneksi.koneksi.getDB();
            Statement stm = conn.createStatement();
            String querry = "SELECT kd_kunjungan, tgl_kunjungan, kd_pasien, keluhan, kd_dokter FROM t_kunjungan";
            ResultSet rs = stm.executeQuery(querry);
            tableKunjungan.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            System.out.println("Error Load Data : " + e);
        }
    }
    
    private void daftarPasien(){

       tabel2.getDataVector().removeAllElements();
        tabel2.fireTableDataChanged();
        try{
            Connection conn = klinik.koneksi.koneksi.getDB();
            Statement stm = conn.createStatement();
            String querry_bukatable="SELECT kd_pasien, nama_pasien, umur, jenis_kelamin, no_hp from t_pasien";
            ResultSet rs = stm.executeQuery(querry_bukatable);
            tableDialogPasien.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            System.out.println("Errot load daftar pasien : " + e);
        }
    }
    
    private void daftarDokter(){

       tabel2.getDataVector().removeAllElements();
        tabel2.fireTableDataChanged();
        try{
            Connection conn = klinik.koneksi.koneksi.getDB();
            Statement stm = conn.createStatement();
            String querry_bukatable="SELECT kd_dokter, nama_dokter, jenis_kelamin, spesialis from t_dokter";
            ResultSet rs = stm.executeQuery(querry_bukatable);
            tableDialogDokter.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            System.out.println("Errot load daftar dokter : " + e);
        }
    }
        
    private void simpan(){
        String kd_kunjungan = txtKdKunjungan.getText();
        String tgl_kunjungan = txtTglKunjungan.getText();
        String kd_pasien = txtKdPasien.getText();
        String keluhan_pasien = txtKeluhanPasien.getText();
        String kd_dokter = txtKdDokter.getText();
        String status = "Belum Rekam Medis";
        
       try (Connection conn = klinik.koneksi.koneksi.getDB();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO t_kunjungan VALUES (?, ?, ?, ?, ?, ?)")) {
           ps.setString(1, kd_kunjungan);
           ps.setString(2, tgl_kunjungan);
           ps.setString(3, kd_pasien);
           ps.setString(4, keluhan_pasien);
           ps.setString(5, kd_dokter);
           ps.setString(6, status);
           ps.executeUpdate();
           JOptionPane.showMessageDialog(this, "Berhasil menambahkan kunjungan pasien baru", "Sukses", JOptionPane.INFORMATION_MESSAGE);
       } catch (SQLException e) {
           JOptionPane.showMessageDialog(this, "Gagal memasukkan data: " + e.getMessage(), "Peringatan", JOptionPane.ERROR_MESSAGE);
       }
    }
    
    private void ubah(){
        try{
            String kd_kunjungan = txtKdKunjungan.getText();
            String tgl_kunjungan = txtTglKunjungan.getText();
            String kd_pasien = txtKdPasien.getText();
            String keluhan_pasien = txtKeluhanPasien.getText();
            String kd_dokter = txtKdDokter.getText();
            
            Connection conn = klinik.koneksi.koneksi.getDB();
            String querry ="UPDATE t_kunjungan SET kd_pasien=?, keluhan=?, kd_dokter=? WHERE kd_kunjungan=?";
            PreparedStatement prepare = conn.prepareStatement(querry);
            prepare.setString(1, kd_pasien);
            prepare.setString(2, keluhan_pasien);
            prepare.setString(3, kd_dokter);
            prepare.setString(4, kd_kunjungan);
            prepare.executeUpdate();
            JOptionPane.showMessageDialog(this, "Berhasil mengubah data kunjungan pasien", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            btnTambah.setEnabled(true);
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Gagal Mengubah Data !", "Peringatan", JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }
    
    private void hapus(){
        int s_row = tableKunjungan.getSelectedRow();
        if(s_row==-1){
            return;
        }
        String dataDelete = (String) tableKunjungan.getValueAt(s_row,0);
        try{
            Connection conn = klinik.koneksi.koneksi.getDB();
            String querry = "DELETE FROM t_kunjungan WHERE kd_kunjungan=?";
            PreparedStatement stm = conn.prepareStatement(querry);
            stm.setString(1,dataDelete);
            stm.executeUpdate();
            stm.close();
            JOptionPane.showMessageDialog(this, "Berhasil menghapus data kunjungan pasien", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            btnTambah.setEnabled(true);
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Tidak bisa menghapus data", "Hapus Data", JOptionPane.WARNING_MESSAGE);
        } finally {
            loadData();
        }
    }
    
    private void klik() {
        btnTambah.setEnabled(false);
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
        btnStruk.setEnabled(true);
        String getKdKunjungan = tableKunjungan.getValueAt(tableKunjungan.getSelectedRow(), 0).toString();
        String getTglKunjungan = tableKunjungan.getValueAt(tableKunjungan.getSelectedRow(), 1).toString();
        String getKdPasien = tableKunjungan.getValueAt(tableKunjungan.getSelectedRow(), 2).toString();
        String getKeluhan = tableKunjungan.getValueAt(tableKunjungan.getSelectedRow(), 3).toString();
        String getKdDokter = tableKunjungan.getValueAt(tableKunjungan.getSelectedRow(), 4).toString();
        
        String sqlPasien = "SELECT * FROM t_pasien WHERE kd_pasien = ?";
            try (Connection conn = klinik.koneksi.koneksi.getDB();
                 PreparedStatement stat = conn.prepareStatement(sqlPasien)) {
                stat.setString(1, getKdPasien);
                try (ResultSet hasil = stat.executeQuery()) {
                    if (hasil.next()) {
                        txtNmPasien.setText(hasil.getString("nama_pasien"));
                        txtJkPasien.setText(hasil.getString("jenis_kelamin"));
                        txtUmurPasien.setText(hasil.getString("umur"));
                        txtHpPasien.setText(hasil.getString("no_hp"));
                    } else {
                        JOptionPane.showMessageDialog(this, "Pasien tidak ditemukan", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Gagal mengambil data pasien: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        
        String sqlRuangan = "SELECT * from t_dokter WHERE kd_dokter ='"+ getKdDokter +"'";
        try{
            Connection conn = klinik.koneksi.koneksi.getDB();
            Statement stat = conn.createStatement();
            ResultSet hasil = stat.executeQuery(sqlRuangan);
                if(hasil.next()){
                    String namaDokter = hasil.getString("nama_dokter"); 
                    String kdDokter = hasil.getString("kd_dokter"); 
                    String jkDokter = hasil.getString("jenis_kelamin"); 
                    String spesialisDokter = hasil.getString("spesialis");             
                    txtNmDokter.setText(namaDokter);
                    txtJkDokter.setText(jkDokter);
                    txtSpesialisDokter.setText(spesialisDokter);
                } else {
                    System.out.println("Error get dokter");
                }
            }catch(SQLException e) {
                System.out.println(e);
        }  
        
        txtKdKunjungan.setText(getKdKunjungan);
        txtTglKunjungan.setText(getTglKunjungan);
        txtKdPasien.setText(getKdPasien);
        txtKeluhanPasien.setText(getKeluhan);
        txtKdDokter.setText(getKdDokter);

    }
    
    private void cetakStruk() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", new Locale("id", "ID"));
            String currentDate = sdf.format(new Date());
            SimpleDateFormat sdfTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String printTime = sdfTime.format(new Date());
            
            String kdKunjungan = txtKdKunjungan.getText();
            String tglKunjungan = txtTglKunjungan.getText();
            String kdPasien = txtKdPasien.getText();
            String nmPasien = txtNmPasien.getText();
            String jkPasien = txtJkPasien.getText();
            String umurPasien = txtUmurPasien.getText();
            String hpPasien = txtHpPasien.getText();
            String keluhan = txtKeluhanPasien.getText();
            String kdDokter = txtKdDokter.getText();
            String nmDokter = txtNmDokter.getText();
            String jkDokter = txtJkDokter.getText();
            String spesialisDokter = txtSpesialisDokter.getText();

            StringBuilder html = new StringBuilder();
            html.append("<html><head>")
                .append("<style>")
                .append("body { font-family: Arial, sans-serif; font-size: 9px; margin: 0; padding: 10px; }")
                .append("h2, h3 { text-align: center; margin: 2px 0; }")
                .append(".detail-label { font-weight: bold; }")
                .append("p.footer { margin-top: 20px; text-align: right; font-style: italic; font-size: 8px; }")
                .append("</style>")
                .append("</head><body>");

            html.append("<h2>STRUK KUNJUNGAN PASIEN</h2>");
            html.append("<h3>Tanggal: ").append(currentDate).append("</h3>");
            html.append("<hr>");

            html.append("<p><span class='detail-label'>Kode Kunjungan:</span> ").append(escapeHtml(kdKunjungan)).append("</p>");
            html.append("<p><span class='detail-label'>Tanggal Kunjungan:</span> ").append(escapeHtml(tglKunjungan)).append("</p>");
            html.append("<p><span class='detail-label'>Keluhan:</span> ").append(escapeHtml(keluhan)).append("</p>");
            html.append("<hr>");

            html.append("<h3>Data Pasien</h3>");
            html.append("<p><span class='detail-label'>Kode Pasien:</span> ").append(escapeHtml(kdPasien)).append("</p>");
            html.append("<p><span class='detail-label'>Nama Pasien:</span> ").append(escapeHtml(nmPasien)).append("</p>");
            html.append("<p><span class='detail-label'>Jenis Kelamin:</span> ").append(escapeHtml(jkPasien)).append("</p>");
            html.append("<p><span class='detail-label'>Umur:</span> ").append(escapeHtml(umurPasien)).append("</p>");
            html.append("<p><span class='detail-label'>No. HP:</span> ").append(escapeHtml(hpPasien)).append("</p>");
            html.append("<hr>");

            html.append("<h3>Data Dokter</h3>");
            html.append("<p><span class='detail-label'>Kode Dokter:</span> ").append(escapeHtml(kdDokter)).append("</p>");
            html.append("<p><span class='detail-label'>Nama Dokter:</span> ").append(escapeHtml(nmDokter)).append("</p>");
            html.append("<p><span class='detail-label'>Jenis Kelamin:</span> ").append(escapeHtml(jkDokter)).append("</p>");
            html.append("<p><span class='detail-label'>Spesialis:</span> ").append(escapeHtml(spesialisDokter)).append("</p>");

            html.append("<p class='footer'>Dicetak pada: ").append(printTime).append("</p>");
            html.append("</body></html>");

            // Create JTextPane for printing
            JTextPane textPane = new JTextPane();
            textPane.setContentType("text/html");
            textPane.setText(html.toString());

            // Attempt to print
            boolean done = textPane.print();
            if (done) {
                JOptionPane.showMessageDialog(this, "Struk berhasil dicetak!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Pencetakan struk dibatalkan.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak struk: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(kunjungan.class.getName()).log(Level.SEVERE, "Printer Error di cetakStruk", e);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saat mencetak struk: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(kunjungan.class.getName()).log(Level.SEVERE, "Error di cetakStruk", e);
        }
    }
    
    private void cetak() {
        try {
            // Format the date range
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", new Locale("id", "ID"));
            SimpleDateFormat sdfSql = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat sdfTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String printTime = sdfTime.format(new Date());
            
            Date awal = tgl_awal.getDate();
            Date akhir = tgl_akhir.getDate();
            if (awal == null || akhir == null) {
                JOptionPane.showMessageDialog(this, "Tanggal awal dan akhir harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String tglAwalStr = sdf.format(awal);
            String tglAkhirStr = sdf.format(akhir);

            // Build HTML content for the report using StringBuilder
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

            html.append("<h2>LAPORAN KUNJUNGAN PASIEN</h2>");
            html.append("<h3>Periode: ").append(tglAwalStr).append(" s/d ").append(tglAkhirStr).append("</h3>");
            html.append("<hr>");

            html.append("<table>");
            html.append("<tr>")
                .append("<th>No</th>")
                .append("<th>Kode Kunjungan</th>")
                .append("<th>Tanggal Kunjungan</th>")
                .append("<th>Kode Pasien</th>")
                .append("<th>Keluhan</th>")
                .append("<th>Kode Dokter</th>")
                .append("</tr>");

            // Fetch data from database with date range
            String sql = "SELECT kd_kunjungan, tgl_kunjungan, kd_pasien, keluhan, kd_dokter FROM t_kunjungan WHERE tgl_kunjungan BETWEEN ? AND ?";
            try (Connection conn = klinik.koneksi.koneksi.getDB();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, sdfSql.format(awal));
                ps.setString(2, sdfSql.format(akhir));
                ResultSet rs = ps.executeQuery();
                int no = 1;
                while (rs.next()) {
                    html.append("<tr>")
                        .append("<td align='center'>").append(String.valueOf(no)).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("kd_kunjungan"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("tgl_kunjungan"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("kd_pasien"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("keluhan"))).append("</td>")
                        .append("<td>").append(escapeHtml(rs.getString("kd_dokter"))).append("</td>")
                        .append("</tr>");
                    no++;
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error memuat data untuk laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                Logger.getLogger(kunjungan.class.getName()).log(Level.SEVERE, "SQL Error di cetak", e);
                return;
            }

            html.append("</table>");
            html.append("<p class='footer'>Dicetak pada: ").append(printTime).append("</p>");
            html.append("</body></html>");

            // Create JTextPane for printing
            JTextPane textPane = new JTextPane();
            textPane.setContentType("text/html");
            textPane.setText(html.toString());

            // Attempt to print
            boolean done = textPane.print();
            if (done) {
                JOptionPane.showMessageDialog(this, "Laporan berhasil dicetak!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Pencetakan dibatalkan.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(kunjungan.class.getName()).log(Level.SEVERE, "Printer Error di cetak", e);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saat mencetak laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(kunjungan.class.getName()).log(Level.SEVERE, "Error di cetak", e);
        }
    }
    
    // Helper method to escape HTML special characters
    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dialogPasien = new javax.swing.JDialog();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableDialogPasien = new javax.swing.JTable();
        btnDialogKembaliPasien = new javax.swing.JButton();
        btnDialogMasukanPasien = new javax.swing.JButton();
        dialogDokter = new javax.swing.JDialog();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableDialogDokter = new javax.swing.JTable();
        btnDialogKembaliDokter = new javax.swing.JButton();
        btnDialogMasukanDokter = new javax.swing.JButton();
        dialogTindakan = new javax.swing.JDialog();
        jScrollPane4 = new javax.swing.JScrollPane();
        tableDialogTindakan = new javax.swing.JTable();
        btnDialogKembaliTindakan = new javax.swing.JButton();
        btnDialogMasukanTindakan = new javax.swing.JButton();
        dialogLaporan = new javax.swing.JDialog();
        jLabel3 = new javax.swing.JLabel();
        tgl_awal = new com.toedter.calendar.JDateChooser();
        jLabel5 = new javax.swing.JLabel();
        tgl_akhir = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtKdKunjungan = new javax.swing.JTextField();
        txtTglKunjungan = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtKdDokter = new javax.swing.JTextField();
        txtNmDokter = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtJkDokter = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        btnCariPasien1 = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        txtSpesialisDokter = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableKunjungan = new javax.swing.JTable();
        btnLaporan = new javax.swing.JButton();
        btnStruk = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        txtKeluhanPasien = new javax.swing.JTextField();
        txtKdPasien = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNmPasien = new javax.swing.JTextField();
        btnCariPasien = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtJkPasien = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtUmurPasien = new javax.swing.JTextField();
        txtHpPasien = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        btnKosong = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnTambah = new javax.swing.JButton();

        dialogPasien.setSize(new java.awt.Dimension(450, 300));

        tableDialogPasien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tableDialogPasien);

        btnDialogKembaliPasien.setText("Kembali");
        btnDialogKembaliPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDialogKembaliPasienActionPerformed(evt);
            }
        });

        btnDialogMasukanPasien.setText("Masukan");
        btnDialogMasukanPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDialogMasukanPasienActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout dialogPasienLayout = new javax.swing.GroupLayout(dialogPasien.getContentPane());
        dialogPasien.getContentPane().setLayout(dialogPasienLayout);
        dialogPasienLayout.setHorizontalGroup(
            dialogPasienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dialogPasienLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dialogPasienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                    .addGroup(dialogPasienLayout.createSequentialGroup()
                        .addComponent(btnDialogKembaliPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDialogMasukanPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        dialogPasienLayout.setVerticalGroup(
            dialogPasienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dialogPasienLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 243, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(dialogPasienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDialogMasukanPasien, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                    .addComponent(btnDialogKembaliPasien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        dialogDokter.setSize(new java.awt.Dimension(450, 300));

        tableDialogDokter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tableDialogDokter);

        btnDialogKembaliDokter.setText("Kembali");
        btnDialogKembaliDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDialogKembaliDokterActionPerformed(evt);
            }
        });

        btnDialogMasukanDokter.setText("Masukan");
        btnDialogMasukanDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDialogMasukanDokterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout dialogDokterLayout = new javax.swing.GroupLayout(dialogDokter.getContentPane());
        dialogDokter.getContentPane().setLayout(dialogDokterLayout);
        dialogDokterLayout.setHorizontalGroup(
            dialogDokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dialogDokterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dialogDokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                    .addGroup(dialogDokterLayout.createSequentialGroup()
                        .addComponent(btnDialogKembaliDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDialogMasukanDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        dialogDokterLayout.setVerticalGroup(
            dialogDokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dialogDokterLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 243, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(dialogDokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDialogMasukanDokter, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                    .addComponent(btnDialogKembaliDokter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        dialogTindakan.setSize(new java.awt.Dimension(450, 300));

        tableDialogTindakan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane4.setViewportView(tableDialogTindakan);

        btnDialogKembaliTindakan.setText("Kembali");
        btnDialogKembaliTindakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDialogKembaliTindakanActionPerformed(evt);
            }
        });

        btnDialogMasukanTindakan.setText("Masukan");
        btnDialogMasukanTindakan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDialogMasukanTindakanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout dialogTindakanLayout = new javax.swing.GroupLayout(dialogTindakan.getContentPane());
        dialogTindakan.getContentPane().setLayout(dialogTindakanLayout);
        dialogTindakanLayout.setHorizontalGroup(
            dialogTindakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dialogTindakanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dialogTindakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                    .addGroup(dialogTindakanLayout.createSequentialGroup()
                        .addComponent(btnDialogKembaliTindakan, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDialogMasukanTindakan, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        dialogTindakanLayout.setVerticalGroup(
            dialogTindakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dialogTindakanLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 243, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(dialogTindakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDialogMasukanTindakan, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                    .addComponent(btnDialogKembaliTindakan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        dialogLaporan.setTitle("Pilih Tanggal");
        dialogLaporan.setSize(new java.awt.Dimension(250, 260));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("PILIH TANGGAL AWAL DAN AKHIR");

        jLabel5.setText("Tanggal Awal");

        jLabel6.setText("Tanggal Akhir");

        jButton1.setText("Lihat Laporan");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout dialogLaporanLayout = new javax.swing.GroupLayout(dialogLaporan.getContentPane());
        dialogLaporan.getContentPane().setLayout(dialogLaporanLayout);
        dialogLaporanLayout.setHorizontalGroup(
            dialogLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 250, Short.MAX_VALUE)
            .addGroup(dialogLaporanLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(dialogLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dialogLaporanLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dialogLaporanLayout.createSequentialGroup()
                        .addGroup(dialogLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(tgl_akhir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(tgl_awal, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, dialogLaporanLayout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(20, 20, 20))))
        );
        dialogLaporanLayout.setVerticalGroup(
            dialogLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dialogLaporanLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tgl_awal, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tgl_akhir, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                .addContainerGap())
        );

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Reservasi Form");
        setPreferredSize(new java.awt.Dimension(1280, 820));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Kunjungan"));
        jPanel1.setToolTipText("");

        jLabel1.setText("Kode Kunjungan");

        jLabel2.setText("Tanggal Kunjungan");

        jLabel13.setText("Kode Dokter");

        jLabel14.setText("Nama Dokter");

        jLabel15.setText("Jenis Kelamin Dokter");

        btnCariPasien1.setText("Cari");
        btnCariPasien1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariPasien1ActionPerformed(evt);
            }
        });

        jLabel18.setText("Spesialis Dokter");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtKdDokter)
                        .addGap(0, 0, 0)
                        .addComponent(btnCariPasien1))
                    .addComponent(txtNmDokter)
                    .addComponent(txtJkDokter)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(143, 143, 143))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(137, 137, 137))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(82, 82, 82))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(114, 114, 114))
                    .addComponent(txtTglKunjungan)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(92, 92, 92))
                    .addComponent(txtKdKunjungan)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(118, 118, 118))
                    .addComponent(txtSpesialisDokter))
                .addGap(0, 0, 0))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKdKunjungan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTglKunjungan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKdDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCariPasien1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNmDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtJkDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSpesialisDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Daftar Kunjungan"));

        tableKunjungan.setModel(new javax.swing.table.DefaultTableModel(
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
        tableKunjungan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableKunjunganMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableKunjungan);

        btnLaporan.setText("Cetak Laporan");
        btnLaporan.setMaximumSize(new java.awt.Dimension(113, 29));
        btnLaporan.setMinimumSize(new java.awt.Dimension(113, 29));
        btnLaporan.setPreferredSize(new java.awt.Dimension(97, 48));
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        btnStruk.setText("Cetak Struk");
        btnStruk.setPreferredSize(new java.awt.Dimension(97, 48));
        btnStruk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStrukActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnStruk, javax.swing.GroupLayout.DEFAULT_SIZE, 326, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLaporan, javax.swing.GroupLayout.DEFAULT_SIZE, 363, Short.MAX_VALUE)
                        .addGap(0, 0, 0))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1)))
                .addGap(0, 0, 0))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnStruk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1)
                .addGap(12, 12, 12))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Pasien"));
        jPanel3.setPreferredSize(new java.awt.Dimension(254, 404));

        txtKeluhanPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtKeluhanPasienKeyPressed(evt);
            }
        });

        jLabel9.setText("Keluhan Pasien");

        jLabel7.setText("Nama Pasien");

        jLabel4.setText("Kode Pasien");

        btnCariPasien.setText("Cari");
        btnCariPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariPasienActionPerformed(evt);
            }
        });

        jLabel8.setText("Jenis Kelamin Pasien");

        jLabel16.setText("Umur Pasien");

        jLabel17.setText("Nomor Handphone Pasien");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(142, 142, 142))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel7)
                                    .addComponent(txtKdPasien)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel17))
                                .addGap(0, 0, 0)
                                .addComponent(btnCariPasien))
                            .addComponent(txtKeluhanPasien)
                            .addComponent(txtJkPasien)
                            .addComponent(txtUmurPasien)
                            .addComponent(txtHpPasien)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtNmPasien)
                                .addGap(0, 0, 0)))
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKdPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCariPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNmPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtJkPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUmurPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHpPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtKeluhanPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        btnKosong.setText("Clear");
        btnKosong.setPreferredSize(new java.awt.Dimension(97, 48));
        btnKosong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKosongActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.setPreferredSize(new java.awt.Dimension(97, 48));
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.setPreferredSize(new java.awt.Dimension(97, 48));
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnTambah.setText("Tambah");
        btnTambah.setPreferredSize(new java.awt.Dimension(97, 48));
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnTambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnKosong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 297, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTambah, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnKosong, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if(txtKdDokter.getText().equals("")|| txtTglKunjungan.getText().equals("") || txtKdPasien.getText().equals("") || txtKeluhanPasien.getText().equals("")){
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

    private void tableKunjunganMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableKunjunganMouseClicked
        klik();
    }//GEN-LAST:event_tableKunjunganMouseClicked

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        dialogLaporan.setLocationRelativeTo(null);
        dialogLaporan.setVisible(true);
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnDialogKembaliPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDialogKembaliPasienActionPerformed
        dialogPasien.setVisible(false);
    }//GEN-LAST:event_btnDialogKembaliPasienActionPerformed

    private void btnDialogMasukanPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDialogMasukanPasienActionPerformed
        String getKd = tableDialogPasien.getValueAt(tableDialogPasien.getSelectedRow(), 0).toString();
        String getNm = tableDialogPasien.getValueAt(tableDialogPasien.getSelectedRow(), 1).toString();
        String getUmur = tableDialogPasien.getValueAt(tableDialogPasien.getSelectedRow(), 2).toString();
        String getJk = tableDialogPasien.getValueAt(tableDialogPasien.getSelectedRow(), 3).toString();
        String getHp = tableDialogPasien.getValueAt(tableDialogPasien.getSelectedRow(), 4).toString();

        txtKdPasien.setText(getKd);
        txtNmPasien.setText(getNm);
        txtJkPasien.setText(getJk);
        txtUmurPasien.setText(getUmur);
        txtHpPasien.setText(getHp);
        dialogPasien.setVisible(false);
    }//GEN-LAST:event_btnDialogMasukanPasienActionPerformed

    private void btnDialogKembaliDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDialogKembaliDokterActionPerformed
        dialogDokter.setVisible(false);
    }//GEN-LAST:event_btnDialogKembaliDokterActionPerformed

    private void btnDialogMasukanDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDialogMasukanDokterActionPerformed
        String getKd = tableDialogDokter.getValueAt(tableDialogDokter.getSelectedRow(), 0).toString();
        String getNm = tableDialogDokter.getValueAt(tableDialogDokter.getSelectedRow(), 1).toString();
        String getJk = tableDialogDokter.getValueAt(tableDialogDokter.getSelectedRow(), 2).toString();
        String getSpesialis = tableDialogDokter.getValueAt(tableDialogDokter.getSelectedRow(), 3).toString();
  
        txtKdDokter.setText(getKd);
        txtNmDokter.setText(getNm);
        txtJkDokter.setText(getJk);
        txtSpesialisDokter.setText(getSpesialis);
        dialogDokter.setVisible(false);
    }//GEN-LAST:event_btnDialogMasukanDokterActionPerformed

    private void btnDialogKembaliTindakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDialogKembaliTindakanActionPerformed
        dialogTindakan.setVisible(false);
    }//GEN-LAST:event_btnDialogKembaliTindakanActionPerformed

    private void btnDialogMasukanTindakanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDialogMasukanTindakanActionPerformed

    }//GEN-LAST:event_btnDialogMasukanTindakanActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        if(txtKdKunjungan.getText().equals("")|| txtTglKunjungan.getText().equals("") || txtKdDokter.getText().equals("") || txtKdPasien.getText().equals("")|| txtKeluhanPasien.getText().equals("")){
            JOptionPane.showMessageDialog(rootPane,"Data tidak boleh ada yang kosong","Pemberitahuan",JOptionPane.WARNING_MESSAGE);
        }else{
            simpan();
        }
        loadData();
        autoNumber();
        kosong();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnCariPasien1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariPasien1ActionPerformed
        dialogDokter.setLocationRelativeTo(null);
        daftarDokter();
        dialogDokter.setVisible(true);
    }//GEN-LAST:event_btnCariPasien1ActionPerformed

    private void btnCariPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariPasienActionPerformed
        dialogPasien.setLocationRelativeTo(null);
        daftarPasien();
        dialogPasien.setVisible(true);
        
        txtKeluhanPasien.requestFocus();
    }//GEN-LAST:event_btnCariPasienActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        cetak();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnStrukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStrukActionPerformed
        cetakStruk();
    }//GEN-LAST:event_btnStrukActionPerformed

    private void txtKeluhanPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKeluhanPasienKeyPressed
        // TODO add your handling code here:
        
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER)
        {
            btnCariPasien1.doClick();
        }
    }//GEN-LAST:event_txtKeluhanPasienKeyPressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCariPasien;
    private javax.swing.JButton btnCariPasien1;
    private javax.swing.JButton btnDialogKembaliDokter;
    private javax.swing.JButton btnDialogKembaliPasien;
    private javax.swing.JButton btnDialogKembaliTindakan;
    private javax.swing.JButton btnDialogMasukanDokter;
    private javax.swing.JButton btnDialogMasukanPasien;
    private javax.swing.JButton btnDialogMasukanTindakan;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKosong;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnStruk;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JDialog dialogDokter;
    private javax.swing.JDialog dialogLaporan;
    private javax.swing.JDialog dialogPasien;
    private javax.swing.JDialog dialogTindakan;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable tableDialogDokter;
    private javax.swing.JTable tableDialogPasien;
    private javax.swing.JTable tableDialogTindakan;
    private javax.swing.JTable tableKunjungan;
    private com.toedter.calendar.JDateChooser tgl_akhir;
    private com.toedter.calendar.JDateChooser tgl_awal;
    private javax.swing.JTextField txtHpPasien;
    private javax.swing.JTextField txtJkDokter;
    private javax.swing.JTextField txtJkPasien;
    private javax.swing.JTextField txtKdDokter;
    private javax.swing.JTextField txtKdKunjungan;
    private javax.swing.JTextField txtKdPasien;
    private javax.swing.JTextField txtKeluhanPasien;
    private javax.swing.JTextField txtNmDokter;
    private javax.swing.JTextField txtNmPasien;
    private javax.swing.JTextField txtSpesialisDokter;
    private javax.swing.JTextField txtTglKunjungan;
    private javax.swing.JTextField txtUmurPasien;
    // End of variables declaration//GEN-END:variables

}
