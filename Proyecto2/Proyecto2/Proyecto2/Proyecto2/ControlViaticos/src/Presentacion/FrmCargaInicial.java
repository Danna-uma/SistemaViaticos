package Presentacion;

import Datos.Conexion;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class FrmCargaInicial extends javax.swing.JFrame {

    public FrmCargaInicial() {
        initComponents();
        this.setTitle("Carga Inicial de Datos");
        txtLog.setEditable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Solo cierra esta ventana
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCarga = new javax.swing.JLabel();
        txtInfo = new javax.swing.JLabel();
        btnCarga = new javax.swing.JButton();
        lblResultado = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblCarga.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCarga.setText("Carga Inicial de Datos");
        getContentPane().add(lblCarga, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, -1, -1));

        txtInfo.setText("<html>Presione el botón para cargar los datos iniciales del sistema. Este proceso solo se ejecuta una vez.</html>");
        getContentPane().add(txtInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 270, 50));

        btnCarga.setBackground(new java.awt.Color(204, 204, 255));
        btnCarga.setForeground(new java.awt.Color(51, 51, 51));
        btnCarga.setText("Ejecutar carga inicial");
        btnCarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargaActionPerformed(evt);
            }
        });
        getContentPane().add(btnCarga, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 230, -1));

        lblResultado.setText("Resultado");
        getContentPane().add(lblResultado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, -1, -1));

        txtLog.setColumns(20);
        txtLog.setRows(5);
        jScrollPane1.setViewportView(txtLog);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 310, 170));

        setBounds(0, 0, 370, 409);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargaActionPerformed
         try {
            int confirmacion = JOptionPane.showConfirmDialog(this,
                    "¿Desea ejecutar la carga inicial?\nEsta acción insertará los datos base del sistema.",
                    "Confirmar carga",
                    JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                txtLog.setText("");
                Conexion.cargaInicial();
                txtLog.append("Viático Desayuno - ₡3.000 cargado.\n");
                txtLog.append("Viático Almuerzo - ₡5.000 cargado.\n");
                txtLog.append("Viático Cena - ₡5.000 cargado.\n");
                txtLog.append("Usuario administrador (admin/admin123) cargado.\n");
                txtLog.append("--------------------------------------------\n");
                txtLog.append("Carga inicial completada correctamente.");
                btnCarga.setEnabled(false);
            }
        } catch (SQLException ex) {
            txtLog.append("Error: " + ex.toString());
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }//GEN-LAST:event_btnCargaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCarga;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCarga;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JLabel txtInfo;
    private javax.swing.JTextArea txtLog;
    // End of variables declaration//GEN-END:variables
}
