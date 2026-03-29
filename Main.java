public class Main {
    public static void main(String[] args){
        Pelanggan P1 = new Pelanggan (2500000, "7490784556", "Raden", 6767);

        P1.Informasi();
        P1.TopUp(1500000.500, 6767);
        P1.Pembelian(250000.500, 6767);
        P1.Pembelian(3760000.500, 6767);

        P1.TopUp(55555.555, 1111);
        P1.TopUp(66666.666, 2222);
        P1.Pembelian(77777.777,3333);

        P1.Pembelian(88888.888, 4444);
    }
}
