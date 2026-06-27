import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {
    
    // Method untuk MENYIMPAN (Insert) objek Hero ke DB
    public void simpanPahlawan(Hero h) {
        
        // Query SQL dengan TANDA TANYA (?) sebagai pengaman (Anti-Injection)
        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        // Try-With-Resources: Buka Koneksi dan Siapkan Statement
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            // Inject data dari objek 'h' ke dalam tanda tanya '?' berurutan
            pst.setString(1, h.getNama()); // Tanda tanya ke-1 diisi Nama
            pst.setInt(2, h.getLevel());   // Tanda tanya ke-2 diisi Level
            
            // TARIK PELATUK! Eksekusi ke database.
            pst.executeUpdate();
            System.out.println("SUKSES: Hero " + h.getNama() + " berhasil masuk DB!");
            
        } catch (SQLException e) {
            System.out.println("GAGAL: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // Method untuk MEMBACA (Select) semua isi tabel
    public List<Hero> ambilSemuaHero() {
        List<Hero> daftarHero = new ArrayList<>();
        String sql = "SELECT * FROM hero"; // Ambil semua baris

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             // EKSEKUSI BACA! Hasilnya tertampung di ResultSet (Tabel Virtual)
             ResultSet rs = pst.executeQuery()) {

            // Looping membaca tabel virtual baris per baris ke bawah
            while (rs.next()) {
                // Bikin objek Hero kosong, lalu rakit satu per satu
                Hero h = new Hero();
                h.setId(rs.getInt("id"));       // Ambil int dari kolom 'id' DB
                h.nama = rs.getString("nama");  // Ambil string dari kolom 'nama' DB
                h.level = rs.getInt("level");
                
                // Memasukkan objek h ke ArrayList
                daftarHero.add(h); 
            }
        } catch (SQLException e) {
            System.out.println("Error pas narik data: " + e.getMessage());
        }
        return daftarHero; // Kembalikan isi tas ArrayList
    }

    // ============================================================
    // Method UPDATE: Mengubah level hero berdasarkan ID targetnya
    // ============================================================
    public void updateLevel(int id_target, int level_baru) {

        // Query SQL UPDATE dengan 2 tanda tanya sebagai parameter dinamis
        // ? ke-1 = level_baru  --> nilai level baru yang akan di-SET ke kolom 'level'
        // ? ke-2 = id_target   --> nilai ID hero yang menjadi target di klausa WHERE
        String sql = "UPDATE hero SET level = ? WHERE id = ?";

        // Try-With-Resources: Otomatis tutup koneksi dan statement setelah selesai
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // INJEKSI PARAMETER — Urutan harus sesuai tanda tanya di query!
            pst.setInt(1, level_baru); // ? ke-1 diisi level_baru (nilai SET)
            pst.setInt(2, id_target);  // ? ke-2 diisi id_target  (target WHERE)

            // Eksekusi UPDATE dan simpan jumlah baris yang terpengaruh
            int barisTerpengaruh = pst.executeUpdate();

            // Validasi: jika > 0, berarti ada data yang berhasil diubah
            if (barisTerpengaruh > 0) {
                System.out.println("SUKSES UPDATE: Level Hero ID-" + id_target + 
                                   " berhasil diubah menjadi " + level_baru + "!");
            } else {
                System.out.println("PERINGATAN: Tidak ada hero dengan ID " + id_target + " di database.");
            }

        } catch (SQLException e) {
            System.out.println("GAGAL UPDATE: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // ============================================================
    // Method DELETE: Menghapus hero dari tabel berdasarkan ID-nya
    // ============================================================
    public void hapusHero(int id_target) {

        // Query SQL DELETE dengan 1 tanda tanya sebagai parameter dinamis
        // ? ke-1 = id_target --> nilai ID hero yang akan dihapus dari tabel
        String sql = "DELETE FROM hero WHERE id = ?";

        // Try-With-Resources: Otomatis tutup koneksi dan statement setelah selesai
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // INJEKSI PARAMETER — ID target yang akan dipecat dari guild!
            pst.setInt(1, id_target); // ? ke-1 diisi id_target (target WHERE DELETE)

            // Eksekusi DELETE dan simpan jumlah baris yang terpengaruh
            int barisTerpengaruh = pst.executeUpdate();

            // Validasi: jika > 0, berarti ada data yang berhasil dihapus
            if (barisTerpengaruh > 0) {
                System.out.println("SUKSES DELETE: Hero ID-" + id_target + 
                                   " berhasil dipecat dari database!");
            } else {
                System.out.println("PERINGATAN: Tidak ada hero dengan ID " + id_target + " di database.");
            }

        } catch (SQLException e) {
            System.out.println("GAGAL DELETE: Terjadi Error SQL - " + e.getMessage());
        }
    }

} // Ini kurung tutup milik class HeroDAO
