import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        
        // 1. Instansiasi Class Penghubung (DAO)
        HeroDAO databaseKu = new HeroDAO();

        // ===================================
        // SKENARIO 1: Menambahkan 2 Hero ke Database (CREATE)
        // ===================================
        System.out.println("============================================");
        System.out.println("       SKENARIO 1: INSERT DATA HERO        ");
        System.out.println("============================================");
        Hero pahlawanSatu = new Hero("Gatotkaca", 99);
        Hero pahlawanDua  = new Hero("Kadita", 45);

        databaseKu.simpanPahlawan(pahlawanSatu);
        databaseKu.simpanPahlawan(pahlawanDua);

        // ===================================
        // SKENARIO 2: Baca Data SEBELUM Diubah (READ - State Awal)
        // ===================================
        System.out.println("\n============================================");
        System.out.println("   SKENARIO 2: ISI DATABASE (STATE AWAL)   ");
        System.out.println("============================================");
        List<Hero> dataAwal = databaseKu.ambilSemuaHero();
        for (Hero heroDB : dataAwal) {
            System.out.println("[*] ID: " + heroDB.getId() + 
                               " | Nama: " + heroDB.getNama() + 
                               " | Level: " + heroDB.getLevel());
        }

        // ===================================
        // SKENARIO 3: Update Level Hero ID 1 menjadi 100 (UPDATE)
        // ===================================
        System.out.println("\n============================================");
        System.out.println("     SKENARIO 3: UPDATE LEVEL HERO ID-1    ");
        System.out.println("============================================");
        // Memanggil updateLevel: target ID=1, level baru=100
        databaseKu.updateLevel(1, 100);

        // ===================================
        // SKENARIO 4: Hapus Hero dengan ID 2 (DELETE)
        // ===================================
        System.out.println("\n============================================");
        System.out.println("      SKENARIO 4: HAPUS HERO ID-2          ");
        System.out.println("============================================");
        // Memanggil hapusHero: target ID=2 akan dipecat dari guild!
        databaseKu.hapusHero(2);

        // ===================================
        // SKENARIO 5: Baca Data SESUDAH Diubah (READ - State Akhir)
        // Membuktikan bahwa UPDATE dan DELETE benar-benar berhasil!
        // ===================================
        System.out.println("\n============================================");
        System.out.println("  SKENARIO 5: ISI DATABASE (STATE AKHIR)   ");
        System.out.println("  [Bukti: Level ID-1 naik, ID-2 terhapus]  ");
        System.out.println("============================================");
        List<Hero> dataAkhir = databaseKu.ambilSemuaHero();
        for (Hero heroDB : dataAkhir) {
            System.out.println("[*] ID: " + heroDB.getId() + 
                               " | Nama: " + heroDB.getNama() + 
                               " | Level: " + heroDB.getLevel());
        }

        System.out.println("\n============================================");
        System.out.println("     SIKLUS CRUD SELESAI! GUILD AMAN.      ");
        System.out.println("============================================");
    }
}
