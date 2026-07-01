package Presentacion;

import Datos.Conexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils;

public class FrmReportes extends javax.swing.JFrame {

    public FrmReportes() {
        initComponents();
        this.setTitle("Reportes");
        cargarEmpleados();
        cargarUsuarios();
        this.setLocationRelativeTo(null); // Centra la ventana
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cierra esta ventana
    }

    private void cargarEmpleados() {
        try {
            cmbEmpleadoR2.removeAllItems();
            ResultSet rs = Conexion.listarEmpleados();
            while (rs.next()) {
                cmbEmpleadoR2.addItem(rs.getInt("idEmpleado") + " - "
                        + rs.getString("Nombre") + " " + rs.getString("Apellido1"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    private void cargarUsuarios() {
        try {
            cmbUsuarioR3.removeAllItems();
            ResultSet rs = Conexion.listarUsuarios();
            while (rs.next()) {
                cmbUsuarioR3.addItem(rs.getInt("idUsuario") + " - "
                        + rs.getString("NombreCompleto"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabReportes = new javax.swing.JTabbedPane();
        pnlViaticosFecha = new javax.swing.JPanel();
        lblFechaInicioR1 = new javax.swing.JLabel();
        dcFechaInicioR1 = new com.toedter.calendar.JDateChooser();
        lblFechaFinR1 = new javax.swing.JLabel();
        dcFechaFinR1 = new com.toedter.calendar.JDateChooser();
        btnGenerarR1 = new javax.swing.JButton();
        lblTotalR1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReporte1 = new javax.swing.JTable();
        pnlViaticosEmpleado = new javax.swing.JPanel();
        lblEmpleadoR2 = new javax.swing.JLabel();
        cmbEmpleadoR2 = new javax.swing.JComboBox<>();
        btnGenerarR2 = new javax.swing.JButton();
        lblTotalR2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblReporte2 = new javax.swing.JTable();
        pnlBitacora = new javax.swing.JPanel();
        lblUsuarioR3 = new javax.swing.JLabel();
        cmbUsuarioR3 = new javax.swing.JComboBox<>();
        lblFechaInicioR3 = new javax.swing.JLabel();
        dcFechaInicioR3 = new com.toedter.calendar.JDateChooser();
        dcFechaFinR3 = new com.toedter.calendar.JDateChooser();
        lblFechaFinR3 = new javax.swing.JLabel();
        btnGenerarR3 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblReporte3 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        pnlViaticosFecha.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblFechaInicioR1.setText("Fecha Inicio");
        pnlViaticosFecha.add(lblFechaInicioR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));
        pnlViaticosFecha.add(dcFechaInicioR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 130, -1));

        lblFechaFinR1.setText("Fecha Fin");
        pnlViaticosFecha.add(lblFechaFinR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, -1, -1));
        pnlViaticosFecha.add(dcFechaFinR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, 120, -1));

        btnGenerarR1.setBackground(new java.awt.Color(102, 153, 255));
        btnGenerarR1.setForeground(new java.awt.Color(51, 51, 51));
        btnGenerarR1.setText("Generar reporte");
        btnGenerarR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarR1ActionPerformed(evt);
            }
        });
        pnlViaticosFecha.add(btnGenerarR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, -1, -1));

        lblTotalR1.setText("Total: ₡0.00");
        pnlViaticosFecha.add(lblTotalR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 40, 90, 20));

        tblReporte1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblReporte1);

        pnlViaticosFecha.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 570, 250));

        tabReportes.addTab("Viaticos por fecha", pnlViaticosFecha);

        pnlViaticosEmpleado.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEmpleadoR2.setText("Empleado");
        pnlViaticosEmpleado.add(lblEmpleadoR2, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 19, -1, -1));

        pnlViaticosEmpleado.add(cmbEmpleadoR2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 190, -1));

        btnGenerarR2.setBackground(new java.awt.Color(204, 255, 102));
        btnGenerarR2.setForeground(new java.awt.Color(51, 51, 51));
        btnGenerarR2.setText("Generar reporte");
        btnGenerarR2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarR2ActionPerformed(evt);
            }
        });
        pnlViaticosEmpleado.add(btnGenerarR2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 40, -1, -1));

        lblTotalR2.setText("Total: ₡0.00");
        pnlViaticosEmpleado.add(lblTotalR2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 40, 80, 20));

        tblReporte2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblReporte2);

        pnlViaticosEmpleado.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 570, 260));

        tabReportes.addTab("Viaticos por empleado", pnlViaticosEmpleado);

        pnlBitacora.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblUsuarioR3.setText("Usuario");
        pnlBitacora.add(lblUsuarioR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        pnlBitacora.add(cmbUsuarioR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 160, 20));

        lblFechaInicioR3.setText("Fecha Inicio");
        pnlBitacora.add(lblFechaInicioR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, -1, -1));
        pnlBitacora.add(dcFechaInicioR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, 130, -1));
        pnlBitacora.add(dcFechaFinR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 40, 130, -1));

        lblFechaFinR3.setText("Fecha Fin");
        pnlBitacora.add(lblFechaFinR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 20, -1, -1));

        btnGenerarR3.setBackground(new java.awt.Color(153, 153, 255));
        btnGenerarR3.setForeground(new java.awt.Color(51, 51, 51));
        btnGenerarR3.setText("Generar reporte");
        btnGenerarR3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarR3ActionPerformed(evt);
            }
        });
        pnlBitacora.add(btnGenerarR3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 40, -1, -1));

        tblReporte3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tblReporte3);

        pnlBitacora.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 570, 260));

        tabReportes.addTab("Bitacora", pnlBitacora);

        getContentPane().add(tabReportes, java.awt.BorderLayout.CENTER);

        setSize(new java.awt.Dimension(623, 387));
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarR1ActionPerformed
        try {
            if (dcFechaInicioR1.getDate() == null || dcFechaFinR1.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione el rango de fechas.");
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String fechaInicio = sdf.format(dcFechaInicioR1.getDate());
            String fechaFin = sdf.format(dcFechaFinR1.getDate());
            ResultSet rs = Conexion.reporteViaticosEmpleados(fechaInicio, fechaFin);
            tblReporte1.setModel(DbUtils.resultSetToTableModel(rs));
            double total = 0;
            for (int i = 0; i < tblReporte1.getRowCount(); i++) {
                total += Double.parseDouble(tblReporte1.getValueAt(i, 2).toString());
            }
            lblTotalR1.setText("Total: ₡" + total);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnGenerarR1ActionPerformed

    private void btnGenerarR2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarR2ActionPerformed
        try {
            if (cmbEmpleadoR2.getSelectedIndex() < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un empleado.");
                return;
            }
            String seleccionado = cmbEmpleadoR2.getSelectedItem().toString();
            int idEmpleado = Integer.parseInt(seleccionado.split(" - ")[0]);
            ResultSet rs = Conexion.reportePorEmpleado(idEmpleado);
            tblReporte2.setModel(DbUtils.resultSetToTableModel(rs));
            double total = 0;
            for (int i = 0; i < tblReporte2.getRowCount(); i++) {
                total += Double.parseDouble(tblReporte2.getValueAt(i, 3).toString());
            }
            lblTotalR2.setText("Total: ₡" + total);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnGenerarR2ActionPerformed

    private void btnGenerarR3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarR3ActionPerformed
       try {
            if (cmbUsuarioR3.getSelectedIndex() < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario.");
                return;
            }
            if (dcFechaInicioR3.getDate() == null || dcFechaFinR3.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione el rango de fechas.");
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String fechaInicio = sdf.format(dcFechaInicioR3.getDate());
            String fechaFin = sdf.format(dcFechaFinR3.getDate());
            String seleccionado = cmbUsuarioR3.getSelectedItem().toString();
            int idUsuario = Integer.parseInt(seleccionado.split(" - ")[0]);
            ResultSet rs = Conexion.reporteBitacora(idUsuario, fechaInicio, fechaFin);
            tblReporte3.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnGenerarR3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerarR1;
    private javax.swing.JButton btnGenerarR2;
    private javax.swing.JButton btnGenerarR3;
    private javax.swing.JComboBox<String> cmbEmpleadoR2;
    private javax.swing.JComboBox<String> cmbUsuarioR3;
    private com.toedter.calendar.JDateChooser dcFechaFinR1;
    private com.toedter.calendar.JDateChooser dcFechaFinR3;
    private com.toedter.calendar.JDateChooser dcFechaInicioR1;
    private com.toedter.calendar.JDateChooser dcFechaInicioR3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblEmpleadoR2;
    private javax.swing.JLabel lblFechaFinR1;
    private javax.swing.JLabel lblFechaFinR3;
    private javax.swing.JLabel lblFechaInicioR1;
    private javax.swing.JLabel lblFechaInicioR3;
    private javax.swing.JLabel lblTotalR1;
    private javax.swing.JLabel lblTotalR2;
    private javax.swing.JLabel lblUsuarioR3;
    private javax.swing.JPanel pnlBitacora;
    private javax.swing.JPanel pnlViaticosEmpleado;
    private javax.swing.JPanel pnlViaticosFecha;
    private javax.swing.JTabbedPane tabReportes;
    private javax.swing.JTable tblReporte1;
    private javax.swing.JTable tblReporte2;
    private javax.swing.JTable tblReporte3;
    // End of variables declaration//GEN-END:variables
}
