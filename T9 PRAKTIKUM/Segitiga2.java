package T9;
public class Segitiga2 {
    protected double alas;
    protected double tinggi;

    public Segitiga2(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}
