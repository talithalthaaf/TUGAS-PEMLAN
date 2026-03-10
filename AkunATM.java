package Rekening;

public class AkunATM {
    private String nama;
    private String noRekening;
    private String password;
    private double saldo;

    // Constructor
    public AkunATM(String nama, String noRekening, String password, double saldo) {
        if (nama.length() < 4) {
            throw new IllegalArgumentException("Nama minimal 4 huruf");
        }
        if (noRekening.length() < 8) {
            throw new IllegalArgumentException("Nomor rekening minimal 8 karakter");
        }
        if (!password.matches(".*[A-Z].*") || !password.contains("_")) {
            throw new IllegalArgumentException("Password harus mengandung minimal 1 huruf besar dan ada underscore");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("Saldo awal tidak boleh minus");
        }

        this.nama = nama;
        this.noRekening = noRekening;
        this.password = password;
        this.saldo = saldo;

        System.out.println("\n=== DATA AKUN ===");
        System.out.printf("%-20s: %s\n", "Nama", this.nama);
        System.out.printf("%-20s: %s\n", "No Rekening", this.noRekening);
        System.out.printf("%-20s: Rp%.2f\n\n", "Saldo Awal", this.saldo);
    }

    public double getSaldo() {
        return saldo;
    }

    public void transaksi(double jumlah, String inputPassword) {
        System.out.printf("%-20s: Rp%.2f\n", "Saldo sebelum transaksi", saldo);
        if (!this.password.equals(inputPassword)) {
            System.out.println("Password salah, transaksi ditolak!\n");
            return;
        }
        if (jumlah > saldo) {
            System.out.println("Jumlah transaksi melebihi saldo!\n");
            return;
        }
        saldo -= jumlah;
        System.out.printf("%-20s: Rp%.2f\n", "Jumlah transaksi", jumlah);
        System.out.printf("%-20s: Rp%.2f\n\n", "Sisa saldo", saldo);
    }

    public void tambahSaldo(double jumlah, String inputPassword) {
        System.out.printf("%-20s: Rp%.2f\n", "Saldo sebelum tambah", saldo);
        if (!this.password.equals(inputPassword)) {
            System.out.println("Password salah, tidak bisa menambah saldo!\n");
            return;
        }
        saldo += jumlah;
        System.out.printf("%-20s: Rp%.2f\n", "Jumlah penambahan", jumlah);
        System.out.printf("%-20s: Rp%.2f\n\n", "Saldo sekarang", saldo);
    }
}

