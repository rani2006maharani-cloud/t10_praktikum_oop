package t10_praktikum_oop;


//SOAL NO 7
public class Kendaraan {
    protected String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Informasi Kendaraan: " + model);
    }
}


class Mobil extends Kendaraan {
    private String nama;
    private String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Mobil ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}


class Pesawat extends Kendaraan {
    private String nama;
    private String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Pesawat ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}


class KapalLaut extends Kendaraan {
    private String nama;
    private String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Kapal Laut ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}


class Main_7{
    public static void main(String[] args) {
        System.out.println("========== SOAL 7 ==========");
        Mobil mobil = new Mobil("Toyota", "Avanza", "MPV");
        Pesawat pesawat = new Pesawat("Boeing", "B737", "Komersial");
        KapalLaut kapal = new KapalLaut("Viking", "Voyager", "Penumpang");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}