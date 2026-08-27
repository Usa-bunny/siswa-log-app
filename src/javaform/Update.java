package javaform;

import javax.swing.JOptionPane;
import java.sql.*;
import database.dbConnection;

public class Update extends javax.swing.JPanel {

    Connection connection;
    Statement statement;
    ResultSet resultset;

    dbConnection dbconnection;

    String nisn, searchNisn, nama, alamat, jurusan, kelas;

    public Update() {
        initComponents();
        
        dbconnection = new dbConnection();
        connection = dbconnection.getConnection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SearchInput = new javax.swing.JTextField();
        SearchButton = new javax.swing.JButton();
        PanelData = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        NisnInput = new javax.swing.JTextField();
        Label1 = new javax.swing.JLabel();
        DeleteButton = new javax.swing.JToggleButton();
        Label2 = new javax.swing.JLabel();
        NamaInput = new javax.swing.JTextField();
        Label3 = new javax.swing.JLabel();
        AlamatInput = new javax.swing.JTextField();
        Label4 = new javax.swing.JLabel();
        Label5 = new javax.swing.JLabel();
        JurusanInput = new javax.swing.JComboBox<>();
        KelasInput = new javax.swing.JComboBox<>();
        UpdateButton = new javax.swing.JToggleButton();
        jLabel3 = new javax.swing.JLabel();

        SearchButton.setText("Search");
        SearchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchButtonActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Sitka Text", 0, 24)); // NOI18N
        jLabel2.setText("Result:");
        jLabel2.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        Label1.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        Label1.setText("NISN");

        DeleteButton.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        DeleteButton.setText("Delete");
        DeleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteButtonActionPerformed(evt);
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

        UpdateButton.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        UpdateButton.setText("Update");
        UpdateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelDataLayout = new javax.swing.GroupLayout(PanelData);
        PanelData.setLayout(PanelDataLayout);
        PanelDataLayout.setHorizontalGroup(
            PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDataLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(NisnInput, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Label1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Label2, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NamaInput, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Label3, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(AlamatInput, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelDataLayout.createSequentialGroup()
                        .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JurusanInput, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Label4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(PanelDataLayout.createSequentialGroup()
                                .addComponent(UpdateButton, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(PanelDataLayout.createSequentialGroup()
                                .addGap(101, 101, 101)
                                .addComponent(DeleteButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(KelasInput, 0, 199, Short.MAX_VALUE)
                            .addComponent(Label5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        PanelDataLayout.setVerticalGroup(
            PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDataLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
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
                .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Label4)
                    .addComponent(Label5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JurusanInput, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(KelasInput, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DeleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(56, 56, 56))
        );

        jLabel3.setFont(new java.awt.Font("Sitka Text", 0, 24)); // NOI18N
        jLabel3.setText("Search Nisn");
        jLabel3.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(PanelData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(SearchInput, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SearchButton)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SearchInput)
                    .addComponent(SearchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(PanelData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SearchButtonActionPerformed(java.awt.event.ActionEvent evt) {
        searchNisn = SearchInput.getText();
        searchSiswa();
        showData();
    }                                            

    private void DeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {
        deleteData();
        clear();
    }                                            

    private void JurusanInputItemStateChanged(java.awt.event.ItemEvent evt) {
        setKelas();
    }                                             

    private void UpdateButtonActionPerformed(java.awt.event.ActionEvent evt) {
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

        updateData();
    }                                            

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

    private boolean updateData() {
        try {
            statement = connection.createStatement();
            int update = statement.executeUpdate("UPDATE `siswa` SET `nisn` = '" + nisn + "', `nama` = '" + nama + "', `jurusan` = '" + jurusan + "', `kelas` = '" + kelas + "', `alamat` = '" + alamat + "' WHERE nisn = '" + searchNisn + "';");

            if (update == 1) {
                JOptionPane.showMessageDialog(null, "Succes update data");
            }
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    private boolean deleteData() {
        try {
            statement = connection.createStatement();
            int delete = statement.executeUpdate("DELETE FROM `siswa` WHERE nisn = '" + searchNisn + "';");

            if (delete == 1) {
                JOptionPane.showMessageDialog(null, "Succes delete data");
            }
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    private void clear() {
        NisnInput.setText("");
        NamaInput.setText("");
        AlamatInput.setText("");
        JurusanInput.setSelectedIndex(0);
        KelasInput.setSelectedIndex(0);
    }

    private void searchSiswa() {
        String sql = "SELECT * FROM siswa WHERE nisn = '" + searchNisn + "';";

        try {
            statement = connection.createStatement();
            resultset = statement.executeQuery(sql);

            if (resultset.next()) {
                nisn = resultset.getString("nisn");
                nama = resultset.getString("nama");
                alamat = resultset.getString("alamat");
                jurusan = resultset.getString("jurusan");
                kelas = resultset.getString("kelas");
            } else {
                JOptionPane.showMessageDialog(null, "Nisn not found");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void showData() {
        NisnInput.setText(nisn);
        NamaInput.setText(nama);
        AlamatInput.setText(alamat);
        JurusanInput.setSelectedItem(jurusan);
        KelasInput.setSelectedItem(kelas);
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
    private javax.swing.JTextField AlamatInput;
    private javax.swing.JToggleButton DeleteButton;
    private javax.swing.JComboBox<String> JurusanInput;
    private javax.swing.JComboBox<String> KelasInput;
    private javax.swing.JLabel Label1;
    private javax.swing.JLabel Label2;
    private javax.swing.JLabel Label3;
    private javax.swing.JLabel Label4;
    private javax.swing.JLabel Label5;
    private javax.swing.JTextField NamaInput;
    private javax.swing.JTextField NisnInput;
    private javax.swing.JPanel PanelData;
    private javax.swing.JButton SearchButton;
    private javax.swing.JTextField SearchInput;
    private javax.swing.JToggleButton UpdateButton;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    // End of variables declaration//GEN-END:variables

}
