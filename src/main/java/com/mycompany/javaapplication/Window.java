package com.mycompany.javaapplication;

import java.awt.Color;
import javax.swing.JOptionPane;

public class Window extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Window.class.getName());

    public Window() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnColorGroup = new javax.swing.ButtonGroup();
        panelBG = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtOne = new javax.swing.JTextField();
        txtTwo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnSub = new javax.swing.JButton();
        btnDiv = new javax.swing.JButton();
        btnMul = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txtResult = new javax.swing.JTextField();
        rbRed = new javax.swing.JRadioButton();
        rbGreeen = new javax.swing.JRadioButton();
        rbBlue = new javax.swing.JRadioButton();
        rbOrange = new javax.swing.JRadioButton();
        btnConverter = new javax.swing.JButton();
        btnFV = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Java Calculator");
        setResizable(false);

        panelBG.setBackground(new java.awt.Color(204, 204, 204));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Calculation");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Number One :");

        txtOne.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtTwo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Number Two :");

        btnAdd.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdd.setText("Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnSub.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSub.setText("Subtract");
        btnSub.addActionListener(this::btnSubActionPerformed);

        btnDiv.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnDiv.setText("Divide");
        btnDiv.addActionListener(this::btnDivActionPerformed);

        btnMul.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnMul.setText("Multiply");
        btnMul.addActionListener(this::btnMulActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Result : ");

        txtResult.setEditable(false);
        txtResult.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtResult.setForeground(new java.awt.Color(0, 102, 102));

        btnColorGroup.add(rbRed);
        rbRed.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        rbRed.setText("Cyan");
        rbRed.setActionCommand("Red");
        rbRed.addActionListener(this::rbRedActionPerformed);

        btnColorGroup.add(rbGreeen);
        rbGreeen.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        rbGreeen.setText("Pink");
        rbGreeen.addActionListener(this::rbGreeenActionPerformed);

        btnColorGroup.add(rbBlue);
        rbBlue.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        rbBlue.setText("Gray");
        rbBlue.addActionListener(this::rbBlueActionPerformed);

        btnColorGroup.add(rbOrange);
        rbOrange.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        rbOrange.setText("Orange");
        rbOrange.addActionListener(this::rbOrangeActionPerformed);

        btnConverter.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnConverter.setForeground(new java.awt.Color(0, 51, 255));
        btnConverter.setText("Length Converter");
        btnConverter.addActionListener(this::btnConverterActionPerformed);

        btnFV.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnFV.setForeground(new java.awt.Color(0, 51, 255));
        btnFV.setText("FV Calculator");
        btnFV.addActionListener(this::btnFVActionPerformed);

        javax.swing.GroupLayout panelBGLayout = new javax.swing.GroupLayout(panelBG);
        panelBG.setLayout(panelBGLayout);
        panelBGLayout.setHorizontalGroup(
            panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBGLayout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
            .addGroup(panelBGLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(panelBGLayout.createSequentialGroup()
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(txtOne, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(panelBGLayout.createSequentialGroup()
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtTwo, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(panelBGLayout.createSequentialGroup()
                                    .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnDiv, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(32, 32, 32)
                                    .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnMul, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnSub, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(panelBGLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBGLayout.createSequentialGroup()
                                .addComponent(rbBlue, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnFV, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelBGLayout.createSequentialGroup()
                                .addComponent(rbOrange, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnConverter, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelBGLayout.createSequentialGroup()
                                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtResult, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(rbRed, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(rbGreeen, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(34, 34, 34))
        );
        panelBGLayout.setVerticalGroup(
            panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBGLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(40, 40, 40)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtOne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTwo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnSub))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDiv)
                    .addComponent(btnMul))
                .addGap(52, 52, 52)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtResult, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(rbRed)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbGreeen)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbBlue)
                    .addComponent(btnFV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(rbOrange, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnConverter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelBG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelBG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSubActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubActionPerformed
        // TODO add your handling code here:
        String one, two;
        int num1, num2, res;
        one = txtOne.getText();
        two = txtTwo.getText();
        if(!one.isEmpty() && !two.isEmpty())
        {
            try{
                num1 = Integer.parseInt(one);
                num2 = Integer.parseInt(two);
                res = num1 - num2;
                txtResult.setText(""+res);
            }
            catch(NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!");
                txtOne.requestFocusInWindow();
            }
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Please fill the field properly.");
            txtOne.requestFocusInWindow();
        }
    }//GEN-LAST:event_btnSubActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        //TODO add your handling code here:
        String one, two;
        one = txtOne.getText();
        two = txtTwo.getText();
        if(one.isEmpty() || two.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Please fill the field properly.");
            txtOne.requestFocusInWindow();
        }
        else{
            try{
                int num1, num2, res;
                num1 = Integer.parseInt(one);
                num2 = Integer.parseInt(two);
                res = num1 + num2;
                txtResult.setText(""+res);
            }
            catch(NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this, "Please enter valid number.");
                txtOne.requestFocusInWindow();
            }
        }
        
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnMulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMulActionPerformed
        // TODO add your handling code here:
        String one, two;
        one = txtOne.getText();
        two = txtTwo.getText();
        if(one.isEmpty() || two.isEmpty())
        {
            JOptionPane.showMessageDialog(this,"Fill the field properly.");
        }
        else
        {
            try
            {
                int num1, num2, res;
                num1 = Integer.parseInt(txtOne.getText());
                num2 = Integer.parseInt(txtTwo.getText());
                res = num1 * num2;
                txtResult.setText(""+res);
            }
            catch(NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this,"The input is invalid, please enter valid number");
            }
        }
    }//GEN-LAST:event_btnMulActionPerformed

    private void btnDivActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDivActionPerformed
        // TODO add your handling code here:
        String one, two;
        one = txtOne.getText();
        two = txtTwo.getText();
        if(one.isEmpty() || two.isEmpty())
        {
            JOptionPane.showMessageDialog(this,"Fill the field properly.");
        }
        else
        {
            try
            {
                float num1, num2,res;
                num1 = Float.parseFloat(one);
                num2 = Float.parseFloat(two);
                if(num2!=0)
                {
                    res = num1 / num2;
                    txtResult.setText(String.format(java.util.Locale.US,"%.2f",res));
                }
            }
            catch(NumberFormatException e)
            {
                JOptionPane.showMessageDialog(this,"The input is invalid, please enter valid number");
            }
        }
    }//GEN-LAST:event_btnDivActionPerformed

    private void rbRedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbRedActionPerformed
        // TODO add your handling code here:
        panelBG.setBackground(Color.cyan);
        
    }//GEN-LAST:event_rbRedActionPerformed

    private void rbGreeenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbGreeenActionPerformed
        // TODO add your handling code here:
        panelBG.setBackground(Color.pink);
    }//GEN-LAST:event_rbGreeenActionPerformed

    private void rbBlueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbBlueActionPerformed
        // TODO add your handling code here:
        panelBG.setBackground(Color.gray);
    }//GEN-LAST:event_rbBlueActionPerformed

    private void rbOrangeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbOrangeActionPerformed
        // TODO add your handling code here:
        panelBG.setBackground(Color.orange);
    }//GEN-LAST:event_rbOrangeActionPerformed

    private void btnConverterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConverterActionPerformed
        // TODO add your handling code here:
        MileKilo mk = new MileKilo();
        mk.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnConverterActionPerformed

    private void btnFVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFVActionPerformed
        // TODO add your handling code here:
        FVCalculator fv = new FVCalculator();
        fv.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnFVActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Window().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.ButtonGroup btnColorGroup;
    private javax.swing.JButton btnConverter;
    private javax.swing.JButton btnDiv;
    private javax.swing.JButton btnFV;
    private javax.swing.JButton btnMul;
    private javax.swing.JButton btnSub;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel panelBG;
    private javax.swing.JRadioButton rbBlue;
    private javax.swing.JRadioButton rbGreeen;
    private javax.swing.JRadioButton rbOrange;
    private javax.swing.JRadioButton rbRed;
    private javax.swing.JTextField txtOne;
    private javax.swing.JTextField txtResult;
    private javax.swing.JTextField txtTwo;
    // End of variables declaration//GEN-END:variables
}
