import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

       // array untuk menyimpan 5 objek mahasiswa
        mahasiswa[] daftarMahasiswa = new mahasiswa[5];

        daftarMahasiswa[0] = new mahasiswa("Alpha", "26001", "Akuntansi", 3.00);
        daftarMahasiswa[1] = new mahasiswa("Bella", "26002", "Manajemen", 3.50);
        daftarMahasiswa[2] = new mahasiswa("Charlie", "26003", "Informatika", 3.75);
        daftarMahasiswa[3] = new mahasiswa("Diana", "26004", "Sistem Informasi", 3.85);
        daftarMahasiswa[4] = new mahasiswa("Edward", "26005", "Teknik Komputer", 3.90);

            System.out.println("Daftar Mahasiswa");

            for (int i = 0; i < daftarMahasiswa.length; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            daftarMahasiswa[i].tampilkanData();
            }
            System.out.println("\nUpdate IPK Mahasiswa");
          
            System.out.print("Pilih nomor mahasiswa (1-5): ");
            int pilihan = input.nextInt();
            if (pilihan >= 1 && pilihan <= 5) {
                   System.out.print("Masukkan IPK baru: ");
                    double ipkBaru = input.nextDouble();

            if (ipkBaru >= 0 && ipkBaru <= 4.00) {
                daftarMahasiswa[pilihan - 1].updateIPK(ipkBaru);
                System.out.println("IPK mahasiswa ke-" + pilihan + " berhasil diperbarui.");

                System.out.println("\nData Mahasiswa yang telah di Update:");
                daftarMahasiswa[pilihan - 1].tampilkanData();

                } else {
                System.out.println("IPK tidak valid! Masukkan nilai 0,00 - 4,00.");
                }

                } else {
                System.out.println("Pilihan tidak valid.");
                }

                input.close();

            }
        }