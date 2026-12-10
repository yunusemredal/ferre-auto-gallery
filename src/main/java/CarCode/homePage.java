package CarCode;
import javax.swing.GroupLayout.Alignment;

import java.awt.Image;

import javax.swing.*;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Color;
import java.awt.SystemColor;
import java.awt.Font;



public class homePage extends javax.swing.JFrame {

 
    public homePage() {
    	setTitle("Anasayfa");
    	setResizable(false);
        initComponents();
    }

                       
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnUserAdding = new javax.swing.JButton();
        btnUserAdding.setBackground(SystemColor.text);
        btnUserAdding.setForeground(Color.WHITE);
        jLabel2 = new javax.swing.JLabel();
        btnCustomerAdding = new javax.swing.JButton();
        btnCustomerAdding.setForeground(SystemColor.text);
        btnCustomerAdding.setBackground(SystemColor.text);
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(java.awt.Color.red);

        jPanel1.setBackground(SystemColor.text);

        simgeYaDaYazi(btnUserAdding, "/uSERıcones.png", "Personel<br>girişi");
        btnUserAdding.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel2.setForeground(SystemColor.desktop);
        jLabel2.setText("Kullanıcı Girişi");

        simgeYaDaYazi(btnCustomerAdding, "/CustomerIcones.jpg", "Müşteri<br>ekle");
        btnCustomerAdding.setPreferredSize(new java.awt.Dimension(167, 143));
        btnCustomerAdding.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel5.setForeground(SystemColor.desktop);
        jLabel5.setText("Yeni Müşteri Kayıt");
        
        
        panel = new JPanel();
        panel.setBackground(SystemColor.desktop);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1Layout.setHorizontalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
        			.addGap(138)
        			.addComponent(btnUserAdding, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
        			.addPreferredGap(ComponentPlacement.RELATED, 197, Short.MAX_VALUE)
        			.addComponent(btnCustomerAdding, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
        			.addGap(180))
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addGap(98)
        			.addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 177, GroupLayout.PREFERRED_SIZE)
        			.addGap(94)
        			.addComponent(jLabel5)
        			.addGap(120))
        		.addComponent(panel, GroupLayout.DEFAULT_SIZE, 715, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
        	jPanel1Layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(jPanel1Layout.createSequentialGroup()
        			.addComponent(panel, GroupLayout.PREFERRED_SIZE, 207, GroupLayout.PREFERRED_SIZE)
        			.addGap(32)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
        				.addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
        			.addGap(18)
        			.addGroup(jPanel1Layout.createParallelGroup(Alignment.LEADING)
        				.addComponent(btnCustomerAdding, GroupLayout.PREFERRED_SIZE, 104, GroupLayout.PREFERRED_SIZE)
        				.addComponent(btnUserAdding, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE))
        			.addContainerGap(114, Short.MAX_VALUE))
        );
        panel.setLayout(null);
        
        lblLogos = new JLabel("");
        lblLogos.setBounds(230, 51, 268, 98);
        Image logoIcon = new ImageIcon(this.getClass().getResource("/ferreGalleryfoto.png")).getImage();
        lblLogos.setIcon(new ImageIcon(logoIcon));

        panel.add(lblLogos);
        jPanel1.setLayout(jPanel1Layout);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>                        

    /** Simge dosyası yoksa düğmede yazı gösterilir (eksik görsel pencereyi çökertmez). */
    private void simgeYaDaYazi(javax.swing.JButton dugme, String yol, String yazi) {
        java.net.URL url = getClass().getResource(yol);
        if (url != null) {
            dugme.setIcon(new javax.swing.ImageIcon(url));
        } else {
            dugme.setForeground(java.awt.Color.BLACK);
            dugme.setText("<html><center>" + yazi + "</center></html>");
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {                                         
       userLogin userLogin= new userLogin();
       userLogin.setVisible(true);
    }                                        

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {                                         
       CustomerAddJframe müsteri = new CustomerAddJframe();
       müsteri.setVisible(true);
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
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(homePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new homePage().setVisible(true);
            }
        });
    }

                      
    private javax.swing.JButton btnUserAdding;
    private javax.swing.JButton btnCustomerAdding;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private JPanel panel;
    private JLabel lblLogos;
                   
}
