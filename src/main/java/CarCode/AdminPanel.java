package CarCode;

import java.awt.*;
import CarCode.userAddFrame;
import javax.swing.*;
import java.util.ArrayList;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.table.DefaultTableModel;
import java.awt.Window.Type;
public class AdminPanel extends javax.swing.JFrame {

    public AdminPanel() {
    	setType(Type.UTILITY);
    	setTitle("\u00C7al\u0131\u015Fan kontrol Paneli");
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        pnlControlPanel = new javax.swing.JPanel();
        btnEngagement = new javax.swing.JButton();
        btnEngagement.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 11));
        btnDismissal = new javax.swing.JButton();
        btnDismissal.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 11));
        btnYertkiVer = new javax.swing.JButton();
        btnYertkiVer.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 11));
        pnlControlPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtDismissal = new javax.swing.JTextField();
        txtDismissal.setFont(new Font("Times New Roman", Font.ITALIC, 11));
        txtId = new javax.swing.JTextField();
        txtId.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 11));
        lblYetkiAlan = new javax.swing.JLabel();
        txtNewAuthority = new javax.swing.JTextField();
        txtNewAuthority.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 12));

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        pnlControlPanel.setBackground(SystemColor.desktop);

        btnEngagement.setText("İşe Al");
        btnEngagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEngagementActionPerformed(evt);
            }
        });

        btnDismissal.setText("\u0130\u015Ften \u00C7\u0131karma");
        btnDismissal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDismissalActionPerformed(evt);
            }
        });

        btnYertkiVer.setText("Yetkilendir");
        btnYertkiVer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnYertkiVerActionPerformed(evt);
            }
        });

        pnlControlPanel2.setBackground(SystemColor.desktop);

        jLabel1.setFont(new Font("Times New Roman", Font.PLAIN, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Admin Paneli");

        jTable1.setModel(new DefaultTableModel(
        	new Object[][] {
        	},
        	new String[] {
        		"Id", "Ad", "Soyad", "Admin"
        	}
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setFont(new Font("Times New Roman", Font.PLAIN, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(240, 240, 240));
        jLabel2.setText("İşten çıkarılcak kişi id'si");

        jLabel3.setFont(new Font("Times New Roman", Font.PLAIN, 12)); // NOI18N
        jLabel3.setForeground(java.awt.Color.white);
        jLabel3.setText("İşlem yapılacak id");

        javax.swing.GroupLayout pnlControlPanel2Layout = new javax.swing.GroupLayout(pnlControlPanel2);
        pnlControlPanel2Layout.setHorizontalGroup(
        	pnlControlPanel2Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(pnlControlPanel2Layout.createSequentialGroup()
        			.addContainerGap()
        			.addGroup(pnlControlPanel2Layout.createParallelGroup(Alignment.TRAILING)
        				.addGroup(pnlControlPanel2Layout.createSequentialGroup()
        					.addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 642, Short.MAX_VALUE)
        					.addContainerGap())
        				.addGroup(pnlControlPanel2Layout.createSequentialGroup()
        					.addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 224, GroupLayout.PREFERRED_SIZE)
        					.addGap(168))
        				.addGroup(pnlControlPanel2Layout.createSequentialGroup()
        					.addComponent(jLabel2)
        					.addPreferredGap(ComponentPlacement.RELATED, 372, Short.MAX_VALUE)
        					.addComponent(jLabel3)
        					.addGap(72))))
        );
        pnlControlPanel2Layout.setVerticalGroup(
        	pnlControlPanel2Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(pnlControlPanel2Layout.createSequentialGroup()
        			.addGap(42)
        			.addComponent(jLabel1)
        			.addPreferredGap(ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
        			.addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 275, GroupLayout.PREFERRED_SIZE)
        			.addGap(18)
        			.addGroup(pnlControlPanel2Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel2)
        				.addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 14, GroupLayout.PREFERRED_SIZE))
        			.addGap(4))
        );
        pnlControlPanel2.setLayout(pnlControlPanel2Layout);

        lblYetkiAlan.setFont(new Font("Times New Roman", Font.PLAIN, 13)); // NOI18N
        lblYetkiAlan.setForeground(java.awt.Color.white);
        lblYetkiAlan.setText("Yeni yetki alanı");
        
        lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/ferreGalleryfoto.png")));

        javax.swing.GroupLayout pnlControlPanelLayout = new javax.swing.GroupLayout(pnlControlPanel);
        pnlControlPanelLayout.setHorizontalGroup(
        	pnlControlPanelLayout.createParallelGroup(Alignment.TRAILING)
        		.addGroup(pnlControlPanelLayout.createSequentialGroup()
        			.addComponent(pnlControlPanel2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        			.addContainerGap())
        		.addGroup(pnlControlPanelLayout.createSequentialGroup()
        			.addGroup(pnlControlPanelLayout.createParallelGroup(Alignment.LEADING)
        				.addGroup(pnlControlPanelLayout.createSequentialGroup()
        					.addContainerGap()
        					.addGroup(pnlControlPanelLayout.createParallelGroup(Alignment.LEADING)
        						.addGroup(pnlControlPanelLayout.createSequentialGroup()
        							.addComponent(txtDismissal, GroupLayout.PREFERRED_SIZE, 177, GroupLayout.PREFERRED_SIZE)
        							.addGap(100)
        							.addComponent(btnEngagement, GroupLayout.PREFERRED_SIZE, 78, GroupLayout.PREFERRED_SIZE))
        						.addComponent(btnDismissal)))
        				.addGroup(pnlControlPanelLayout.createSequentialGroup()
        					.addGap(202)
        					.addComponent(lblNewLabel)))
        			.addPreferredGap(ComponentPlacement.RELATED, 125, Short.MAX_VALUE)
        			.addGroup(pnlControlPanelLayout.createParallelGroup(Alignment.LEADING)
        				.addComponent(btnYertkiVer)
        				.addComponent(lblYetkiAlan)
        				.addComponent(txtNewAuthority, GroupLayout.PREFERRED_SIZE, 135, GroupLayout.PREFERRED_SIZE)
        				.addComponent(txtId, GroupLayout.PREFERRED_SIZE, 135, GroupLayout.PREFERRED_SIZE))
        			.addGap(47))
        );
        pnlControlPanelLayout.setVerticalGroup(
        	pnlControlPanelLayout.createParallelGroup(Alignment.LEADING)
        		.addGroup(pnlControlPanelLayout.createSequentialGroup()
        			.addComponent(pnlControlPanel2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        			.addPreferredGap(ComponentPlacement.UNRELATED)
        			.addGroup(pnlControlPanelLayout.createParallelGroup(Alignment.LEADING)
        				.addGroup(pnlControlPanelLayout.createSequentialGroup()
        					.addGroup(pnlControlPanelLayout.createParallelGroup(Alignment.BASELINE)
        						.addComponent(txtDismissal, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        						.addComponent(btnEngagement, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE))
        					.addPreferredGap(ComponentPlacement.RELATED)
        					.addComponent(btnDismissal))
        				.addGroup(pnlControlPanelLayout.createSequentialGroup()
        					.addComponent(txtId, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        					.addPreferredGap(ComponentPlacement.UNRELATED)
        					.addComponent(lblYetkiAlan)
        					.addPreferredGap(ComponentPlacement.RELATED)
        					.addComponent(txtNewAuthority, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
        			.addPreferredGap(ComponentPlacement.UNRELATED)
        			.addGroup(pnlControlPanelLayout.createParallelGroup(Alignment.LEADING)
        				.addComponent(btnYertkiVer)
        				.addComponent(lblNewLabel))
        			.addContainerGap(29, Short.MAX_VALUE))
        );
        pnlControlPanel.setLayout(pnlControlPanelLayout);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlControlPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlControlPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnYertkiVerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnYertkiVerActionPerformed
        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            uyar("İşlem yapılacak id bir sayı olmalı.");
            return;
        }
        String yetki = txtNewAuthority.getText().trim();
        if (!yetki.equals("0") && !yetki.equals("1")) {
            uyar("Yeni yetki 0 (personel) ya da 1 (yönetici) olmalı.");
            return;
        }
        if (yetki.equals("0") && sonYoneticiMi(id)) {
            uyar("Son yöneticinin yetkisi alınamaz; önce başka bir yönetici yetkilendirin.");
            return;
        }
        if (new databaseProcesses().updates("Hesap_tipi", "admin_tip", id, yetki) == 0) {
            uyar("Bu id ile bir personel bulunamadı.");
            return;
        }
        JOptionPane.showMessageDialog(this, "İşlem başarılı", "İşlem Başarılı", JOptionPane.INFORMATION_MESSAGE);
        TabloSilme();
        TabloDoldurma();
    }//GEN-LAST:event_btnYertkiVerActionPerformed

    private void btnDismissalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDismissalActionPerformed
        int id;
        try {
            id = Integer.parseInt(txtDismissal.getText().trim());
        } catch (NumberFormatException e) {
            uyar("İşten çıkarılacak kişinin id'si bir sayı olmalı.");
            return;
        }
        if (sonYoneticiMi(id)) {
            uyar("Son yönetici silinemez; önce başka bir yönetici yetkilendirin.");
            return;
        }
        if (new databaseProcesses().delete("Hesap_tipi", id) == 0) {
            uyar("Bu id ile bir personel bulunamadı.");
            return;
        }
        JOptionPane.showMessageDialog(this, "İşlem başarıyla yapıldı.", "İşlem Başarılı", JOptionPane.INFORMATION_MESSAGE);
        TabloSilme();
        TabloDoldurma();
    }//GEN-LAST:event_btnDismissalActionPerformed

    private void btnEngagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEngagementActionPerformed
        userAddFrame elemanAl = new userAddFrame();
        elemanAl.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                TabloSilme();
                TabloDoldurma();
            }
        });
        elemanAl.setVisible(true);
    }//GEN-LAST:event_btnEngagementActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        TabloSilme();
        TabloDoldurma();
    }//GEN-LAST:event_formWindowOpened

    private void uyar(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Hatalı giriş", JOptionPane.WARNING_MESSAGE);
    }

    /** id, tek yönetici hesabıysa true. */
    private boolean sonYoneticiMi(int id) {
        long yoneticiler = 0;
        boolean buYonetici = false;
        for (accountType a : new databaseProcesses().dataaccountTypes()) {
            if (a.isAdmin) {
                yoneticiler++;
                if (a.id == id) buYonetici = true;
            }
        }
        return buYonetici && yoneticiler <= 1;
    }

public void TabloDoldurma(){
    DefaultTableModel tablo =(DefaultTableModel)jTable1.getModel();
    for (accountType eleman : new databaseProcesses().dataaccountTypes()) {
        tablo.addRow(new Object[]{eleman.id, eleman.employeName, eleman.employeSurname, eleman.isAdmin ? "Evet" : "Hayır"});
    }
}
    public void TabloSilme(){
        ((DefaultTableModel) jTable1.getModel()).setRowCount(0);
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminPanel().setVisible(true);
            }
        });
    }
    private javax.swing.JTextField txtDismissal;
    private javax.swing.JTextField txtNewAuthority;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lblYetkiAlan;
    private javax.swing.JPanel pnlControlPanel;
    private javax.swing.JPanel pnlControlPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton btnYertkiVer;
    private javax.swing.JTextField txtId;
    private javax.swing.JButton btnEngagement;
    private javax.swing.JButton btnDismissal;
    private JLabel lblNewLabel;
}