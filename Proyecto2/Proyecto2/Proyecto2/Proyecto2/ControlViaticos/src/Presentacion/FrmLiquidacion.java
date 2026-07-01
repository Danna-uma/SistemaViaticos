package Presentacion;

import Datos.Conexion;
import Datos.DetalleLiquidacion;
import Datos.Liquidacion;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmLiquidacion extends javax.swing.JFrame {

    int idUsuario;
    ArrayList<DetalleLiquidacion> listaDetalle = new ArrayList<>();
    ArrayList<Double> listaMontos = new ArrayList<>();
    ArrayList<String> listaNombres = new ArrayList<>();

    public FrmLiquidacion(int idUsuario) {
        initComponents();
        this.idUsuario = idUsuario;
        this.setTitle("Liquidación de Viáticos");
        txtID.setEditable(false);
        txtMontoTotal.setEditable(false);
        txtMontoViatico.setEditable(false);
        cargarEmpleados();
        cargarViaticos();
        limpiarCampos();
        this.setLocationRelativeTo(null); // Centra la ventana
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cierra esta ventana
        

        txtHoraSalida.setText("HH:mm");
        txtHoraSalida.setForeground(java.awt.Color.GRAY);
        txtHoraLlegada.setText("HH:mm");
        txtHoraLlegada.setForeground(java.awt.Color.GRAY);

        txtHoraSalida.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtHoraSalida.getText().equals("HH:mm")) {
                    txtHoraSalida.setText("");
                    txtHoraSalida.setForeground(java.awt.Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtHoraSalida.getText().isEmpty()) {
                    txtHoraSalida.setText("HH:mm");
                    txtHoraSalida.setForeground(java.awt.Color.GRAY);
                }
            }
        });

        txtHoraLlegada.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtHoraLlegada.getText().equals("HH:mm")) {
                    txtHoraLlegada.setText("");
                    txtHoraLlegada.setForeground(java.awt.Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                if (txtHoraLlegada.getText().isEmpty()) {
                    txtHoraLlegada.setText("HH:mm");
                    txtHoraLlegada.setForeground(java.awt.Color.GRAY);
                }
            }
        });

        cmbViatico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbViaticoActionPerformed(evt);
            }
        });
    }

    private void cargarEmpleados() {
        try {
            cmbEmpleado.removeAllItems();
            ResultSet rs = Conexion.listarEmpleados();
            while (rs.next()) {
                if (rs.getBoolean("Estado")) {
                    cmbEmpleado.addItem(rs.getInt("idEmpleado") + " - "
                            + rs.getString("Nombre") + " " + rs.getString("Apellido1"));
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    private void cargarViaticos() {
        try {
            cmbViatico.removeAllItems();
            listaMontos.clear();
            listaNombres.clear();
            ResultSet rs = Conexion.listarViaticos();
            while (rs.next()) {
                if (rs.getBoolean("Estado")) {
                    cmbViatico.addItem(rs.getString("Nombre") + " - ₡" + rs.getDouble("Monto"));
                    listaMontos.add(rs.getDouble("Monto"));
                    listaNombres.add(rs.getString("Nombre"));
                }
            }
            if (cmbViatico.getItemCount() > 0) {
                txtMontoViatico.setText(String.valueOf(listaMontos.get(0)));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    private void cmbViaticoActionPerformed(java.awt.event.ActionEvent evt) {
        int idx = cmbViatico.getSelectedIndex();
        if (idx >= 0 && idx < listaMontos.size()) {
            txtMontoViatico.setText(String.valueOf(listaMontos.get(idx)));
        }
    }

    private void limpiarCampos() {
        try {
            txtID.setText(String.valueOf(Conexion.siguienteLiquidacion()));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
        dcFechaInicial.setDate(null);
        dcFechaFinal.setDate(null);
        txtHoraSalida.setText("HH:mm");
        txtHoraSalida.setForeground(java.awt.Color.GRAY);
        txtHoraLlegada.setText("HH:mm");
        txtHoraLlegada.setForeground(java.awt.Color.GRAY);
        txtJustificacion.setText("");
        txtMontoTotal.setText("0.0");
        listaDetalle.clear();
        limpiarTablaDetalle();
    }

    private void limpiarTablaDetalle() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Viático", "Monto (₡)"}
        );
        tblDetalle.setModel(model);
    }

    private void actualizarTablaDetalle() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Viático", "Monto (₡)"}
        );
        double total = 0;
        for (int i = 0; i < listaDetalle.size(); i++) {
            model.addRow(new Object[]{
                listaDetalle.get(i).getNombreViatico(),
                listaDetalle.get(i).getMonto()
            });
            total += listaDetalle.get(i).getMonto();
        }
        tblDetalle.setModel(model);
        txtMontoTotal.setText(String.valueOf(total));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        panelEncabezado = new javax.swing.JPanel();
        lblID = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        lblEmpleado = new javax.swing.JLabel();
        cmbEmpleado = new javax.swing.JComboBox<>();
        lblMontoTotal = new javax.swing.JLabel();
        txtMontoTotal = new javax.swing.JTextField();
        lblFechaInicial = new javax.swing.JLabel();
        dcFechaInicial = new com.toedter.calendar.JDateChooser();
        lblFechaFinal = new javax.swing.JLabel();
        dcFechaFinal = new com.toedter.calendar.JDateChooser();
        lblHoraSalida = new javax.swing.JLabel();
        txtHoraSalida = new javax.swing.JTextField();
        lblHoraLlegada = new javax.swing.JLabel();
        txtHoraLlegada = new javax.swing.JTextField();
        lblJustificacion = new javax.swing.JLabel();
        txtJustificacion = new javax.swing.JTextField();
        panelDetalle = new javax.swing.JPanel();
        lblViatico = new javax.swing.JLabel();
        cmbViatico = new javax.swing.JComboBox<>();
        lblMonto = new javax.swing.JLabel();
        txtMontoViatico = new javax.swing.JTextField();
        btnAgregarDetalle = new javax.swing.JButton();
        btnQuitarDetalle = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDetalle = new javax.swing.JTable();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitulo.setText("Liquidación Viaticos");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, -1, -1));

        panelEncabezado.setBorder(javax.swing.BorderFactory.createTitledBorder("Encabezado (Maestro)"));
        panelEncabezado.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblID.setText("ID");
        panelEncabezado.add(lblID, new org.netbeans.lib.awtextra.AbsoluteConstraints(11, 24, -1, -1));

        txtID.setEditable(false);
        panelEncabezado.add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 140, -1));

        lblEmpleado.setText("Empleado");
        panelEncabezado.add(lblEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, -1, -1));

        panelEncabezado.add(cmbEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 40, 160, -1));

        lblMontoTotal.setText("Monto total (₡)");
        panelEncabezado.add(lblMontoTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, -1, -1));

        txtMontoTotal.setEditable(false);
        panelEncabezado.add(txtMontoTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, 150, -1));

        lblFechaInicial.setText("Fecha inicial");
        panelEncabezado.add(lblFechaInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));
        panelEncabezado.add(dcFechaInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 140, -1));

        lblFechaFinal.setText("Fecha Final");
        panelEncabezado.add(lblFechaFinal, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 70, -1, -1));
        panelEncabezado.add(dcFechaFinal, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 90, 160, -1));

        lblHoraSalida.setText("Hora salida");
        panelEncabezado.add(lblHoraSalida, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 70, -1, -1));

        txtHoraSalida.setToolTipText("HH:mm");
        txtHoraSalida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHoraSalidaActionPerformed(evt);
            }
        });
        panelEncabezado.add(txtHoraSalida, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 90, 150, -1));

        lblHoraLlegada.setText("Hora llegada");
        panelEncabezado.add(lblHoraLlegada, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        txtHoraLlegada.setToolTipText("HH:mm");
        panelEncabezado.add(txtHoraLlegada, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 140, -1));

        lblJustificacion.setText("Justificación");
        panelEncabezado.add(lblJustificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 120, -1, -1));
        panelEncabezado.add(txtJustificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, 320, -1));

        getContentPane().add(panelEncabezado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 500, 180));

        panelDetalle.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalles (Viáticos aplicables)"));
        panelDetalle.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblViatico.setText("Viático");
        panelDetalle.add(lblViatico, new org.netbeans.lib.awtextra.AbsoluteConstraints(11, 24, -1, -1));

        panelDetalle.add(cmbViatico, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 160, -1));

        lblMonto.setText("Monto");
        panelDetalle.add(lblMonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, -1, -1));

        txtMontoViatico.setEditable(false);
        panelDetalle.add(txtMontoViatico, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, 140, -1));

        btnAgregarDetalle.setBackground(new java.awt.Color(0, 204, 204));
        btnAgregarDetalle.setForeground(new java.awt.Color(51, 51, 51));
        btnAgregarDetalle.setText("+Agregar");
        btnAgregarDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarDetalleActionPerformed(evt);
            }
        });
        panelDetalle.add(btnAgregarDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, -1, -1));

        btnQuitarDetalle.setBackground(new java.awt.Color(0, 204, 204));
        btnQuitarDetalle.setForeground(new java.awt.Color(51, 51, 51));
        btnQuitarDetalle.setText("- Quitar");
        btnQuitarDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarDetalleActionPerformed(evt);
            }
        });
        panelDetalle.add(btnQuitarDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 40, -1, -1));

        tblDetalle.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblDetalle);

        panelDetalle.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 480, 210));

        btnNuevo.setBackground(new java.awt.Color(0, 204, 204));
        btnNuevo.setForeground(new java.awt.Color(51, 51, 51));
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        panelDetalle.add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 120, -1));

        btnGuardar.setBackground(new java.awt.Color(0, 204, 204));
        btnGuardar.setForeground(new java.awt.Color(51, 51, 51));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panelDetalle.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 290, 120, -1));

        btnEliminar.setBackground(new java.awt.Color(0, 204, 204));
        btnEliminar.setForeground(new java.awt.Color(51, 51, 51));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        panelDetalle.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 290, 110, -1));

        btnCancelar.setBackground(new java.awt.Color(0, 204, 204));
        btnCancelar.setForeground(new java.awt.Color(51, 51, 51));
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        panelDetalle.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, 100, -1));

        getContentPane().add(panelDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 500, 330));

        setBounds(0, 0, 551, 604);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarDetalleActionPerformed
        try {
            int idx = cmbViatico.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un viático.");
                return;
            }
            String horaSalida = txtHoraSalida.getText().trim();
            String horaLlegada = txtHoraLlegada.getText().trim();
            if (horaSalida.equals("HH:mm") || horaLlegada.equals("HH:mm")
                    || horaSalida.isEmpty() || horaLlegada.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese hora de salida y llegada primero.");
                return;
            }
            String[] partesSalida = horaSalida.split(":");
            String[] partesLlegada = horaLlegada.split(":");
            int hSalida = Integer.parseInt(partesSalida[0]);
            int mSalida = Integer.parseInt(partesSalida[1]);
            int hLlegada = Integer.parseInt(partesLlegada[0]);
            int mLlegada = Integer.parseInt(partesLlegada[1]);
            String nombreViatico = listaNombres.get(idx);
            boolean aplica = false;
            if (nombreViatico.equals("Desayuno")) {
                aplica = (hSalida < 7 || (hSalida == 7 && mSalida == 0))
                        && (hLlegada > 10 || (hLlegada == 10 && mLlegada == 0));
            } else if (nombreViatico.equals("Almuerzo")) {
                aplica = (hSalida < 10 || (hSalida == 10 && mSalida == 0))
                        && (hLlegada > 14 || (hLlegada == 14 && mLlegada == 0));
            } else if (nombreViatico.equals("Cena")) {
                aplica = (hSalida < 16 || (hSalida == 16 && mSalida == 0))
                        && (hLlegada > 20 || (hLlegada == 20 && mLlegada == 0));
            }else {
                aplica = true; // transporte, medicina, etc.
            }
            if (!aplica) {
                JOptionPane.showMessageDialog(this,
                        "El viático " + nombreViatico + " no aplica para ese horario.");
                return;
            }
            double monto = listaMontos.get(idx);
            int idLiq = Integer.parseInt(txtID.getText());
            DetalleLiquidacion det = new DetalleLiquidacion(idLiq, idx + 1, monto, nombreViatico);
            listaDetalle.add(det);
            actualizarTablaDetalle();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAgregarDetalleActionPerformed

    private void btnQuitarDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarDetalleActionPerformed
        int fila = tblDetalle.getSelectedRow();
        if (fila >= 0) {
            listaDetalle.remove(fila);
            actualizarTablaDetalle();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un viático de la tabla para quitar.");
        }
    }//GEN-LAST:event_btnQuitarDetalleActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            if (dcFechaInicial.getDate() == null || dcFechaFinal.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione las fechas.");
                return;
            }
            if (txtHoraSalida.getText().equals("HH:mm") || txtHoraLlegada.getText().equals("HH:mm")) {
                JOptionPane.showMessageDialog(this, "Ingrese las horas de salida y llegada.");
                return;
            }
            if (txtJustificacion.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese la justificación.");
                return;
            }
            if (listaDetalle.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Agregue al menos un viático al detalle.");
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String fechaInicial = sdf.format(dcFechaInicial.getDate());
            String fechaFinal = sdf.format(dcFechaFinal.getDate());
            String empleadoSeleccionado = cmbEmpleado.getSelectedItem().toString();
            int idEmpleado = Integer.parseInt(empleadoSeleccionado.split(" - ")[0]);
            double montoTotal = Double.parseDouble(txtMontoTotal.getText());
            Liquidacion liq = new Liquidacion(
                    Integer.parseInt(txtID.getText()),
                    idEmpleado,
                    fechaInicial,
                    fechaFinal,
                    txtHoraSalida.getText(),
                    txtHoraLlegada.getText(),
                    txtJustificacion.getText(),
                    montoTotal
            );
            int resultado = Conexion.insertarLiquidacion(liq);
            if (resultado > 0) {
                for (DetalleLiquidacion det : listaDetalle) {
                    Conexion.insertarDetalle(det);
                }
                JOptionPane.showMessageDialog(this, "Liquidación guardada correctamente.");
                limpiarCampos();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int id = Integer.parseInt(txtID.getText());
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar esta liquidación?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                int resultado = Conexion.eliminarLiquidacion(id);
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(this, "Liquidación eliminada correctamente.");
                    limpiarCampos();
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void txtHoraSalidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoraSalidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoraSalidaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarDetalle;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitarDetalle;
    private javax.swing.JComboBox<String> cmbEmpleado;
    private javax.swing.JComboBox<String> cmbViatico;
    private com.toedter.calendar.JDateChooser dcFechaFinal;
    private com.toedter.calendar.JDateChooser dcFechaInicial;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEmpleado;
    private javax.swing.JLabel lblFechaFinal;
    private javax.swing.JLabel lblFechaInicial;
    private javax.swing.JLabel lblHoraLlegada;
    private javax.swing.JLabel lblHoraSalida;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblJustificacion;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JLabel lblMontoTotal;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblViatico;
    private javax.swing.JPanel panelDetalle;
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JTable tblDetalle;
    private javax.swing.JTextField txtHoraLlegada;
    private javax.swing.JTextField txtHoraSalida;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtJustificacion;
    private javax.swing.JTextField txtMontoTotal;
    private javax.swing.JTextField txtMontoViatico;
    // End of variables declaration//GEN-END:variables
}
