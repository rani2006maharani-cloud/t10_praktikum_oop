package t10_praktikum_oop;

//SOAL NO 6
public abstract class Produk2_Abstract {
    protected String judul;
    protected String penulis;

    public Produk2_Abstract(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    abstract void getInfoProduk();
}

class Komik_ABS extends Produk2_Abstract {
    int jumlahHalaman;

    public Komik_ABS(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    void getInfoProduk() {
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class Game_ABS extends Produk2_Abstract {
    double waktuMain;

    public Game_ABS(String judul, String penulis, double waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    void getInfoProduk() {
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuMain + " menit");
    }
}

class Main_6{
    public static void main(String[] args) {
        System.out.println("========== SOAL 6 ==========");

        Komik_ABS komik = new Komik_ABS("Bleach", "Tite Kubo", 180);
        System.out.println("--- KOMIK ---");
        komik.getInfoProduk();

        System.out.println();

        Game_ABS game = new Game_ABS("The Witcher 3", "CD Projekt Red", 90.5);
        System.out.println("--- GAME ---");
        game.getInfoProduk();
    }
}