package Presentacion;

import Datos.Conexion;
import Datos.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils;

public class FrmUsuarios extends javax.swing.JFrame {

    int idUsuario;

    public FrmUsuarios(int idUsuario) {
        initComponents();
        this.idUsuario = idUsuario;
        this.setTitle("Registro de Usuarios");
        txtID.setEditable(false);
        cargarTabla();
        limpiarCampos();
        this.setLocationRelativeTo(null); // Centra la ventana
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cierra esta ventana
    }

    private void cargarTabla() {
        try {
            ResultSet rs = Conexion.listarUsuarios();
            tblUsuarios.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    private void limpiarCampos() {
        try {
            txtID.setText(String.valueOf(Conexion.siguienteUsuario()));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
        txtIdentificacion.setText("");
        txtNombreCompleto.setText("");
        txtNombreUsuario.setText("");
        txtClave.setText("");
        cmbTipoUsuario.setSelectedIndex(0);
        chkEstado.setSelected(true);
    }

    private void cargarCampos() {
        int fila = tblUsuarios.getSelectedRow();
        if (fila >= 0) {
            txtID.setText(tblUsuarios.getValueAt(fila, 0).toString());
            txtIdentificacion.setText(tblUsuarios.getValueAt(fila, 1).toString());
            txtNombreCompleto.setText(tblUsuarios.getValueAt(fila, 2).toString());
            txtNombreUsuario.setText(tblUsuarios.getValueAt(fila, 3).toString());
            txtClave.setText("");
            cmbTipoUsuario.setSelectedItem(tblUsuarios.getValueAt(fila, 4).toString());
            chkEstado.setSelected(tblUsuarios.getValueAt(fila, 5).toString().equals("true"));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblID = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        lblIdentificacion = new javax.swing.JLabel();
        txtIdentificacion = new javax.swing.JTextField();
        lblNombreCompletp = new javax.swing.JLabel();
        txtNombreCompleto = new javax.swing.JTextField();
        lblNombreUsuario = new javax.swing.JLabel();
        txtNombreUsuario = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        cmbTipoUsuario = new javax.swing.JComboBox<>();
        lblTipoUsuario = new javax.swing.JLabel();
        chkEstado = new javax.swing.JCheckBox();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        txtClave = new javax.swing.JPasswordField();
        lblTitulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblID.setText("ID");
        getContentPane().add(lblID, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        txtID.setEditable(false);
        getContentPane().add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 140, -1));

        lblIdentificacion.setText("Identificación");
        getContentPane().add(lblIdentificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 50, -1, -1));
        getContentPane().add(txtIdentificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 70, 150, -1));

        lblNombreCompletp.setText("Nombre Completo");
        getContentPane().add(lblNombreCompletp, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));
        getContentPane().add(txtNombreCompleto, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 300, -1));

        lblNombreUsuario.setText("Nombre usuario");
        getContentPane().add(lblNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, -1));
        getContentPane().add(txtNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 140, -1));

        lblClave.setText("Clave");
        getContentPane().add(lblClave, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 150, -1, -1));

        cmbTipoUsuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Normal" }));
        getContentPane().add(cmbTipoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        lblTipoUsuario.setText("Tipo usuario");
        getContentPane().add(lblTipoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, -1, -1));

        chkEstado.setText("Estado");
        getContentPane().add(chkEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, -1, -1));

        btnNuevo.setBackground(new java.awt.Color(153, 255, 153));
        btnNuevo.setForeground(new java.awt.Color(51, 51, 51));
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        getContentPane().add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, -1));

        btnGuardar.setBackground(new java.awt.Color(153, 255, 153));
        btnGuardar.setForeground(new java.awt.Color(51, 51, 51));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 80, -1));

        btnEliminar.setBackground(new java.awt.Color(153, 255, 153));
        btnEliminar.setForeground(new java.awt.Color(51, 51, 51));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 260, 80, -1));

        btnCancelar.setBackground(new java.awt.Color(153, 255, 153));
        btnCancelar.setForeground(new java.awt.Color(51, 51, 51));
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 260, 80, -1));

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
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
        tblUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsuariosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblUsuarios);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 350, 240));
        getContentPane().add(txtClave, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 170, 150, -1));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitulo.setText("Registro Usuarios");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, -1, -1));

        setBounds(0, 0, 397, 559);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            if (txtIdentificacion.getText().isEmpty() || txtNombreCompleto.getText().isEmpty()
                    || txtNombreUsuario.getText().isEmpty() || txtClave.getPassword().length == 0) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }
            Usuario usu = new Usuario(
                    Integer.parseInt(txtID.getText()),
                    txtIdentificacion.getText(),
                    txtNombreCompleto.getText(),
                    txtNombreUsuario.getText(),
                    new String(txtClave.getPassword()),
                    cmbTipoUsuario.getSelectedItem().toString(),
                    chkEstado.isSelected()
            );
            int resultado = Conexion.insertarUsuario(usu);
            if (resultado > 0) {
                JOptionPane.showMessageDialog(this, "Usuario guardado correctamente.");
                cargarTabla();
                limpiarCampos();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            if (tblUsuarios.getSelectedRow() < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla.");
                return;
            }
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar este usuario?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                int id = Integer.parseInt(txtID.getText());
                int resultado = Conexion.eliminarUsuario(id);
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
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

    private void tblUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsuariosMouseClicked
        cargarCampos();
    }//GEN-LAST:event_tblUsuariosMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JCheckBox chkEstado;
    private javax.swing.JComboBox<String> cmbTipoUsuario;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblClave;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblNombreCompletp;
    private javax.swing.JLabel lblNombreUsuario;
    private javax.swing.JLabel lblTipoUsuario;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextField txtNombreCompleto;
    private javax.swing.JTextField txtNombreUsuario;
    // End of variables declaration//GEN-END:variables
}
