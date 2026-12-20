package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Kategori {
    private int idkategori;
    private String nama;
    private String keterangan;

    public Kategori() {
    }

    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    public int getIdkategori() {
        return idkategori;
    }

    public void setIdkategori(int idkategori) {
        this.idkategori = idkategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    @Override
    public String toString() {
        return nama;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Kategori k && k.idkategori == idkategori;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idkategori);
    }

    private static Kategori fromRow(ResultSet rs) throws SQLException {
        Kategori kat = new Kategori();
        kat.setIdkategori(rs.getInt("idkategori"));
        kat.setNama(rs.getString("nama"));
        kat.setKeterangan(rs.getString("keterangan"));
        return kat;
    }

    private ArrayList<Kategori> query(String sql, String... params) {
        ArrayList<Kategori> list = new ArrayList<>();
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(fromRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca kategori", e);
        }
        return list;
    }

    public Kategori getById(int id) {
        String sql = "SELECT * FROM kategori WHERE idkategori = ?";
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return fromRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca kategori", e);
        }
        return new Kategori();
    }

    public ArrayList<Kategori> getAll() {
        return query("SELECT * FROM kategori ORDER BY idkategori");
    }

    public ArrayList<Kategori> search(String keyword) {
        String pola = "%" + keyword + "%";
        return query(
                "SELECT * FROM kategori WHERE nama ILIKE ? OR keterangan ILIKE ? ORDER BY idkategori",
                pola, pola);
    }

    public void save() {
        if (idkategori == 0) {
            String sql = "INSERT INTO kategori (nama, keterangan) VALUES (?, ?)";
            try (Connection con = DBHelper.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, nama);
                ps.setString(2, keterangan);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        idkategori = keys.getInt(1);
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Gagal menyimpan kategori", e);
            }
        } else {
            String sql = "UPDATE kategori SET nama = ?, keterangan = ? WHERE idkategori = ?";
            try (Connection con = DBHelper.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, nama);
                ps.setString(2, keterangan);
                ps.setInt(3, idkategori);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Gagal menyimpan kategori", e);
            }
        }
    }

    public void delete() {
        String sql = "DELETE FROM kategori WHERE idkategori = ?";
        try (Connection con = DBHelper.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idkategori);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus kategori", e);
        }
    }
}
