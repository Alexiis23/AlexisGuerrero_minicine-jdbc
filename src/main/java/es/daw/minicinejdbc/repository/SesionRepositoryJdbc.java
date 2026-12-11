package es.daw.minicinejdbc.repository;

import es.daw.minicinejdbc.exception.AccesoDatosException;
import es.daw.minicinejdbc.model.Sala;
import es.daw.minicinejdbc.model.Sesion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SesionRepositoryJdbc implements SesionRepository {

    /*
     * SELECT común a todas las consultas.
     * Los alias sa_id, sa_nombre y sa_aforo evitan la ambigüedad con las columnas de la sesión.
     */
    private static final String SELECT_BASE = """
            SELECT s.id, s.codigo, s.pelicula, s.fecha, s.vendidas,
                   sa.id AS sa_id, sa.nombre AS sa_nombre, sa.aforo AS sa_aforo
            FROM sesion s
            JOIN sala sa ON s.sala_id = sa.id
            """;

    private final DataSource dataSource;


    @Override
    public Optional<Sesion> findById(Integer id) {
        String sql = SELECT_BASE + "WHERE s.id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar la sesión " + id, e);
        }
    }

    @Override
    public Optional<Sesion> findByCodigo(String codigo) {
        String sql = SELECT_BASE + "WHERE s.codigo = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar la sesión con código " + codigo, e);
        }
    }

    @Override
    public List<Sesion> findAll() {
        String sql = SELECT_BASE + "ORDER BY s.fecha, s.codigo";
        List<Sesion> sesiones = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                sesiones.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar las sesiones", e);
        }
        return sesiones;
    }


    @Override
    public void save(Sesion sesion) {
        String sql = """
                INSERT INTO sesion (codigo, pelicula, sala_id, fecha, vendidas)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, sesion.getCodigo());
            ps.setString(2, sesion.getPelicula());
            ps.setInt(3, sesion.getSala().getId());
            ps.setObject(4, sesion.getFecha());
            ps.setInt(5, sesion.getVendidas());// LocalDate → DATE
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    sesion.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar la sesión", e);
        }
    }

    /** El código no se modifica: no aparece en el SET. */
    @Override
    public void update(Sesion sesion) {
        String sql = """
                UPDATE sesion
                SET pelicula = ?, sala_id = ?, fecha = ?, vendidas = ?
                WHERE id = ?
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sesion.getPelicula());
            ps.setInt(2, sesion.getSala().getId());
            ps.setObject(3, sesion.getFecha());
            ps.setInt(4, sesion.getVendidas());
            ps.setInt(5, sesion.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar la sesión " + sesion.getCodigo(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM sesion WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar la sesión " + id, e);
        }
    }

    @Override
    public int countBySalaId(Integer salaId) {
        String sql = "SELECT COUNT(*) FROM sesion WHERE sala_id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, salaId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();   // COUNT siempre devuelve una fila
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al contar las sesiones de la sala " + salaId, e);
        }
    }

    private Sesion mapRow(ResultSet rs) throws SQLException {
        Sala sala = new Sala(rs.getInt("sa_id"), rs.getString("sa_nombre"), rs.getInt("sa_aforo"));

        return new Sesion(
                rs.getInt("id"),
                rs.getString("codigo"),
                rs.getString("pelicula"),
                sala,
                // getObject con el tipo: convierte DATE directamente a LocalDate
                rs.getObject("fecha", LocalDate.class),
                rs.getInt("vendidas")
        );
    }
}
