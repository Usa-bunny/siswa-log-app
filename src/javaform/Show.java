package javaform;

import javax.swing.table.DefaultTableModel;

import java.sql.*;
import java.text.MessageFormat;
import javax.swing.JOptionPane;
import javax.swing.JTable;

import database.dbConnection;
import java.awt.print.PrinterException;

public class Show extends javax.swing.JPanel {

    Connection connection;
    Statement statement;
    ResultSet resultset;

    dbConnection dbconnection;

    DefaultTableModel defaulttablemodel;
    ResultSetMetaData resultsetmetadata;

    public Show() {
        initComponents();

        dbconnection = new dbConnection();
        connection = dbconnection.getConnection();

        showTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        PrintButton = new javax.swing.JToggleButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableSiswa = new javax.swing.JTable();

        jLabel1.setFont(new java.awt.Font("Sitka Text", 0, 24)); // NOI18N
        jLabel1.setText("Show Data");
        jLabel1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        PrintButton.setFont(new java.awt.Font("Sitka Text", 0, 12)); // NOI18N
        PrintButton.setText("Print");
        PrintButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintButtonActionPerformed(evt);
            }
        });

        TableSiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(TableSiswa);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PrintButton, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 514, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PrintButton, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void PrintButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintButtonActionPerformed
        MessageFormat header = new MessageFormat("Data Siswa");
        
        MessageFormat footer = new MessageFormat("Data Siswa SMK 8 | Page {0, number, integer}");
        try {
            TableSiswa.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException e) {
            System.err.format("Cannot print %s%n", e.getMessage());
        }
    }//GEN-LAST:event_PrintButtonActionPerformed

    private boolean showTable() {
        String sql = "SELECT `nisn`, `nama`, `kelas`, `alamat` FROM `siswa`";

        try {
            statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            resultset = statement.executeQuery(sql);

            resultset.last();
            if (resultset.getRow() == 0) {
                JOptionPane.showMessageDialog(null, "Data not found");
            } else {
                resultset.beforeFirst();
                defaulttablemodel = createTableModel(resultset);
                TableSiswa.setModel(defaulttablemodel);
                TableSiswa.setAutoCreateRowSorter(true);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }

        return true;
    }

    private DefaultTableModel createTableModel(ResultSet resultset) throws SQLException {
        defaulttablemodel = new DefaultTableModel();
        resultsetmetadata = resultset.getMetaData();
        int columnCount = resultsetmetadata.getColumnCount();

        String[] columnName = new String[columnCount];
        for (int i = 0; i < columnCount; i++) {
            columnName[i] = resultsetmetadata.getColumnName(i + 1);
        }
        defaulttablemodel.setColumnIdentifiers(columnName);

        while (resultset.next()) {
            String[] data = new String[columnCount];
            for (int i = 0; i < columnCount; i++) {
                data[i] = resultset.getNString(i + 1);
            }
            defaulttablemodel.addRow(data);
        }

        return defaulttablemodel;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton PrintButton;
    private javax.swing.JTable TableSiswa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables

}
