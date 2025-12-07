package T9;
public class GamesUp extends Produk{
    int waktuMain;

    public GamesUp(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() + ", Waktu Main: " + waktuMain + " jam";
    }
}
