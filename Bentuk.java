

package t10_praktikum_oop;
//SOAL NO 1
public class Bentuk {
    
    public void luas(){
        System.out.println("Luas Bentuk");
    }
}

class PersegiPanjang extends Bentuk{
    int panjang, lebar;

    public PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    @Override
    public void luas(){
        System.out.println("Luas Persegi panjang: " + (panjang*lebar));
    }
}

class BujurSangkar extends Bentuk{
    int sisi;

    public BujurSangkar(int sisi) {
        this.sisi = sisi;
    }
    
    @Override
    public void luas(){
            System.out.println("Luas Bujur Sangkar: " + (sisi*sisi));
    }
}

class Segitiga extends Bentuk{
    int alas, tinggi;

    public Segitiga(int alas, int tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    @Override
    public void luas(){
        System.out.println("Luas Segitiga: " + (0.5*alas*tinggi));
    }
}

class Lingkaran extends Bentuk{
    int jariJari;

    public Lingkaran(int jariJari) {
        this.jariJari = jariJari;
    }
    
    @Override
    public void luas(){
        System.out.println("Luas Lingkaran: " + (3.14*jariJari*jariJari));
    }
}

class Main_1{
    public static void main(String[] args) {
        
        System.out.println("========== SOAL 1 ==========");
        Bentuk b1 = new PersegiPanjang(12, 10);
        Bentuk b2 = new BujurSangkar(15);
        Bentuk b3 = new Segitiga(10, 7);
        Bentuk b4 = new Lingkaran(20);

        b1.luas();
        b2.luas();
        b3.luas();
        b4.luas();
    }
}
