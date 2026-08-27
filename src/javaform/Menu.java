package javaform;

import java.awt.BorderLayout;
import javax.swing.JPanel;

public class Menu extends javax.swing.JFrame {

    public Menu() {
        initComponents();
        
        MainPanel.setLayout(new BorderLayout());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu2 = new javax.swing.JMenu();
        MainPanel = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu = new javax.swing.JMenu();
        UpdateMenu = new javax.swing.JMenuItem();
        InsertMenu = new javax.swing.JMenuItem();
        ShowMenu = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        MenuProfile = new javax.swing.JMenuItem();
        MenuLogout = new javax.swing.JMenuItem();
        ExitMenu = new javax.swing.JMenuItem();

        jMenu2.setText("jMenu2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout MainPanelLayout = new javax.swing.GroupLayout(MainPanel);
        MainPanel.setLayout(MainPanelLayout);
        MainPanelLayout.setHorizontalGroup(
            MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        MainPanelLayout.setVerticalGroup(
            MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 627, Short.MAX_VALUE)
        );

        jMenu.setText("Home");

        UpdateMenu.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        UpdateMenu.setText("Update");
        UpdateMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateMenuActionPerformed(evt);
            }
        });
        jMenu.add(UpdateMenu);

        InsertMenu.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        InsertMenu.setText("Insert");
        InsertMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InsertMenuActionPerformed(evt);
            }
        });
        jMenu.add(InsertMenu);

        ShowMenu.setText("Show");
        ShowMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ShowMenuActionPerformed(evt);
            }
        });
        jMenu.add(ShowMenu);

        jMenuBar1.add(jMenu);

        jMenu3.setText("User");

        MenuProfile.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        MenuProfile.setText("Profile");
        MenuProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuProfileActionPerformed(evt);
            }
        });
        jMenu3.add(MenuProfile);

        MenuLogout.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        MenuLogout.setText("Logout");
        MenuLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuLogoutActionPerformed(evt);
            }
        });
        jMenu3.add(MenuLogout);

        ExitMenu.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        ExitMenu.setText("Exit");
        ExitMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitMenuActionPerformed(evt);
            }
        });
        jMenu3.add(ExitMenu);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ShowMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ShowMenuActionPerformed
        showPanel(new Show());
    }//GEN-LAST:event_ShowMenuActionPerformed

    private void MenuLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        
        Login login = new Login();
        login.setVisible(true);
    }

    private void MenuProfileActionPerformed(java.awt.event.ActionEvent evt) {
        showPanel(new Profile());
    }

    private void InsertMenuActionPerformed(java.awt.event.ActionEvent evt) {
        showPanel(new Insert());
    }

    private void UpdateMenuActionPerformed(java.awt.event.ActionEvent evt) {
        showPanel(new Update());
    }

    private void ExitMenuActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }
    
    private void showPanel(JPanel panel){
        MainPanel.removeAll();
        MainPanel.add(panel);
        MainPanel.revalidate();
        MainPanel.repaint();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem ExitMenu;
    private javax.swing.JMenuItem InsertMenu;
    private javax.swing.JPanel MainPanel;
    private javax.swing.JMenuItem MenuLogout;
    private javax.swing.JMenuItem MenuProfile;
    private javax.swing.JMenuItem ShowMenu;
    private javax.swing.JMenuItem UpdateMenu;
    private javax.swing.JMenu jMenu;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    // End of variables declaration//GEN-END:variables

}
