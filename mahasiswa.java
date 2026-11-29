public class mahasiswa {

    private int nim;
    private String nama;
    private String jurusan;
    private double ipk;

    //constructor
    public mahasiswa(int nim, String nama, String jurusan, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    //method
    public void tampilkanData() {
        System.out.println("NIM     : " + nim);
        System.out.println("Nama    : " + nama);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
    }
}