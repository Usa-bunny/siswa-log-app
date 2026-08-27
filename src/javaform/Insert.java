package javaform;

import javax.swing.JOptionPane;
import java.sql.*;
import database.dbConnection;

public class Insert extends javax.swing.JPanel {

    Connection connection;
    Statement statement;
    ResultSet resultset;

    dbConnection dbconnection;

    String nisn, nama, alamat, jurusan, kelas;

    public Insert() {
        initComponents();

        dbconnection = new dbConnection();
        connection = dbconnection.getConnection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        NisnInput = new javax.swing.JTextField();
        Label1 = new javax.swing.JLabel();
        AddButton = new javax.swing.JToggleButton();
        Label2 = new javax.swing.JLabel();
        NamaInput = new javax.swing.JTextField();
        Label3 = new javax.swing.JLabel();
        AlamatInput = new javax.swing.JTextField();
        Label4 = new javax.swing.JLabel();
        Label5 = new javax.swing.JLabel();
        JurusanInput = new javax.swing.JComboBox<>();
        KelasInput = new javax.swing.JComboBox<>();

        jLabel1.setFont(new java.awt.Font("Sitka Text", 0, 24)); // NOI18N
        jLabel1.setText("Insert Data");
        jLabel1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        Label1.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        Label1.setText("NISN");

        AddButton.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        AddButton.setText("Add");
        AddButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddButtonActionPerformed(evt);
            }
        });

        Label2.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        Label2.setText("Nama");

        Label3.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        Label3.setText("Alamat");

        Label4.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        Label4.setText("Jurusan");

        Label5.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        Label5.setText("Kelas");

        JurusanInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Jurusan", "RPL", "TKJ", "ELIN", "METRO" }));
        JurusanInput.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                JurusanInputItemStateChanged(evt);
            }
        });

        KelasInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Kelas" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(NisnInput, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Label1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Label2, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NamaInput, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Label3, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(AlamatInput, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(JurusanInput, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Label4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(KelasInput, 0, 199, Short.MAX_VALUE)
                                .addComponent(Label5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addComponent(AddButton, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Label1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NisnInput, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Label2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NamaInput, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Label3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AlamatInput, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Label4)
                    .addComponent(Label5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JurusanInput, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(KelasInput, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(AddButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void AddButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddButtonActionPerformed
        nisn = NisnInput.getText();
        nama = NamaInput.getText();
        alamat = AlamatInput.getText();
        jurusan = JurusanInput.getSelectedItem().toString();
        kelas = KelasInput.getSelectedItem().toString();

        if (nisn.isEmpty() || !nisn.matches("^[0-9]{10}$")) {
            JOptionPane.showMessageDialog(null, "Nisn should not be to empty");
            return;
        }
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama should not be to empty");
            return;
        }
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Alamat should not be to empty");
            return;
        }
        if (jurusan.equalsIgnoreCase("Choose Jurusan")) {
            JOptionPane.showMessageDialog(null, "Choose other");
            return;
        }
        if (kelas.equalsIgnoreCase("Choose Kelas")) {
            JOptionPane.showMessageDialog(null, "Choose other");
            return;
        }

        insertData();
        clear();
    }//GEN-LAST:event_AddButtonActionPerformed

    private void JurusanInputItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_JurusanInputItemStateChanged
        setKelas();
    }//GEN-LAST:event_JurusanInputItemStateChanged

    private void setKelas() {
        jurusan = JurusanInput.getSelectedItem().toString();

        if (jurusan.equalsIgnoreCase("RPL")) {
            KelasInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"XII RPL A", "XII RPL B", "XII RPL C", "XII RPL D", "XI RPL A", "XI RPL B", "XI RPL C", "XI RPL D", "X RPL A", "X RPL B", "X RPL C", "X RPL D"}));
        } else if (jurusan.equalsIgnoreCase("TKJ")) {
            KelasInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"XII TKJ A", "XII TKJ B", "XII TKJ C", "XII TKJ D", "XI TKJ A", "XI TKJ B", "XI TKJ C", "XI TKJ D", "X TKJ A", "X TKJ B", "X TKJ C", "X TKJ D"}));
        } else if (jurusan.equalsIgnoreCase("METRO")) {
            KelasInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"XII METRO A", "XII METRO B", "XII METRO C", "XII METRO D", "XI METRO A", "XI METRO B", "XI METRO C", "XI METRO D", "X METRO A", "X METRO B", "X METRO C", "X METRO D"}));
        } else if (jurusan.equalsIgnoreCase("ELIN")) {
            KelasInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"XII ELIN A", "XII ELIN B", "XII ELIN C", "XII ELIN D", "XI ELIN A", "XI ELIN B", "XI ELIN C", "XI ELIN D", "X ELIN A", "X ELIN B", "X ELIN C", "X ELIN D"}));
        } else {
            KelasInput.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Choose Jurusan"}));
        }
    }

    private void clear() {
        NisnInput.setText("");
        NamaInput.setText("");
        AlamatInput.setText("");
        JurusanInput.setSelectedIndex(0);
        KelasInput.setSelectedIndex(0);
    }

    private boolean insertData() {
        try {
            statement = connection.createStatement();
            int insert = statement.executeUpdate("INSERT INTO `siswa` (`nisn`, `nama`, `jurusan`, `kelas`, `alamat`) VALUES ('" + nisn + "', '" + nama + "', '" + jurusan + "', '" + kelas + "', '" + alamat + "');");

            if (insert == 1) {
                JOptionPane.showMessageDialog(null, "Data adding to database");
            }
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton AddButton;
    private javax.swing.JTextField AlamatInput;
    private javax.swing.JComboBox<String> JurusanInput;
    private javax.swing.JComboBox<String> KelasInput;
    private javax.swing.JLabel Label1;
    private javax.swing.JLabel Label2;
    private javax.swing.JLabel Label3;
    private javax.swing.JLabel Label4;
    private javax.swing.JLabel Label5;
    private javax.swing.JTextField NamaInput;
    private javax.swing.JTextField NisnInput;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
