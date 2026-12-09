package cl.duoc.thelegendofdiscounts.repository;

import cl.duoc.thelegendofdiscounts.model.Videojuego;
import cl.duoc.thelegendofdiscounts.model.Multijugador;
import cl.duoc.thelegendofdiscounts.model.Individual;
import cl.duoc.thelegendofdiscounts.model.Proveedor;
import cl.duoc.thelegendofdiscounts.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class VideojuegoRepository {
    private Connection coneLocal;

    public VideojuegoRepository() {
    }

    //CRUD:

    public boolean agregarVideojuego(Videojuego v) throws SQLException{
        if (contarVideojuegosProveedor(v.getProveedor().getIdProveedor()) >=10){
            throw new IllegalArgumentException("El proveedor ha alcanzado el límite de 10 videojuegos");
        }
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                    INSERT INTO videojuego(codigo,nombre,precio,clasificacion,genero,plataforma,estado,fecha_lanzamiento,tiene_dlc,id_proveedor,tipo,modalidad,cantidad_jugadores,horas_juego,tipo_campana)
                    VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
                    """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setString(1, v.getCodigo());
            ps.setString(2, v.getNombre());
            ps.setDouble(3, v.getPrecio());
            ps.setString(4, v.getClasificacion());
            ps.setString(5, v.getGenero());
            ps.setString(6, v.getPlataforma());
            ps.setString(7, "Pendiente");
            ps.setDate(8, Date.valueOf(v.getFechaLanzamiento()));
            ps.setBoolean(9, v.isTieneDLC());
            ps.setInt(10,v.getProveedor().getIdProveedor());
            if (v instanceof Multijugador m) {
                ps.setString(11,"MULTIJUGADOR");
                ps.setString(12, m.getModalidad());
                ps.setInt(13, m.getCantidadJugadores());
                ps.setNull(14, Types.INTEGER);
                ps.setNull(15, Types.VARCHAR);
            } else if (v instanceof Individual i) {
                ps.setString(11,"INDIVIDUAL");
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                ps.setInt(14, i.getHorasJuego());
                ps.setString(15, i.getTipoCampana());
            }

            int i = ps.executeUpdate();
            if(i == 1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarVideojuego(Videojuego v) throws SQLException{
        Videojuego original = obtenerVideojuego(v.getCodigo());

        if(original==null){
            return false;
        }

        if(original.getProveedor().getIdProveedor()!=v.getProveedor().getIdProveedor()){
            if(contarVideojuegosProveedor(v.getProveedor().getIdProveedor())>=10){
                throw new IllegalArgumentException("El proveedor ha alcanzado el límite de 10 videojuegos");
            }
        }

        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                    UPDATE videojuego SET nombre=?,precio=?,clasificacion=?,genero=?,plataforma=?,estado=?,fecha_lanzamiento=?,tiene_dlc=?,id_proveedor=?,tipo=?,modalidad=?,cantidad_jugadores=?,horas_juego=?,tipo_campana=?
                    WHERE codigo=?;
                    """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setString(1, v.getNombre());
            ps.setDouble(2, v.getPrecio());
            ps.setString(3, v.getClasificacion());
            ps.setString(4, v.getGenero());
            ps.setString(5, v.getPlataforma());
            ps.setString(6, v.getEstado());
            ps.setDate(7, Date.valueOf(v.getFechaLanzamiento()));
            ps.setBoolean(8, v.isTieneDLC());
            ps.setInt(9,v.getProveedor().getIdProveedor());
            if (v instanceof Multijugador m) {
                ps.setString(10,"MULTIJUGADOR");
                ps.setString(11, m.getModalidad());
                ps.setInt(12, m.getCantidadJugadores());
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.VARCHAR);
            } else if (v instanceof Individual i) {
                ps.setString(10,"INDIVIDUAL");
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.INTEGER);
                ps.setInt(13, i.getHorasJuego());
                ps.setString(14, i.getTipoCampana());
            }
            ps.setString(15, v.getCodigo());

            int i = ps.executeUpdate();
            if(i == 1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarVideojuego(String codigo) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                    DELETE FROM videojuego WHERE codigo=?;
            """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);

            int i = ps.executeUpdate();
            if(i == 1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public Proveedor obtenerProveedor(int idProveedor) throws SQLException{
        Proveedor p = null;
        Connection coneProveedor = new Conexion().getCone();

        try {
            String sql = """
                    SELECT * FROM  proveedor WHERE id_proveedor=?;
                    """;
            PreparedStatement ps = coneProveedor.prepareStatement(sql);
            ps.setInt(1, idProveedor);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Proveedor(
                rs.getInt(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4),
                rs.getString(5),
                rs.getBoolean(6)
                );
            }

        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneProveedor.close();
        }
        return p;
    }

    public ArrayList<Videojuego> obtenerVideojuegos() throws SQLException{
        ArrayList<Videojuego> videojuego = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                        SELECT * FROM videojuego
                        """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Proveedor p = obtenerProveedor(rs.getInt(10));

                if (rs.getString(11).equals("MULTIJUGADOR")) {
                    Multijugador m = new Multijugador(
                            rs.getString(1),
                            rs.getString(2),
                            rs.getDouble(3),
                            rs.getString(4),
                            rs.getString(5),
                            rs.getString(6),
                            rs.getString(7),
                            rs.getDate(8).toLocalDate(),
                            rs.getBoolean(9),
                            p,
                            rs.getString(12),
                            rs.getInt(13)
                    );
                    videojuego.add(m);
                } else if (rs.getString(11).equals("INDIVIDUAL")) {
                    Individual i = new Individual(
                            rs.getString(1),
                            rs.getString(2),
                            rs.getDouble(3),
                            rs.getString(4),
                            rs.getString(5),
                            rs.getString(6),
                            rs.getString(7),
                            rs.getDate(8).toLocalDate(),
                            rs.getBoolean(9),
                            p,
                            rs.getInt(14),
                            rs.getString(15)
                    );
                    videojuego.add(i);
                }
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }
        return videojuego;
    }

    public Videojuego obtenerVideojuego(String codigo) throws SQLException{
        Videojuego v = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                    SELECT * FROM videojuego WHERE codigo=?;
            """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Proveedor p = obtenerProveedor(rs.getInt(10));

                if (rs.getString(11).equals("MULTIJUGADOR")) {
                    v = new Multijugador(
                            rs.getString(1),
                            rs.getString(2),
                            rs.getDouble(3),
                            rs.getString(4),
                            rs.getString(5),
                            rs.getString(6),
                            rs.getString(7),
                            rs.getDate(8).toLocalDate(),
                            rs.getBoolean(9),
                            p,
                            rs.getString(12),
                            rs.getInt(13)
                    );
                } else if (rs.getString(11).equals("INDIVIDUAL")) {
                    v = new Individual(
                            rs.getString(1),
                            rs.getString(2),
                            rs.getDouble(3),
                            rs.getString(4),
                            rs.getString(5),
                            rs.getString(6),
                            rs.getString(7),
                            rs.getDate(8).toLocalDate(),
                            rs.getBoolean(9),
                            p,
                            rs.getInt(14),
                            rs.getString(15)
                    );
                }
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }
        return v;
    }

    public ArrayList<Proveedor> obtenerProveedores() throws SQLException{
        ArrayList<Proveedor> proveedor = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                        SELECT * FROM proveedor;
            """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Proveedor p = new Proveedor(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getBoolean(6)
                );
                proveedor.add(p);
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        } finally {
            coneLocal.close();
        }
        return proveedor;
    }

    public int contarVideojuegosProveedor(int idProveedor) throws SQLException{
        int cantidad = 0;

        try {
            coneLocal = new Conexion().getCone();

            String sql = """
                    SELECT COUNT(*) FROM videojuego
                    WHERE id_proveedor=?;
                    """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, idProveedor);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cantidad = rs.getInt(1);
            }

        }catch (Exception ex){
            System.err.println( ex.getMessage() );
            throw new SQLException(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return cantidad;
    }
}
