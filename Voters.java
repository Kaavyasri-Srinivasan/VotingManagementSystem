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

/**
 *
 * @author USER
 */
public class Voters extends javax.swing.JFrame {

    /**
     * Creates new form Voters
     */
    public Voters() {
        initComponents();
        GetElections();
        DisplayVoters();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        VoterName = new javax.swing.JTextField();
        VoterDOB = new javax.swing.JTextField();
        VoterId = new javax.swing.JTextField();
        WardNo = new javax.swing.JTextField();
        AddButton = new javax.swing.JButton();
        EditButton = new javax.swing.JButton();
        DeleteButton = new javax.swing.JButton();
        BackButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        VotersTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        VElectionCb = new javax.swing.JComboBox<>();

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
                .addGap(389, 389, 389)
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
        jLabel1.setForeground(new java.awt.Color(0, 102, 102));
        jLabel1.setText("Managing Voters");

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel2.setText("Name");

        jLabel4.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel4.setText("Date Of Birth");

        jLabel5.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel5.setText("VoterId");

        jLabel6.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel6.setText("Ward No.");

        AddButton.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        AddButton.setText("ADD");
        AddButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AddButtonMouseClicked(evt);
            }
        });
        AddButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddButtonActionPerformed(evt);
            }
        });

        EditButton.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        EditButton.setText("EDIT");
        EditButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EditButtonMouseClicked(evt);
            }
        });

        DeleteButton.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        DeleteButton.setText("DELETE");
        DeleteButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DeleteButtonMouseClicked(evt);
            }
        });
        DeleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteButtonActionPerformed(evt);
            }
        });

        BackButton.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        BackButton.setText("BACK");
        BackButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BackButtonMouseClicked(evt);
            }
        });
        BackButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackButtonActionPerformed(evt);
            }
        });

        VotersTable.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        VotersTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Name", "Date Of Birth", "Voter Id", "Ward No.", "Election"
            }
        ));
        VotersTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                VotersTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(VotersTable);

        jLabel7.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel7.setText("Elections");

        VElectionCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECT ELECTION","CURRENT ELECTION" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(AddButton)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel2)
                        .addComponent(jLabel4)
                        .addComponent(jLabel5)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BackButton)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(EditButton)
                                .addGap(18, 18, 18)
                                .addComponent(DeleteButton))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(VoterName)
                            .addComponent(VoterDOB, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                            .addComponent(VoterId)
                            .addComponent(WardNo)
                            .addComponent(VElectionCb, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(215, 215, 215))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(VoterName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(VoterDOB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(VoterId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(WardNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(VElectionCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(EditButton)
                            .addComponent(DeleteButton)
                            .addComponent(AddButton))
                        .addGap(28, 28, 28)
                        .addComponent(BackButton))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        
     private void GetElections(){
            try{
                con=DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
                St=(Statement) con.createStatement();
                String Query="Select * from Electiontb";
                Rs =St.executeQuery(Query);
                while(Rs.next())
                {
                    String ElectId=Rs.getString("VId");
                    VElectionCb.addItem(ElectId);
                }
            }catch(Exception e){
                
            }
        }
    Connection con=null;
    PreparedStatement pst=null;
    ResultSet Rs= null;
    Statement St=null;
    
   private void DisplayVoters(){ 
        try{
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
            St = con.createStatement();
            Rs=St.executeQuery("Select * from votertb");
            //VotersTable.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(Rs));
        }catch(Exception e){
            
        }
    }
    int VId;
   Statement St1=null;
   ResultSet Rs1=null;
   private void VoterCount()
    {
    try{
        St1=con.createStatement();
        Rs1=St1.executeQuery("select MAX(VId) from votertb");
        Rs1.next();
        VId=Rs1.getInt(1)+1;
    }catch(Exception Ex)
    {
        
    }//Rs1.getInt(1)+1
}
   private void BackButtonActionPerformed(java.awt.event.ActionEvent evt) {                                          
        // TODO add your handling code here:
    } 
    private void AddButtonActionPerformed(java.awt.event.ActionEvent evt) {                                          
        // TODO add your handling code here:
    }                                         

    private void DeleteButtonActionPerformed(java.awt.event.ActionEvent evt) {                                             
        // TODO add your handling code here:
    }                                            

    private void AddButtonMouseClicked(java.awt.event.MouseEvent evt) {                                       
       if(VoterName.getText().isEmpty()||VoterDOB.getText().isEmpty()||VoterId.getText().isEmpty()||WardNo.getText().isEmpty()||VElectionCb.getSelectedIndex()==-1)
        {
            JOptionPane.showMessageDialog(this,"Missing Information");
        }
        else
        {
            //JOptionPane.showMessageDialog(this,"Voter registered");
            try{
                VoterCount();
                con=DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
                PreparedStatement Add=con.prepareStatement("insert into votertb values(?,?,?,?,?,?)");
                Add.setInt(1,VId);
                Add.setString(2,VoterName.getText());
                Add.setString(3,VoterDOB.getText());
                Add.setInt(4,Integer.valueOf(VoterId.getText()));
                Add.setString(5,WardNo.getText());
                Add.setString(6,VElectionCb.getSelectedItem().toString());
                
                int row=Add.executeUpdate();
                JOptionPane.showMessageDialog(this,"Voter Registered");
                con.close();
                DisplayVoters();
            }
            catch(Exception ex){
                JOptionPane.showMessageDialog(this,ex);
                //Logger.getLogger(Candidates.class.getName()).log(Level.SEVERE, null,ex);
            }
            
        }
                            
    }                                      
int Key=-1;
    /*private void DeleteButtonMouseClicked(java.awt.event.MouseEvent evt) {                                          
        if(Key==-1){
            JOptionPane.showMessageDialog(this, "Select the election to be deleted");
        }
        else{
            try{
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
                String Query="Deleted from candidatetb where CId ="+Key;
                Statement Del=con.createStatement();
                Del.executeUpdate(Query);
                JOptionPane.showMessageDialog(this, "Voter Deleted Successfully");
                
            }catch(Exception e){
                JOptionPane.showMessageDialog(this, e);
                
            }
        }
    }  */
    private void DeleteButtonMouseClicked(java.awt.event.MouseEvent evt) {                                      
    if(Key == -1){
        JOptionPane.showMessageDialog(this, "Select the voter to be deleted");
    } else {
        try {
            // Establish the connection
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");

            // Correct query to delete a specific row based on EId
            String Query = "DELETE FROM votertb WHERE VId = " + Key;
            Statement Del = con.createStatement();
            Del.executeUpdate(Query);

            // Display success message
            JOptionPane.showMessageDialog(this, "Voter Deleted Successfully");
        } catch (Exception e) {
            // Handle exception
            JOptionPane.showMessageDialog(this, e);
        }
    }
}

    private void VotersTableMouseClicked(java.awt.event.MouseEvent evt) {                                         
        DefaultTableModel model = (DefaultTableModel)VotersTable.getModel();
        int MyIndex=VotersTable.getSelectedRow();
        
        Key = Integer.valueOf(model.getValueAt(MyIndex, 0).toString());
        VoterName.setText(model.getValueAt(MyIndex, 1).toString());
        VoterDOB.setText(model.getValueAt(MyIndex,2).toString());
        //VoterId=Integer.valueOf(model.getValueAt(MyIndex, 3).toString());
        VoterId.setText(model.getValueAt(MyIndex,3).toString());
        WardNo.setText(model.getValueAt(MyIndex,4).toString());
        VElectionCb.setSelectedItem(model.getValueAt(MyIndex,5).toString());
        
    } 
    private void EditButtonMouseClicked(java.awt.event.MouseEvent evt) {                                        
         if(Key==-1|| VoterName.getText().isEmpty()||VoterDOB.getText().isEmpty()||WardNo.getText().isEmpty()||VElectionCb.getSelectedIndex()==-1){
            JOptionPane.showMessageDialog(this, "Missing Information");
        }
        else{
            try{
                //Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
                String Query="Update votertb set VId=?,Name=?, DOB=?,VoterId=?,WardNo=?,Election=? where VId="+Key;
                
                PreparedStatement UpdateQuery=con.prepareStatement(Query);
                UpdateQuery.setInt(1,Key);
                UpdateQuery.setString(2, VoterName.getText());
                UpdateQuery.setString(3,VoterDOB.getText());
                UpdateQuery.setInt(4,Integer.valueOf(VoterId.getText()));
                UpdateQuery.setString(5,WardNo.getText());
                UpdateQuery.setString(6,VElectionCb.getSelectedItem().toString());
                
                UpdateQuery.executeUpdate();
                JOptionPane.showMessageDialog(this, "Eleciton Updated Successfully");
                DisplayVoters();
            }catch(Exception e){
                JOptionPane.showMessageDialog(this, e);
                
            }
}
    }   

    /*private void EditButtonMouseClicked(java.awt.event.MouseEvent evt) {                                        
        if(VoterName.getText().isEmpty()||VoterDOB.getText().isEmpty()||VoterId.getText().isEmpty()||WardNo.getText().isEmpty()||VElectionCb.getSelectedIndex()==-1 ){
            JOptionPane.showMessageDialog(this, "Missing Information");
        }
        else{
            try{
                //Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/votmansys","root","Kaavya@06");
                String Query="Update votertb set VId=?, Name=?,DOB=? VoterId=?,WardNo=?,Election=? where VId="+Key;
                
                PreparedStatement UpdateQuery=con.prepareStatement(Query);
                UpdateQuery.setInt(1, VId);
                UpdateQuery.setString(2, VoterName.getText());
                UpdateQuery.setString(3,VoterDOB.getText());
                UpdateQuery.setString(4,VoterId.getText());
                UpdateQuery.setString(5,WardNo.getText());
                //UpdateQuery.setString(4,CandidateGender.getSelectedItem().toString());
                UpdateQuery.setString(6,VElectionCb.getSelectedItem().toString());
                //UpdateQuery.setInt(6,Key);
                UpdateQuery.executeUpdate();
                if(UpdateQuery.executeUpdate()==1){
                    JOptionPane.showMessageDialog(this, "Voter Updated Successfully");
                    DisplayVoters();
                }
                else{
                    JOptionPane.showMessageDialog(this,"Missing Information");
                }
            }catch(Exception e){
                JOptionPane.showMessageDialog(this, e);
                
            }
    }        
    }*/                                       
    private void BackButtonMouseClicked(java.awt.event.MouseEvent evt) {                                      
        new ManMenu().setVisible(true);
        this.dispose();
    }
    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(Voters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Voters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Voters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Voters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Voters().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton AddButton;
    private javax.swing.JButton BackButton;
    private javax.swing.JButton DeleteButton;
    private javax.swing.JButton EditButton;
    private javax.swing.JComboBox<String> VElectionCb;
    private javax.swing.JTextField VoterDOB;
    private javax.swing.JTextField VoterId;
    private javax.swing.JTextField VoterName;
    private javax.swing.JTable VotersTable;
    private javax.swing.JTextField WardNo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration                   
}

