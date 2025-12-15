
package t10_praktikum_oop;

//SOAL NO 2
public class DataUniversitasCianjur implements UniversitasInfo{
    private String nama;
    private String alamat;
    private String telepon;
    private String provinsi;
    private String negara;

    public DataUniversitasCianjur(String nama, String alamat, String telepon, String provinsi, String negara) {
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
        this.provinsi = provinsi;
        this.negara = negara;
    }
    
    @Override
    public void tampilkanData(){
        System.out.println("=== Data Universitas Cianjur ===");
        System.out.println("Nama Universitas : " + nama);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
    }
}

class Main_2{
    public static void main(String[] args) {

        System.out.println("========== SOAL 2 ==========");
        DataUniversitasCianjur dta = new DataUniversitasCianjur(
                "Universitas Surya Kancana",
                "Pasir Gede",
                "08123-3210-3123",
                "Jawa Barat",
                "Indonesia"
        );

        dta.tampilkanData();
    }
}