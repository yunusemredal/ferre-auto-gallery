package CarCode;

import javax.swing.*;
import CarCode.AdminPanel;
import CarCode.CarsFrame;
import CarCode.userLogin;
import CarCode.databaseProcesses;
import CarCode.addCarsFrame;
import java.awt.Color;
import java.awt.Image;
import java.awt.SystemColor;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Window.Type;


public class userLogin extends javax.swing.JFrame {

    public userLogin() {
    	setType(Type.UTILITY);
    	setResizable(false);
    	setTitle("Kullan\u0131c\u0131 Giri\u015F Ekran\u0131");
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        pnlKullanıcıtop = new javax.swing.JPanel();
        pnlKullanıcıtop.setForeground(Color.BLACK);
        lblPageName = new javax.swing.JLabel();
        lblPageName.setForeground(Color.WHITE);
        lblPageName.setHorizontalAlignment(SwingConstants.CENTER);
        pnlkullanıcı = new javax.swing.JPanel();
        lblKullanıcıNamese = new javax.swing.JLabel();
        lblpasswordies = new javax.swing.JLabel();
        txtkullanıcıNamein = new javax.swing.JTextField();
        txtkullanıcıNamein.setBackground(SystemColor.menu);
        txtpaswordin = new javax.swing.JPasswordField();
        txtpaswordin.setBackground(SystemColor.menu);
        btnKullanıcıPagein = new javax.swing.JButton();

        pnlKullanıcıtop.setBackground(SystemColor.textText);

        lblPageName.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        lblPageName.setText("KULLANICI GİRİŞİ");
        Image logoIcon = new ImageIcon(this.getClass().getResource("/ferreGalleryfoto.png")).getImage();
        
        lblLogos = new JLabel();
        lblLogos.setIcon(new ImageIcon(logoIcon));

        GroupLayout gl_pnlKullanıcıtop = new GroupLayout(pnlKullanıcıtop);
        gl_pnlKullanıcıtop.setHorizontalGroup(
        	gl_pnlKullanıcıtop.createParallelGroup(Alignment.TRAILING)
        		.addGroup(gl_pnlKullanıcıtop.createSequentialGroup()
        			.addContainerGap()
        			.addComponent(lblLogos, GroupLayout.PREFERRED_SIZE, 175, GroupLayout.PREFERRED_SIZE)
        			.addPreferredGap(ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
        			.addComponent(lblPageName, GroupLayout.PREFERRED_SIZE, 172, GroupLayout.PREFERRED_SIZE)
        			.addGap(193))
        );
        gl_pnlKullanıcıtop.setVerticalGroup(
        	gl_pnlKullanıcıtop.createParallelGroup(Alignment.TRAILING)
        		.addGroup(gl_pnlKullanıcıtop.createSequentialGroup()
        			.addGroup(gl_pnlKullanıcıtop.createParallelGroup(Alignment.LEADING)
        				.addGroup(gl_pnlKullanıcıtop.createSequentialGroup()
        					.addGap(41)
        					.addComponent(lblPageName, GroupLayout.PREFERRED_SIZE, 39, GroupLayout.PREFERRED_SIZE))
        				.addGroup(gl_pnlKullanıcıtop.createSequentialGroup()
        					.addGap(25)
        					.addComponent(lblLogos, GroupLayout.PREFERRED_SIZE, 85, GroupLayout.PREFERRED_SIZE)))
        			.addContainerGap(27, Short.MAX_VALUE))
        );
        pnlKullanıcıtop.setLayout(gl_pnlKullanıcıtop);

        pnlkullanıcı.setBackground(SystemColor.text);

        lblKullanıcıNamese.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        lblKullanıcıNamese.setForeground(SystemColor.desktop);
        lblKullanıcıNamese.setText("Kullanıcı Adı:");

        lblpasswordies.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        lblpasswordies.setForeground(SystemColor.desktop);
        lblpasswordies.setText("Şifre");

        btnKullanıcıPagein.setBackground(SystemColor.inactiveCaption);
        btnKullanıcıPagein.setText("Giriş Yap");
        btnKullanıcıPagein.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        GroupLayout gl_pnlkullanıcı = new GroupLayout(pnlkullanıcı);
        gl_pnlkullanıcı.setHorizontalGroup(
        	gl_pnlkullanıcı.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_pnlkullanıcı.createSequentialGroup()
        			.addGroup(gl_pnlkullanıcı.createParallelGroup(Alignment.LEADING)
        				.addGroup(gl_pnlkullanıcı.createSequentialGroup()
        					.addGap(70)
        					.addGroup(gl_pnlkullanıcı.createParallelGroup(Alignment.TRAILING)
        						.addGroup(gl_pnlkullanıcı.createSequentialGroup()
        							.addComponent(lblKullanıcıNamese)
        							.addGap(18))
        						.addGroup(gl_pnlkullanıcı.createSequentialGroup()
        							.addComponent(lblpasswordies, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)
        							.addPreferredGap(ComponentPlacement.UNRELATED)))
        					.addGroup(gl_pnlkullanıcı.createParallelGroup(Alignment.LEADING, false)
        						.addComponent(txtkullanıcıNamein, 196, 196, Short.MAX_VALUE)
        						.addComponent(txtpaswordin)))
        				.addGroup(gl_pnlkullanıcı.createSequentialGroup()
        					.addGap(216)
        					.addComponent(btnKullanıcıPagein)))
        			.addContainerGap(201, Short.MAX_VALUE))
        );
        gl_pnlkullanıcı.setVerticalGroup(
        	gl_pnlkullanıcı.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_pnlkullanıcı.createSequentialGroup()
        			.addGap(96)
        			.addGroup(gl_pnlkullanıcı.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblKullanıcıNamese)
        				.addComponent(txtkullanıcıNamein, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(59)
        			.addGroup(gl_pnlkullanıcı.createParallelGroup(Alignment.BASELINE)
        				.addComponent(txtpaswordin, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(lblpasswordies))
        			.addGap(39)
        			.addComponent(btnKullanıcıPagein)
        			.addContainerGap(96, Short.MAX_VALUE))
        );
        pnlkullanıcı.setLayout(gl_pnlkullanıcı);

        org.jdesktop.layout.GroupLayout layout = new org.jdesktop.layout.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(pnlKullanıcıtop, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .add(pnlkullanıcı, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(layout.createSequentialGroup()
                .add(pnlKullanıcıtop, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(pnlkullanıcı, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int GirisDegeri = new databaseProcesses().singIn(txtkullanıcıNamein.getText(), new String(txtpaswordin.getPassword()));
        if (GirisDegeri == databaseProcesses.LOGIN_FAILED) {
            JOptionPane.showMessageDialog(this, "Kullanıcı adı ya da şifre hatalı, lütfen tekrar deneyiniz.",
                    "Hatalı giriş", JOptionPane.WARNING_MESSAGE);
            return;
        }
        new addCarsFrame().setVisible(true);
        new CarsFrame().setVisible(true);
        if (GirisDegeri == databaseProcesses.LOGIN_ADMIN) {
            new AdminPanel().setVisible(true);
        }
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

   
    public static void main(String args[]) {
   
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(userLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(userLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(userLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(userLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new userLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKullanıcıPagein;
    private javax.swing.JLabel lblKullanıcıNamese;
    private javax.swing.JLabel lblpasswordies;
    private javax.swing.JLabel lblPageName;
    private javax.swing.JPanel pnlKullanıcıtop;
    private javax.swing.JPanel pnlkullanıcı;
    private javax.swing.JPasswordField txtpaswordin;
    private javax.swing.JTextField txtkullanıcıNamein;
    private JLabel lblLogos;
}

