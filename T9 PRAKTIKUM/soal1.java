package T9;

public class soal1 {

    // SUPERCLASS
    class Hewan {
        String jenis;
        String[] contoh;

        public Hewan(String jenis, String[] contoh) {
            this.jenis = jenis;
            this.contoh = contoh;
        }

        public void tampilkan() {
            System.out.print(jenis + ": ");
            for (String c : contoh) {
                System.out.print(c + ", ");
            }
            System.out.println();
        }
    }

    // SUBCLASS
    class HewanBerkakiDua extends Hewan {
        public HewanBerkakiDua() {
            super("Hewan berkaki dua", new String[]{"kangguru", "ayam", "bebek"});
        }
    }

    class HewanBerkakiEnam extends Hewan {
        public HewanBerkakiEnam() {
            super("Hewan berkaki enam", new String[]{"capung", "nyamuk", "kupu-kupu"});
        }
    }

    class HewanBerkakiEmpat extends Hewan {
        public HewanBerkakiEmpat() {
            super("Hewan berkaki empat", new String[]{"kucing", "anjing", "kuda"});
        }
    }

    class HewanBerkakiDelapan extends Hewan {
        public HewanBerkakiDelapan() {
            super("Hewan berkaki delapan", new String[]{"kepiting", "belalang", "laba-laba"});
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        soal1 program = new soal1();

        Hewan h2 = program.new HewanBerkakiDua();
        Hewan h6 = program.new HewanBerkakiEnam();
        Hewan h4 = program.new HewanBerkakiEmpat();
        Hewan h8 = program.new HewanBerkakiDelapan();

        h2.tampilkan();
        h6.tampilkan();
        h4.tampilkan();
        h8.tampilkan();
    }
}
