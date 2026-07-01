package Presentacion;

import javax.swing.JOptionPane;

public class FrmPrincipal extends javax.swing.JFrame {

    String tipoUsuario;
    String nombreUsuario;
    int idUsuario;

    public FrmPrincipal(String tipoUsuario, String nombreUsuario, int idUsuario) {
        initComponents();
        this.tipoUsuario = tipoUsuario;
        this.nombreUsuario = nombreUsuario;
        this.idUsuario = idUsuario;
        this.setTitle("Control de Viáticos - Los 3 Patitos S.A. | Usuario: " + nombreUsuario);
        this.setLocationRelativeTo(null);
        configurarMenu();
    }

    private void configurarMenu() {
        if (tipoUsuario.equals("Normal")) {
            mnuUsuarios.setVisible(false);
            mnuCargaInicial.setVisible(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dskPanel = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        MenMantenimiento = new javax.swing.JMenu();
        mnuUsuarios = new javax.swing.JMenuItem();
        mnuEmpleados = new javax.swing.JMenuItem();
        mnuViaticos = new javax.swing.JMenuItem();
        MenLiquidacion = new javax.swing.JMenu();
        mnuLiquidacion = new javax.swing.JMenuItem();
        MenReportes = new javax.swing.JMenu();
        mnuReportes = new javax.swing.JMenuItem();
        MenSistema = new javax.swing.JMenu();
        mnuCargaInicial = new javax.swing.JMenuItem();
        mnuCerrarSesion = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        dskPanel.setPreferredSize(new java.awt.Dimension(650, 620));

        javax.swing.GroupLayout dskPanelLayout = new javax.swing.GroupLayout(dskPanel);
        dskPanel.setLayout(dskPanelLayout);
        dskPanelLayout.setHorizontalGroup(
            dskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 463, Short.MAX_VALUE)
        );
        dskPanelLayout.setVerticalGroup(
            dskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 251, Short.MAX_VALUE)
        );

        getContentPane().add(dskPanel, java.awt.BorderLayout.CENTER);

        MenMantenimiento.setForeground(new java.awt.Color(102, 153, 0));
        MenMantenimiento.setText("Mantenimiento");

        mnuUsuarios.setText("Usuarios");
        mnuUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuUsuariosActionPerformed(evt);
            }
        });
        MenMantenimiento.add(mnuUsuarios);

        mnuEmpleados.setText("Empleados");
        mnuEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuEmpleadosActionPerformed(evt);
            }
        });
        MenMantenimiento.add(mnuEmpleados);

        mnuViaticos.setText("Viaticos");
        mnuViaticos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuViaticosActionPerformed(evt);
            }
        });
        MenMantenimiento.add(mnuViaticos);

        jMenuBar1.add(MenMantenimiento);

        MenLiquidacion.setForeground(new java.awt.Color(102, 153, 0));
        MenLiquidacion.setText("Liquidacion");

        mnuLiquidacion.setText("Liquidacion de Viaticos");
        mnuLiquidacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuLiquidacionActionPerformed(evt);
            }
        });
        MenLiquidacion.add(mnuLiquidacion);

        jMenuBar1.add(MenLiquidacion);

        MenReportes.setForeground(new java.awt.Color(102, 153, 0));
        MenReportes.setText("Reportes");

        mnuReportes.setText("Ver reportes");
        mnuReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuReportesActionPerformed(evt);
            }
        });
        MenReportes.add(mnuReportes);

        jMenuBar1.add(MenReportes);

        MenSistema.setForeground(new java.awt.Color(102, 153, 0));
        MenSistema.setText("Sistema");

        mnuCargaInicial.setText("Carga inicial");
        mnuCargaInicial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuCargaInicialActionPerformed(evt);
            }
        });
        MenSistema.add(mnuCargaInicial);

        mnuCerrarSesion.setText("Cerrar sesión");
        mnuCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuCerrarSesionActionPerformed(evt);
            }
        });
        MenSistema.add(mnuCerrarSesion);

        jMenuBar1.add(MenSistema);

        setJMenuBar(jMenuBar1);

        setBounds(0, 0, 479, 283);
    }// </editor-fold>//GEN-END:initComponents

    private void mnuUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuUsuariosActionPerformed
        FrmUsuarios frm = new FrmUsuarios(idUsuario);
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }//GEN-LAST:event_mnuUsuariosActionPerformed

    private void mnuEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuEmpleadosActionPerformed
        FrmEmpleados frm = new FrmEmpleados(idUsuario);
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }//GEN-LAST:event_mnuEmpleadosActionPerformed

    private void mnuViaticosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuViaticosActionPerformed
        FrmViaticos frm = new FrmViaticos(idUsuario);
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }//GEN-LAST:event_mnuViaticosActionPerformed

    private void mnuLiquidacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuLiquidacionActionPerformed
        FrmLiquidacion frm = new FrmLiquidacion(idUsuario);
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }//GEN-LAST:event_mnuLiquidacionActionPerformed

    private void mnuReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuReportesActionPerformed
        FrmReportes frm = new FrmReportes();
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }//GEN-LAST:event_mnuReportesActionPerformed

    private void mnuCargaInicialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCargaInicialActionPerformed
        FrmCargaInicial frm = new FrmCargaInicial();
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
    }//GEN-LAST:event_mnuCargaInicialActionPerformed

    private void mnuCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCerrarSesionActionPerformed
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea cerrar sesión?", "Cerrar Sesión",
                JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            FrmLogin login = new FrmLogin();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_mnuCerrarSesionActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu MenLiquidacion;
    private javax.swing.JMenu MenMantenimiento;
    private javax.swing.JMenu MenReportes;
    private javax.swing.JMenu MenSistema;
    private javax.swing.JDesktopPane dskPanel;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem mnuCargaInicial;
    private javax.swing.JMenuItem mnuCerrarSesion;
    private javax.swing.JMenuItem mnuEmpleados;
    private javax.swing.JMenuItem mnuLiquidacion;
    private javax.swing.JMenuItem mnuReportes;
    private javax.swing.JMenuItem mnuUsuarios;
    private javax.swing.JMenuItem mnuViaticos;
    // End of variables declaration//GEN-END:variables
}
