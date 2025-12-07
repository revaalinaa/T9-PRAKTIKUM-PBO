package T9;
public class KomikUp extends Produk{
    int jumlahHalaman;

    public KomikUp(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() + ", Jumlah Halaman: " + jumlahHalaman;
    }
}
