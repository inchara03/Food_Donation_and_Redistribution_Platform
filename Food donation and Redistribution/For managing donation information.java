package 
fooddonation.component.item;import 
fooddonation.MainMenu; 
public class ItemManagement extends javax.swing.JFrame { 
public ItemManagement() { 
initComponents(); 
} 
private void initComponents() { 
jLabel3 = new javax.swing.JLabel(); 
jButton1 = new javax.swing.JButton(); 
jPanel2 = new javax.swing.JPanel(); 
jPanel1 = new javax.swing.JPanel(); 
addButton = new javax.swing.JButton();
viewButton = new javax.swing.JButton(); 
deleteButton = new javax.swing.JButton(); 
modifyButton = new javax.swing.JButton(); 
jButton6 = new javax.swing.JButton(); 
jLabel1 = new javax.swing.JLabel(); 
jLabel2 = new javax.swing.JLabel(); 
jLabel3.setText("jLabel3"); 
jButton1.setText("jButton1"); 
setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); 
getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout()); 
jPanel2.setBackground(new java.awt.Color(246, 227, 207)); 
jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelB 
order.RAISED)); 
jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout()); 
jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelB 
order.RAISED)); 
jPanel1.setLayout(new 
org.netbeans.lib.awtextra.AbsoluteLayout()); 
addButton.setFont(new java.awt.Font("Baskerville Old Face", 1, 18)); 
addButton.setText("Donate"); 
addButton.addActionListener(new java.awt.event.ActionListener() { 
public void actionPerformed(java.awt.event.ActionEvent evt) { 
addButtonActionPerformed(evt); 
} 
}); 
jPanel1.add(addButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 8, 240, -1)); 
viewButton.setFont(new java.awt.Font("Baskerville Old Face", 1, 18));
viewButton.setText("View Donation"); 
viewButton.setActionCommand("View Donation"); 
viewButton.addActionListener(new java.awt.event.ActionListener() { 
public void actionPerformed(java.awt.event.ActionEvent evt) { 
viewButtonActionPerformed(evt); 
} 
}); 
jPanel1.add(viewButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(26,40,)); 
deleteButton.setFont(new java.awt.Font("Baskerville Old Face", 1, 18)); 
deleteButton.setText("Delete Donation"); 
deleteButton.addActionListener(new java.awt.event.ActionListener() { 
public void actionPerformed(java.awt.event.ActionEvent evt) { 
deleteButtonActionPerformed(evt); 
} 
}); 
jPanel1.add(deleteButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 72,239, -1)); 
modifyButton.setFont(new java.awt.Font("Baskerville Old Face", 1, 18)); 
modifyButton.setText("Modify Donation"); 
modifyButton.addActionListener(new java.awt.event.ActionListener() { 
public void actionPerformed(java.awt.event.ActionEvent evt) { 
modifyButtonActionPerformed(evt); 
} 
});
jButton6 = new javax.swing.JButton(); 
jLabel1 = new javax.swing.JLabel(); 
jLabel2 = new javax.swing.JLabel(); 
jLabel3.setText("jLabel3"); 
jButton1.setText("jButton1"); 
setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); 
getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout()); 
jPanel2.setBackground(new java.awt.Color(246, 227, 207)); 
jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelB 
order.RAISED)); 
jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout()); 
jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelB 
order.RAISED)); 
jPanel1.setLayout(new 
org.netbeans.lib.awtextra.AbsoluteLayout()); 
addButton.setFont(new java.awt.Font("Baskerville Old Face", 1, 18)); 
addButton.setText("Donate"); 
addButton.addActionListener(new java.awt.event.ActionListener() { 
public void actionPerformed(java.awt.event.ActionEvent evt) { 
addButtonActionPerformed(evt); 
} 
}); 
jPanel1.add(addButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 8, 240, -1)); 
viewButton.setFont(new java.awt.Font("Baskerville Old Face", 1, 18)); 
jPanel1.add(modifyButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 104, 
239, -1)); 
jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 300, 290, 
140)); 
jButton6.setFont(new java.awt.Font("Baskerville Old Face", 1, 18)); 
jButton6.setText("Back"); 
jButton6.addActionListener(new java.awt.event.ActionListener() {public 
void actionPerformed(java.awt.event.ActionEvent evt) { 
jButton6ActionPerformed(evt); 
} 
}); 
jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, 80, 
30)); 
jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/8.png"))); 
jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 40, 580, 
500)); 
jLabel2.setText("jLabel2"); 
jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 420, -1, - 
1)); 
getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-6, -3, 1010, 590)); 
pack(); 
setLocationRelativeTo(null); 
} 
private void modifyButtonActionPerformed(java.awt.event.ActionEvent evt) { 
UpdateItem mi = new UpdateItem();
mi.setVisible(true); 
this.dispose(); 
} 
private void addButtonActionPerformed(java.awt.event.ActionEvent evt) { 
AddItem i = new AddItem(); 
4.5.2 
(true); 
setVisible 
this.dispose(); 
} 
private void viewButtonActionPerformed(java.awt.event.ActionEvent evt) { 
ViewItem vm = new ViewItem(); 
vm.setVisible(true);this.dispose(); 
} 
private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {DeleteItem 
d = new DeleteItem(); 
d.setVisible(true); 
this.dispose(); 
} 
private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) { 
MainMenu rm = new MainMenu(); 
rm.setVisible(true); 
this.dispose(); 
} 
private javax.swing.JButton addButton;
private javax.swing.JButton deleteButton; 
private javax.swing.JButton jButton1; 
private javax.swing.JButton jButton6; 
private javax.swing.JLabel jLabel1; 
privatejavax.swing.JLabel jLabel2; 
jLabel3;private javax.swing.JPanel 
jPanel1;private javax.swing.JPanel 
jPanel2; 
private javax.swing.JButton modifyButton; 
private javax.swing.JButton viewButton; 
}