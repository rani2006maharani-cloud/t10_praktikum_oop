
package t10_praktikum_oop;
//SOAL NO 3
public class Produk2 {
     String judul, penulis;

    public Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
    void getInfoProduk(){
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class Komik2 extends Produk2{
    int jumlah_halaman;

    public Komik2(String judul, String penulis, int jumlah_halaman) {
        super(judul, penulis);
        this.jumlah_halaman = jumlah_halaman;
    }
    
    @Override
     void getInfoProduk(){
      super.getInfoProduk(); 
      System.out.println("Jumlah Halaman: " + jumlah_halaman);
    }
    
}

class Games2 extends Produk2{
    double waktu_main;
    
     public Games2 (String judul, String penulis, double waktu_main) {
        super(judul, penulis);
        this.waktu_main = waktu_main;
    }
     
     @Override
      void getInfoProduk(){
      super.getInfoProduk(); 
        System.out.println("Waktu Main: " + waktu_main + " menit");
    }
}


class Main_3{
    public static void main(String[] args) {
        System.out.println("========== SOAL 3 ==========");

        Komik2 k1 = new Komik2("One Piece", "Eiichiro Oda", 150);
        System.out.println("----- KOMIK -----");
        k1.getInfoProduk();

        System.out.println("");

        Games2 g1 = new Games2("Red Dead Redemption 2", "Rockstar Games", 50.2);
        System.out.println("----- GAMES -----");
        g1.getInfoProduk();

    }
}