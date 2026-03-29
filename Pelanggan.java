public class Pelanggan {
    private double Saldo;
    private String NomorPelanggan;
    private String Nama;
    private int Pin;
    private int Percobaan;
    private boolean BlokirAkun;

    public Pelanggan (double Saldo, String NomorPelanggan, String Nama, int Pin){
        this.Saldo = Saldo;
        this.NomorPelanggan = NomorPelanggan;
        this.Nama = Nama;
        this.Pin = Pin;
        this.Percobaan = 0;
        this.BlokirAkun = false;
    }

    public boolean Autentikasi (int Pin){
        if (BlokirAkun == true){
            System.out.println("Akun Anda telah diblokir!");
            return false;
        }

        if (this.Pin == Pin){
            Percobaan = 0;
            return true;
        } else {
            Percobaan++;
            System.out.println("PIN yang dimasukkan salah!");

            if (Percobaan >= 3){
            this.BlokirAkun = true;
            System.out.println("Akun Anda telah diblokir karena melewati batas percobaan!");
            }
            return false;
        }
    }

    private double HitungCashback (Double Jumlah){
        String Kode = NomorPelanggan.substring (0, 2);

        if (Kode.equals("38")){
            if (Jumlah > 1000000){
                return Jumlah*0.05;
            } else {
            return 0;
            }
        }

        if (Kode.equals("56")){
            if (Jumlah > 1000000){
                return Jumlah*0.07;
            } else {
            return Jumlah*0.02;
            }
        }

        if (Kode.equals("74")){
            if (Jumlah > 1000000){
                return Jumlah*0.1;
            } else {
            return Jumlah*0.05;
            }
        }

        return 0;
    }

    public void TopUp (Double Jumlah, int Pin){
        if (Autentikasi(Pin) == false) {
            return;
        } else {
            this.Saldo += Jumlah;
            System.out.println("Top Up berhasil! Saldo Anda sekarang : " + Saldo);
        }
        System.out.println();
    }

    public void Pembelian (Double JumlahPembelian, int Pin){
        if (Autentikasi(Pin) == false){
            return;
        } else {
            double Cashback = HitungCashback(JumlahPembelian);
            
            if (this.Saldo - JumlahPembelian < 10000){
                System.out.println("Transaksi gagal karena saldo tidak mencukupi!");
            } else {
                Saldo -= JumlahPembelian;
                Saldo += Cashback;

                System.out.println("Pembelian berhasil");
                System.out.println("Cashback Anda : " + Cashback);
                System.out.println("Sisa Saldo    : " + Saldo);
            }
        }
        System.out.println();
    }

    public void Informasi(){
        System.out.println("Nama         : " + Nama);
        System.out.println("No Pelanggan : " + NomorPelanggan);
        System.out.println("Saldo        : " + Saldo);
        System.out.println();
    }
}
