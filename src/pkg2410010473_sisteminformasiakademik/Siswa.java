/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2410010473_sisteminformasiakademik;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class Siswa {
      /**
     NIS          : Nomor Induk Siswa
     Nama         : Nama Siswa
     Tmpt Lhr     : Tempat Lahir Siswa
     Tgl Lhr      : Tanggal Lahir Siswa
     Agama        : Agama Siswa
     JK           : Jenis Kelamin Siswa
     Alamat       : Alamat Siswa
     Telepon      : Telepon Siswa
     Asal Sekolah : Asal Sekolah Siswa
     Kd Kelas     : Kode Kelas
     Kondisi      : Kondisi
     Nm Wali      : Nama Wali
     */
        private String nis, nmSiswa, tmptLhrSiswa, tglLhrSiswa;
    private String agmSiswa, jkSiswa, almtSiswa, tlpSiswa;
    private String asalSekolah, nmWali;
    private int kdKelas, kondisi;

    private ArrayList<String> dataNis;
    private ArrayList<String> dataNama;
    private ArrayList<String> dataAsalSekolah;

    // constructor kosong
    public Siswa() {
        this.dataNis = new ArrayList<>();
        this.dataNama = new ArrayList<>();
        this.dataAsalSekolah = new ArrayList<>();
}

 // constructor berparameter
    public Siswa(String nis, String nmSiswa, String tmptLhrSiswa, String tglLhrSiswa,
                 String agmSiswa, String jkSiswa, String almtSiswa, String tlpSiswa,
                 String asalSekolah, int kdKelas, int kondisi, String nmWali) {
        this.nis = nis;
        this.nmSiswa = nmSiswa;
        this.tmptLhrSiswa = tmptLhrSiswa;
        this.tglLhrSiswa = tglLhrSiswa;
        this.agmSiswa = agmSiswa;
        this.jkSiswa = jkSiswa;
        this.almtSiswa = almtSiswa;
        this.tlpSiswa = tlpSiswa;
        this.asalSekolah = asalSekolah;
        this.kdKelas = kdKelas;
        this.kondisi = kondisi;
        this.nmWali = nmWali;
        this.dataNis = new ArrayList<>();
        this.dataNama = new ArrayList<>();
        this.dataAsalSekolah = new ArrayList<>();
    }
    
    public int getIndexData(String nis) {
        int index = this.dataNis.indexOf(nis);
        if (index < 0) {
            JOptionPane.showMessageDialog(null, "Data Tidak Ditemukan");
        } else {
            System.out.print(index);
        }
        return index;
    }

    public void cariDataSiswa(String nis) {
        int index = getIndexData(nis);
        if (index >= 0) {
            String nama = this.dataNama.get(index);
            String asal = this.dataAsalSekolah.get(index);
            String pesan = "NIS: " + nis + "\nNama Siswa: " + nama + "\nAsal Sekolah: " + asal;
            JOptionPane.showMessageDialog(null, pesan);
        } else {
            JOptionPane.showMessageDialog(null, "Data Kosong");
        }
    }

    public void inputDataNis(String nis) { this.dataNis.add(nis); }
    public void inputDataNama(String nama) { this.dataNama.add(nama); }
    public void inputDataAsalSekolah(String asal) { this.dataAsalSekolah.add(asal); }

    public ArrayList<String> listDataNis() { return this.dataNis; }
    public ArrayList<String> listDataNama() { return this.dataNama; }
    public ArrayList<String> listDataAsalSekolah() { return this.dataAsalSekolah; }

    public void setNis(String nis) { this.nis = nis; }
    public void setNmSiswa(String nmSiswa) { this.nmSiswa = nmSiswa; }
    public void setTmptLhrSiswa(String tmptLhrSiswa) { this.tmptLhrSiswa = tmptLhrSiswa; }
    public void setTglLhrSiswa(String tglLhrSiswa) { this.tglLhrSiswa = tglLhrSiswa; }
    public void setAgmSiswa(String agmSiswa) { this.agmSiswa = agmSiswa; }
    public void setJkSiswa(String jkSiswa) { this.jkSiswa = jkSiswa; }
    public void setAlmtSiswa(String almtSiswa) { this.almtSiswa = almtSiswa; }
    public void setTlpSiswa(String tlpSiswa) { this.tlpSiswa = tlpSiswa; }
    public void setAsalSekolah(String asalSekolah) { this.asalSekolah = asalSekolah; }
    public void setKdKelas(int kdKelas) { this.kdKelas = kdKelas; }
    public void setKondisi(int kondisi) { this.kondisi = kondisi; }
    public void setNmWali(String nmWali) { this.nmWali = nmWali; }

    public String getNis() { return this.nis; }
    public String getNmSiswa() { return this.nmSiswa; }
    public String getTmptLhrSiswa() { return this.tmptLhrSiswa; }
    public String getTglLhrSiswa() { return this.tglLhrSiswa; }
    public String getAgmSiswa() { return this.agmSiswa; }
    public String getJkSiswa() { return this.jkSiswa; }
    public String getAlmtSiswa() { return this.almtSiswa; }
    public String getTlpSiswa() { return this.tlpSiswa; }
    public String getAsalSekolah() { return this.asalSekolah; }
    public int getKdKelas() { return this.kdKelas; }
    public int getKondisi() { return this.kondisi; }
    public String getNmWali() { return this.nmWali; }
}