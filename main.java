import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        mahasiswa[] daftar = new mahasiswa[3];

        for (int i = 0; i < 3; i++) {

            System.out.println("\nData Mahasiswa ke-" + (i + 1));

            System.out.print("Masukkan NIM: ");
            int nim = input.nextInt();
            input.nextLine();

            System.out.print("Masukkan Nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan Jurusan: ");
            String jurusan = input.nextLine();

            System.out.print("Masukkan IPK: ");
            double ipk = input.nextDouble();
            input.nextLine();

            daftar[i] = new mahasiswa(nim, nama, jurusan, ipk);
        }

        System.out.println("\nData Mahasiswa yang telah diinput:");

        for (int i = 0; i < daftar.length; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            daftar[i].tampilkanData();
        }

        input.close();
    }
}