package Rekening;

import java.util.Scanner;

public class MainATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama            : ");
        String nama = sc.nextLine();

        System.out.print("Masukkan nomor rekening  : ");
        String noRek = sc.nextLine();

        System.out.print("Masukkan password        : ");
        String pass = sc.nextLine();

        System.out.print("Masukkan saldo awal      : ");
        double saldoAwal = sc.nextDouble();

        AkunATM akun1 = new AkunATM(nama, noRek, pass, saldoAwal);

        while (true) {
            System.out.println("=== MENU TRANSAKSI ===");
            System.out.println("1. Ambil Uang");
            System.out.println("2. Tambah Saldo");
            System.out.println("3. Cek Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu              : ");
            int pilihan = sc.nextInt();

            if (pilihan == 4) {
                System.out.println("Terima kasih, program selesai.");
                break;
            }

            System.out.print("Masukkan password        : ");
            sc.nextLine(); // buang newline
            String inputPass = sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jumlah tarik    : ");
                    double tarik = sc.nextDouble();
                    akun1.transaksi(tarik, inputPass);
                    break;
                case 2:
                    System.out.print("Masukkan jumlah tambah   : ");
                    double tambah = sc.nextDouble();
                    akun1.tambahSaldo(tambah, inputPass);
                    break;
                case 3:
                    System.out.printf("%-20s: Rp%.2f\n\n", "Saldo saat ini", akun1.getSaldo());
                    break;
                default:
                    System.out.println("Menu tidak valid!\n");
            }
        }

        sc.close();
    }
}

