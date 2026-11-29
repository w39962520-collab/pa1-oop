public class mahasiswa {

    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    //constructor
    public mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    //getter
    public double getIpk() {
        return ipk;
    }
    
    //setter
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    //method updateIPK
    public void updateIPK(double ipkBaru) {
        setIpk(ipkBaru);
    }
    
    //method status 
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    //mehthod predikat
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    //method tampilkanData
    public void tampilkanData() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
        System.out.println("Status  : " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());

    }
}