package t10_praktikum_oop;

//SOAL NO 5
public class Produk2_GetSet {
    protected String judul;
    protected String penulis;

    public Produk2_GetSet(String judul, String penulis) {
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

    void getInfoProduk() {
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class Komik_GetSet extends Produk2_GetSet {
    int jumlahHalaman;

    public Komik_GetSet(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class Game_GetSet extends Produk2_GetSet {
    double waktuMain;

    public Game_GetSet(String judul, String penulis, double waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain + " menit");
    }
}

class Main_5{
    public static void main(String[] args) {
        System.out.println("========== SOAL 5 ==========");

        Komik_GetSet komik = new Komik_GetSet("Naruto", "Masashi Kishimoto", 200);
        System.out.println("--- KOMIK ---");
        komik.getInfoProduk();

        System.out.println();

        Game_GetSet game = new Game_GetSet("GTA V", "Rockstar Games", 120.5);
        System.out.println("--- GAME ---");
        game.getInfoProduk();

        komik.setJudul("Naruto Shippuden");
        System.out.println("\nSetelah diupdate:");
        komik.getInfoProduk();
    }
}