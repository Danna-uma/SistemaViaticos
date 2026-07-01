package Presentacion;

import Datos.Conexion;
import Datos.Viatico;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils;

public class FrmViaticos extends javax.swing.JFrame {

    int idUsuario;

    public FrmViaticos(int idUsuario) {
        initComponents();
        this.idUsuario = idUsuario;
        this.setTitle("Registro de Viáticos");
        txtID.setEditable(false);
        cargarTabla();
        limpiarCampos();
        this.setLocationRelativeTo(null); // Centra la ventana
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cierra esta ventana
    }

    private void cargarTabla() {
        try {
            ResultSet rs = Conexion.listarViaticos();
            tblViatico.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    private void limpiarCampos() {
        try {
            txtID.setText(String.valueOf(Conexion.siguienteViatico()));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
        txtNombre.setText("");
        txtMonto.setText("");
        chkEstado.setSelected(true);
    }

    private void cargarCampos() {
        int fila = tblViatico.getSelectedRow();
        if (fila >= 0) {
            txtID.setText(tblViatico.getValueAt(fila, 0).toString());
            txtNombre.setText(tblViatico.getValueAt(fila, 1).toString());
            txtMonto.setText(tblViatico.getValueAt(fila, 2).toString());
            chkEstado.setSelected(tblViatico.getValueAt(fila, 3).toString().equals("true"));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblID = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblMonto = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        chkEstado = new javax.swing.JCheckBox();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblViatico = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitulo.setText("Registro de Viaticos");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 10, -1, -1));

        lblID.setText("ID");
        getContentPane().add(lblID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, -1, -1));

        txtID.setEditable(false);
        getContentPane().add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 120, 20));

        lblNombre.setText("Nombre/Categoría");
        getContentPane().add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 50, -1, -1));
        getContentPane().add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 140, 20));

        lblMonto.setText("Monto (₡)");
        getContentPane().add(lblMonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 50, -1, -1));
        getContentPane().add(txtMonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 70, 140, -1));

        chkEstado.setText("Activo");
        getContentPane().add(chkEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        btnNuevo.setBackground(new java.awt.Color(255, 204, 204));
        btnNuevo.setForeground(new java.awt.Color(51, 51, 51));
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        getContentPane().add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 90, -1));

        btnGuardar.setBackground(new java.awt.Color(255, 204, 204));
        btnGuardar.setForeground(new java.awt.Color(51, 51, 51));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 90, -1));

        btnEliminar.setBackground(new java.awt.Color(255, 204, 204));
        btnEliminar.setForeground(new java.awt.Color(51, 51, 51));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 130, 80, -1));

        btnCancelar.setBackground(new java.awt.Color(255, 204, 204));
        btnCancelar.setForeground(new java.awt.Color(51, 51, 51));
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 130, 90, -1));

        tblViatico.setModel(new javax.swing.table.DefaultTableModel(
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
        tblViatico.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblViaticoMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblViatico);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 420, 220));

        setBounds(0, 0, 471, 418);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            if (txtNombre.getText().isEmpty() || txtMonto.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }
            double monto;
            try {
                monto = Double.parseDouble(txtMonto.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El monto debe ser un número válido.");
                return;
            }
            Viatico via = new Viatico(
                    Integer.parseInt(txtID.getText()),
                    txtNombre.getText(),
                    monto,
                    chkEstado.isSelected()
            );
            int resultado = Conexion.insertarViatico(via);
            if (resultado > 0) {
                JOptionPane.showMessageDialog(this, "Viático guardado correctamente.");
                cargarTabla();
                limpiarCampos();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            if (tblViatico.getSelectedRow() < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un viático de la tabla.");
                return;
            }
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar este viático?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                int id = Integer.parseInt(txtID.getText());
                int resultado = Conexion.eliminarViatico(id);
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(this, "Viático eliminado correctamente.");
                    cargarTabla();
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

    private void tblViaticoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblViaticoMouseClicked
        cargarCampos();
    }//GEN-LAST:event_tblViaticoMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JCheckBox chkEstado;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblViatico;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
