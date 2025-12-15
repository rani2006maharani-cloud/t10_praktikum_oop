package t10_praktikum_oop;

// SOAL NO 4
public class Produk2_HakAkses {
    protected String judul;
    protected String penulis;

    public Produk2_HakAkses(String judul, String penulis) {
        this.judul = judul;
    }

    void getInfoProduk() {
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
    }
}


class Komik_HA extends Produk2_HakAkses {
    int jumlahHalaman;

    public Komik_HA(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}


class Game_HA extends Produk2_HakAkses {
    double waktuMain;

    public Game_HA(String judul, String penulis, double waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain + " menit");
    }
}

class Main_4{
    public static void main(String[] args) {

        System.out.println("========== SOAL 4 ==========");

        Komik_HA komik = new Komik_HA("One Piece", "Eiichiro Oda", 150);
        System.out.println("--- KOMIK ---");
        komik.getInfoProduk();

        System.out.println();

        Game_HA game = new Game_HA("Red Dead Redemption 2", "Rockstar Games", 50.2);
        System.out.println("--- GAME ---");
        game.getInfoProduk();
    }
}