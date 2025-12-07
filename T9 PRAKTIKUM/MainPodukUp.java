package T9;
public class MainPodukUp {
     public static void main(String[] args) {
        KomikUp komikUp = new KomikUp("One Piece", "Oda", 500);
        GamesUp gameUp = new GamesUp("Mobile Legends", "Moonton", 200);

        System.out.println(komikUp.getInfoProduk());
        System.out.println(gameUp.getInfoProduk());
    }
}
