/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package votingmanagementsystemfinal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
//import net.proteanit.sql.DbUtils;


public class VotingCandidates extends javax.swing.JFrame {

    
    public VotingCandidates() {
        initComponents();
        DisplayCandidates();
        Bravo.setVisible(false);
    }
    Connection con=null;
    PreparedStatement pst=null;
    ResultSet Rs=null;
    Statement St=null;
     private void DisplayCandidates() { 
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys", "root", "Kaavya@06");
            St = con.createStatement();
            Rs = St.executeQuery("SELECT * FROM candidatetb");
            //VoteTable.setModel(DbUtils.resultSetToTableModel(Rs));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error in Displaying Candidates: " + e.getMessage());
        } finally {
            try {
                con.close(); // Close the connection after query execution
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    int VotingId;
    private void VotingCandidates(){ 
        try{
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
            St = con.createStatement();
            Rs=St.executeQuery("Select * from candidatetb");
          //  VoteTable.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(Rs));
        }catch(Exception e){
            
        }
    }
    public VotingCandidates(int VoterId){
        initComponents();
        DisplayCandidates();
        Bravo.setVisible(false);
        VotingId=VoterId;
       // JOptionPane.showMessageDialog(this, VotingId);
    }
    
    
    @SuppressWarnings("unchecked")
   int VId;
   Statement St1=null;
   ResultSet Rs1=null;
    private void VCount() {
        try{
            St1=con.createStatement();
            Rs1=St1.executeQuery("select MAX(VId) from  votes");
            Rs1.next();
            VId=Rs1.getInt(1)+1;
        }catch(Exception Ex){
            
        }
            
    }

    int VNumber;
    
    /*private void VCheck() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys", "root", "Kaavya@06");
            St1 = con.createStatement();
            Rs1 = St1.executeQuery("SELECT COUNT(*) FROM votes WHERE votingId = '" + VotingId + "' AND ElectId = " + ElectId);
            
            if (Rs1.next()) {
                VNumber = Rs1.getInt(1); // Get vote count for this election
            }
        } catch (Exception Ex) {
            JOptionPane.showMessageDialog(this, "Error in Checking Vote: " + Ex.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }*/
    
    private void VCheck() {
        try{
            St1=con.createStatement();
            Rs1=St1.executeQuery("select Count(*) from votes where VoterId="+VotingId+" and ElectId= "+ElectId+"");
            if(Rs1.next()){
                VNumber=1;
            }
            else{
                VNumber=0;
            }
        }catch(Exception Ex){
            
        }
            
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        VoteButton = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        VoteTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        VotingButton = new javax.swing.JButton();
        YourCN = new javax.swing.JLabel();
        Bravo = new javax.swing.JLabel();

        VoteButton.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        VoteButton.setForeground(new java.awt.Color(255, 0, 0));
        VoteButton.setText("VOTE");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 204));

        jLabel3.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("VOTING MANAGEMENT SYSTEM");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(201, 201, 201)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel3)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 102));
        jLabel1.setText("CANDIDATES - VOTING PAGE");

        VoteTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "CId", "Name", "DOB", "Gender", "Party", "Election"
            }
        ));
        VoteTable.setRowHeight(28);
        VoteTable.setSelectionBackground(new java.awt.Color(255, 255, 51));
        VoteTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VoteTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(VoteTable);

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel2.setText("Candidates List");

        jButton1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 0, 0));
        jButton1.setText("BACK");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        VotingButton.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        VotingButton.setForeground(new java.awt.Color(255, 0, 0));
        VotingButton.setText("VOTE");
        VotingButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VotingButtonMouseClicked(evt);
            }
        });

        YourCN.setText("Name");

        Bravo.setFont(new java.awt.Font("Verdana", 3, 14)); // NOI18N
        Bravo.setForeground(new java.awt.Color(0, 255, 153));
        Bravo.setText("Vote Counted!!!");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(285, 285, 285)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addComponent(YourCN)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(VotingButton))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(243, 243, 243)
                                .addComponent(jLabel1)))
                        .addGap(83, 83, 83)
                        .addComponent(Bravo))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 602, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addComponent(jButton1)))
                .addContainerGap(87, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(48, 48, 48)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(YourCN)
                    .addComponent(VotingButton)
                    .addComponent(Bravo))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(105, 105, 105))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        pack();
    }// </editor-fold>                        
 int Key = -1;
    int ElectId;
    private void VoteTableMouseClicked(java.awt.event.MouseEvent evt) {
        DefaultTableModel model = (DefaultTableModel)VoteTable.getModel();
        int MyIndex=VoteTable.getSelectedRow();
        
        Key = Integer.valueOf(model.getValueAt(MyIndex, 0).toString());
        YourCN.setText(model.getValueAt(MyIndex,1).toString());
        ElectId=Integer.valueOf(model.getValueAt(MyIndex,5).toString());
    }
/*
    private void VotingButtonMouseClicked(java.awt.event.MouseEvent evt) {                                          
        VCheck();
        if(Key==-1)
        {
            JOptionPane.showMessageDialog(this,"Select the Candidate");
        }else if(VNumber>0){
            JOptionPane.showMessageDialog(this,"Duplicate Votes Not Accepted!!!");
        }else
        {
            try{
                VCount();
                
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
                PreparedStatement Add = con.prepareStatement("insert into votes values(?,?,?,?)");
                Add.setInt(1,VId);
                Add.setInt(2,VotingId);
                Add.setInt(3,ElectId);
                Add.setInt(4,Key);
             
                
               
                //Con=DriverManager.getConnection()
                int row=Add.executeUpdate();
                //JOptionPane.showMessageDialog(this,"Vote Counted Successfully ");
                con.close();
                Bravo.setVisible(true);
                DisplayCandidates();
                VotingButton.setVisible(false);
            }catch(Exception e)
            {
                JOptionPane.showMessageDialog(this,"Enter The Election Name: "+e);
            }
        }
    }*/
    int VoteCount=0;
    private void VotingButtonMouseClicked(java.awt.event.MouseEvent evt) {                                                  
    VCheck();
    if (Key == -1) {
        JOptionPane.showMessageDialog(this, "Select the Candidate");
    } else if (VNumber > 0) {
        JOptionPane.showMessageDialog(this, "Duplicate Votes Not Accepted!!!");
    } else {
        try {
            VCount();
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys", "root", "Kaavya@06");
            PreparedStatement Add = con.prepareStatement("insert into votes values(?,?,?,?,?)");
            Add.setInt(1, VId);
            Add.setInt(2, VotingId);
            Add.setInt(3, ElectId);
            Add.setInt(4, Key);
                      
            // Update the candidate's vote count
            //PreparedStatement Update = con.prepareStatement("UPDATE votes SET VoteCount = VoteCount + 1 WHERE VId = ?");
            Add.setInt(5, VoteCount+1);
            int row = Add.executeUpdate();
            //Update.executeUpdate();
            
            con.close();
            Bravo.setVisible(true);
            DisplayCandidates();
            VotingButton.setVisible(false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}
    
    /*private void VotingButtonMouseClicked(java.awt.event.MouseEvent evt) {                                                  
    VCheck();
    if (Key == -1) {
        JOptionPane.showMessageDialog(this, "Select the Candidate");
    } else if (VNumber > 0) {
        JOptionPane.showMessageDialog(this, "Duplicate Votes Not Accepted!!!");
    } else {
        try {
            VCount();
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys", "root", "Kaavya@06");
            PreparedStatement Add = con.prepareStatement("insert into votes values(?,?,?,?)");
            Add.setInt(1, VId);
            Add.setInt(2, VotingId);
            Add.setInt(3, ElectId);
            Add.setInt(4, Key);
            //Add.setInt(5,VoteCount+1);
            int row = Add.executeUpdate();
            
            // Update the candidate's vote count
            PreparedStatement Update = con.prepareStatement("UPDATE candidatetb SET VoteCount = VoteCount + 1 WHERE CId = ?");
            Update.setInt(1, Key);
            Update.executeUpdate();
            
            con.close();
            Bravo.setVisible(true);
            DisplayCandidates();
            VotingButton.setVisible(false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}

private void VCheck() {
    try {
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys", "root", "Kaavya@06");
        St1 = con.createStatement();
        Rs1 = St1.executeQuery("select Count(*) from votes where VoterId=" + VotingId + " and ElectId=" + ElectId);
        if (Rs1.next() && Rs1.getInt(1) > 0) {
            VNumber = 1;
        } else {
            VNumber = 0;
        }
        con.close();
    } catch (Exception Ex) {
        JOptionPane.showMessageDialog(this, Ex);
    }
}*/

    
   /* private void VotingButtonMouseClicked(java.awt.event.MouseEvent evt) {
        VCheck(); // Check if the user has already voted

        if (Key == -1) {
            JOptionPane.showMessageDialog(this, "Select the Candidate");
        } else if (VNumber > 0) {
            JOptionPane.showMessageDialog(this, "Duplicate Votes Not Accepted!!!");
        } else {
            try {
                VCount(); // Count the vote
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys", "root", "Kaavya@06");
                PreparedStatement Add = con.prepareStatement("INSERT INTO votes (VoteId, voterId, ElectId, candidateId) VALUES (?, ?, ?, ?)");
                
                Add.setInt(1, VId);
                Add.setString(2, VotingId);
                Add.setInt(3, ElectId);
                Add.setInt(4, Key);
                
                int row = Add.executeUpdate();
                if (row > 0) {
                    Bravo.setVisible(true); // Show success message
                    DisplayCandidates();
                }
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error in Voting: " + e.getMessage());
            } finally {
                try {
                    con.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
*/
    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {                                      
        new Login().setVisible(true);
        this.dispose();
    }                                     

    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VotingCandidates.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VotingCandidates.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VotingCandidates.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VotingCandidates.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VotingCandidates().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JLabel Bravo;
    private javax.swing.JButton VoteButton;
    private javax.swing.JTable VoteTable;
    private javax.swing.JButton VotingButton;
    private javax.swing.JLabel YourCN;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration                   
}
