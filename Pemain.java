public class Pemain {
    private String tim;
    private int no;
    private int tinggi;
    private int berat;

    public Pemain(String tim, int no, int tinggi, int berat) {
        this.tim = tim;
        this.no = no;
        this.tinggi = tinggi;
        this.berat = berat;
    }

    public String getTim() { return tim; }
    public int getNo() { return no; }
    public int getTinggi() { return tinggi; }
    public int getBerat() { return berat; }

    public String toString() {
        return String.format("%s (No %2d) -> Tinggi: %d cm, Berat: %d kg", tim, no, tinggi, berat);
    }
}