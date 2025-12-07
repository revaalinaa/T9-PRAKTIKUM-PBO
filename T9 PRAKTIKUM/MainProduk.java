package T9;
public class MainProduk {
    public static void main(String[] args) {
        Komik k = new Komik("Naruto", "Masashi Kishimoto");
        Games g = new Games("GTA V", "Rockstar Games");

        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}
