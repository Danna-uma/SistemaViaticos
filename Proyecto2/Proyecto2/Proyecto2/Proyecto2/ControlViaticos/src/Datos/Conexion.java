package Datos;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Conexion {

    public Conexion() {
    }

    public static Connection getConexion() throws SQLException {
        String cadenaConexion = "jdbc:sqlserver://localhost:1433;"
                + "database=ControlViaticos;"
                + "user=sa;"
                + "password=070522;"
                + "encrypt=true;"
                + "trustServerCertificate=true";
        try {
            Connection con = DriverManager.getConnection(cadenaConexion);
            return con;
        } catch (SQLServerException ex) {
            JOptionPane.showMessageDialog(null, ex.toString());
            return null;
        }
    }

    // ===================== SESION =====================
    public static void actualizarSesion(int idUsuario) throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            sql.executeUpdate("Update SesionActiva Set idUsuario = " + idUsuario);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    // ===================== USUARIO =====================
    public static int siguienteUsuario() throws SQLException {
        int resultado = 1;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select Max(idUsuario) as id From Usuario";
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = (rs.getInt("id")) + 1;
            }
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return resultado;
    }

    public static int buscarUsuario(int id) throws SQLException {
        int resultado = 0;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idUsuario From Usuario Where idUsuario = " + id;
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = rs.getInt(1);
            }
        } catch (SQLServerException e) {
        }
        return resultado;
    }

    public static int insertarUsuario(Usuario usu) throws SQLException {
        int filasAfectadas = 0;
        int existe = buscarUsuario(usu.getIdUsuario());
        int estado = usu.isEstado() ? 1 : 0;
        String consulta = "";
        if (existe == 0) {
            consulta = "Insert into Usuario values("
                    + usu.getIdUsuario() + ", "
                    + "'" + usu.getIdentificacion() + "', "
                    + "'" + usu.getNombreCompleto() + "', "
                    + "'" + usu.getNombreUsuario() + "', "
                    + "'" + usu.getClave() + "', "
                    + "'" + usu.getTipoUsuario() + "', "
                    + estado + ")";
        } else {
            consulta = "Update Usuario Set "
                    + "Identificacion = '" + usu.getIdentificacion() + "', "
                    + "NombreCompleto = '" + usu.getNombreCompleto() + "', "
                    + "NombreUsuario = '" + usu.getNombreUsuario() + "', "
                    + "Clave = '" + usu.getClave() + "', "
                    + "TipoUsuario = '" + usu.getTipoUsuario() + "', "
                    + "Estado = " + estado
                    + " Where idUsuario = " + usu.getIdUsuario();
        }
        Statement sql = (Statement) Conexion.getConexion().createStatement();
        filasAfectadas = sql.executeUpdate(consulta);
        return filasAfectadas;
    }

    public static int eliminarUsuario(int id) throws SQLException {
        int filasAfectadas = 0;
        try {
            String consulta = "Delete From Usuario Where idUsuario = " + id;
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            filasAfectadas = sql.executeUpdate(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return filasAfectadas;
    }

    public static ResultSet listarUsuarios() throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idUsuario, Identificacion, NombreCompleto, "
                    + "NombreUsuario, TipoUsuario, Estado From Usuario";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    public static ResultSet validarLogin(String nombreUsuario, String clave) throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idUsuario, NombreCompleto, TipoUsuario, Estado "
                    + "From Usuario "
                    + "Where NombreUsuario = '" + nombreUsuario + "' "
                    + "And Clave = '" + clave + "'";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    // ===================== EMPLEADO =====================
    public static int siguienteEmpleado() throws SQLException {
        int resultado = 1;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select Max(idEmpleado) as id From Empleado";
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = (rs.getInt("id")) + 1;
            }
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return resultado;
    }

    public static int buscarEmpleado(int id) throws SQLException {
        int resultado = 0;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idEmpleado From Empleado Where idEmpleado = " + id;
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = rs.getInt(1);
            }
        } catch (SQLServerException e) {
        }
        return resultado;
    }

    public static int insertarEmpleado(Empleado emp) throws SQLException {
        int filasAfectadas = 0;
        int existe = buscarEmpleado(emp.getIdEmpleado());
        int estado = emp.isEstado() ? 1 : 0;
        String consulta = "";
        if (existe == 0) {
            consulta = "Insert into Empleado values("
                    + emp.getIdEmpleado() + ", "
                    + "'" + emp.getCedula() + "', "
                    + "'" + emp.getNombre() + "', "
                    + "'" + emp.getApellido1() + "', "
                    + "'" + emp.getApellido2() + "', "
                    + "'" + emp.getTelefono() + "', "
                    + "'" + emp.getDireccion() + "', "
                    + estado + ")";
        } else {
            consulta = "Update Empleado Set "
                    + "Cedula = '" + emp.getCedula() + "', "
                    + "Nombre = '" + emp.getNombre() + "', "
                    + "Apellido1 = '" + emp.getApellido1() + "', "
                    + "Apellido2 = '" + emp.getApellido2() + "', "
                    + "Telefono = '" + emp.getTelefono() + "', "
                    + "Direccion = '" + emp.getDireccion() + "', "
                    + "Estado = " + estado
                    + " Where idEmpleado = " + emp.getIdEmpleado();
        }
        Statement sql = (Statement) Conexion.getConexion().createStatement();
        filasAfectadas = sql.executeUpdate(consulta);
        return filasAfectadas;
    }

    public static int eliminarEmpleado(int id) throws SQLException {
        int filasAfectadas = 0;
        try {
            String consulta = "Delete From Empleado Where idEmpleado = " + id;
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            filasAfectadas = sql.executeUpdate(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return filasAfectadas;
    }

    public static ResultSet listarEmpleados() throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idEmpleado, Cedula, Nombre, Apellido1, "
                    + "Apellido2, Telefono, Direccion, Estado From Empleado";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    // ===================== VIATICO =====================
    public static int siguienteViatico() throws SQLException {
        int resultado = 1;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select Max(idViatico) as id From Viatico";
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = (rs.getInt("id")) + 1;
            }
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return resultado;
    }

    public static int buscarViatico(int id) throws SQLException {
        int resultado = 0;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idViatico From Viatico Where idViatico = " + id;
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = rs.getInt(1);
            }
        } catch (SQLServerException e) {
        }
        return resultado;
    }

    public static int insertarViatico(Viatico via) throws SQLException {
        int filasAfectadas = 0;
        int existe = buscarViatico(via.getIdViatico());
        int estado = via.isEstado() ? 1 : 0;
        String consulta = "";
        if (existe == 0) {
            consulta = "Insert into Viatico values("
                    + via.getIdViatico() + ", "
                    + "'" + via.getNombre() + "', "
                    + via.getMonto() + ", "
                    + estado + ")";
        } else {
            consulta = "Update Viatico Set "
                    + "Nombre = '" + via.getNombre() + "', "
                    + "Monto = " + via.getMonto() + ", "
                    + "Estado = " + estado
                    + " Where idViatico = " + via.getIdViatico();
        }
        Statement sql = (Statement) Conexion.getConexion().createStatement();
        filasAfectadas = sql.executeUpdate(consulta);
        return filasAfectadas;
    }

    public static int eliminarViatico(int id) throws SQLException {
        int filasAfectadas = 0;
        try {
            String consulta = "Delete From Viatico Where idViatico = " + id;
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            filasAfectadas = sql.executeUpdate(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return filasAfectadas;
    }

    public static ResultSet listarViaticos() throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select idViatico, Nombre, Monto, Estado From Viatico";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    // ===================== LIQUIDACION =====================
    public static int siguienteLiquidacion() throws SQLException {
        int resultado = 1;
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select Max(idLiquidacion) as id From Liquidacion";
            ResultSet rs = sql.executeQuery(consulta);
            while (rs.next()) {
                resultado = (rs.getInt("id")) + 1;
            }
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return resultado;
    }

    public static int insertarLiquidacion(Liquidacion liq) throws SQLException {
        int filasAfectadas = 0;
        try {
            String consulta = "Insert into Liquidacion values("
                    + liq.getIdLiquidacion() + ", "
                    + liq.getIdEmpleado() + ", "
                    + "'" + liq.getFechaInicial() + "', "
                    + "'" + liq.getFechaFinal() + "', "
                    + "'" + liq.getHoraSalida() + "', "
                    + "'" + liq.getHoraLlegada() + "', "
                    + "'" + liq.getJustificacion() + "', "
                    + liq.getMontoTotal() + ")";
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            filasAfectadas = sql.executeUpdate(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return filasAfectadas;
    }

    public static int eliminarLiquidacion(int id) throws SQLException {
        int filasAfectadas = 0;
        try {
            String consulta = "Delete From DetalleLiquidacion Where idLiquidacion = " + id;
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            sql.executeUpdate(consulta);
            consulta = "Delete From Liquidacion Where idLiquidacion = " + id;
            filasAfectadas = sql.executeUpdate(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return filasAfectadas;
    }

    public static ResultSet listarLiquidaciones() throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select L.idLiquidacion, E.Nombre + ' ' + E.Apellido1 as Empleado, "
                    + "L.FechaInicial, L.FechaFinal, L.HoraSalida, L.HoraLlegada, "
                    + "L.Justificacion, L.MontoTotal "
                    + "From Liquidacion L "
                    + "Inner Join Empleado E On L.idEmpleado = E.idEmpleado";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    // ===================== DETALLE LIQUIDACION =====================
    public static int insertarDetalle(DetalleLiquidacion det) throws SQLException {
        int filasAfectadas = 0;
        try {
            String consulta = "Insert into DetalleLiquidacion values("
                    + det.getIdLiquidacion() + ", "
                    + det.getIdViatico() + ", "
                    + det.getMonto() + ")";
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            filasAfectadas = sql.executeUpdate(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return filasAfectadas;
    }

    public static ResultSet listarDetalle(int idLiquidacion) throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select V.Nombre as Viatico, D.Monto "
                    + "From DetalleLiquidacion D "
                    + "Inner Join Viatico V On D.idViatico = V.idViatico "
                    + "Where D.idLiquidacion = " + idLiquidacion;
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    // ===================== CARGA INICIAL =====================
    public static void cargaInicial() throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String verificar = "Select Count(*) as total From Viatico";
            ResultSet rs = sql.executeQuery(verificar);
            rs.next();
            if (rs.getInt("total") == 0) {
                sql.executeUpdate("Insert into Viatico values(1, 'Desayuno', 3000, 1)");
                sql.executeUpdate("Insert into Viatico values(2, 'Almuerzo', 5000, 1)");
                sql.executeUpdate("Insert into Viatico values(3, 'Cena', 5000, 1)");
            }
            String verificarUsu = "Select Count(*) as total From Usuario";
            ResultSet rs2 = sql.executeQuery(verificarUsu);
            rs2.next();
            if (rs2.getInt("total") == 0) {
                sql.executeUpdate("Insert into Usuario values(1, '000000000', "
                        + "'Administrador', 'admin', 'admin123', 'Administrador', 1)");
            }
            JOptionPane.showMessageDialog(null, "Carga inicial completada correctamente.");
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    // ===================== REPORTES =====================
    public static ResultSet reporteViaticosEmpleados(String fechaInicio, String fechaFin) throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select E.Nombre + ' ' + E.Apellido1 as Empleado, "
                    + "V.Nombre as Viatico, D.Monto, "
                    + "L.FechaInicial, L.FechaFinal "
                    + "From DetalleLiquidacion D "
                    + "Inner Join Liquidacion L On D.idLiquidacion = L.idLiquidacion "
                    + "Inner Join Empleado E On L.idEmpleado = E.idEmpleado "
                    + "Inner Join Viatico V On D.idViatico = V.idViatico "
                    + "Where L.FechaInicial >= '" + fechaInicio + "' "
                    + "And L.FechaFinal <= '" + fechaFin + "' "
                    + "Order By E.Nombre";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    public static ResultSet reportePorEmpleado(int idEmpleado) throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select V.Nombre as Viatico, L.FechaInicial, "
                    + "L.FechaFinal, D.Monto "
                    + "From DetalleLiquidacion D "
                    + "Inner Join Liquidacion L On D.idLiquidacion = L.idLiquidacion "
                    + "Inner Join Viatico V On D.idViatico = V.idViatico "
                    + "Where L.idEmpleado = " + idEmpleado
                    + " Order By L.FechaInicial";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }

    public static ResultSet reporteBitacora(int idUsuario, String fechaInicio, String fechaFin) throws SQLException {
        try {
            Statement sql = (Statement) Conexion.getConexion().createStatement();
            String consulta = "Select U.NombreCompleto as Usuario, B.Fecha, "
                    + "B.Seccion, B.Movimiento "
                    + "From Bitacora B "
                    + "Inner Join Usuario U On B.idUsuario = U.idUsuario "
                    + "Where B.idUsuario = " + idUsuario + " "
                    + "And B.Fecha >= '" + fechaInicio + "' "
                    + "And B.Fecha <= '" + fechaFin + "' "
                    + "Order By B.Fecha";
            return sql.executeQuery(consulta);
        } catch (SQLServerException e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
        return null;
    }
}
