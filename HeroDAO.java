import java.sql.*;
import java.util.*;

public class HeroDAO {

    // INSERT
    public void simpanPahlawan(Hero h) {

        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, h.getNama());
            pst.setInt(2, h.getLevel());

            pst.executeUpdate();

            System.out.println("SUKSES: Hero " + h.getNama() + " berhasil masuk DB!");

        } catch (SQLException e) {
            System.out.println("GAGAL: Terjadi Error SQL - " + e.getMessage());
        }
    }

    // SELECT
    public List<Hero> ambilSemuaHero() {

        List<Hero> daftarHero = new ArrayList<>();

        String sql = "SELECT * FROM hero";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Hero h = new Hero();

                h.setId(rs.getInt("id"));
                h.setNama(rs.getString("nama"));
                h.setLevel(rs.getInt("level"));

                daftarHero.add(h);
            }

        } catch (SQLException e) {
            System.out.println("Error pas narik data: " + e.getMessage());
        }

        return daftarHero;
    }

    // DELETE
    public void hapusHero(int id) {

        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);

            int hasil = pst.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data berhasil dihapus!");
            }

        } catch (SQLException e) {
            System.out.println("Error hapus data: " + e.getMessage());
        }
    }

}