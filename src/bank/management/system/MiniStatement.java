package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.sql.ResultSet;
import java.util.*;



public class MiniStatement extends JFrame{
    JLabel bank,mini,card, balance;
    String pinnumber;
    
     MiniStatement(String pinnumnber){
         this.pinnumber=pinnumber;
         
         setTitle("Mini Statement");
         
         setLayout(null);
         
         
         mini=new JLabel();
         add(mini);
         
         bank=new JLabel("Indian Bank");
         bank.setBounds(150,20,100,20);
         add(bank);
         
         card=new JLabel("Card Number:");
         card.setBounds(20,80,300,20);
         add(card);
         
         balance = new JLabel();
         balance.setBounds(20,400,300,20);
         add(balance);
         
       
         try{
             Conn conn = new Conn();
             int bal=0;
             ResultSet rs = conn.s.executeQuery("select * from login where pin='"+pinnumber+"'");
             while(rs.next()){
                 card.setText("Card Number:"+ rs.getString("cardnumber").substring(0,4)+ "xxxxxxxx"+ rs.getString("cardnumber").substring(12));
              if(rs.getString("type").equals("Deposit")){
                        bal+=Integer.parseInt (rs.getString("amount"));
                       }else{
                        bal-=Integer.parseInt(rs.getString("amount"));
                    }
             }
             balance.setText("Your current account balanceis Rs" +bal);
         } catch(Exception e){
             System.out.println(e);
         }
         
         try{
          Conn conn = new Conn();
           ResultSet rs =  conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
           while(rs.next()){
               mini.setText(mini.getText() + "<html>"+ rs.getString("date")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type")+ "&nbsp ;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+ rs.getString("amount")+"<br><br><html>");
           }
         } catch(Exception e){
             System.out.println(e);
         }         
         
         mini.setBounds(20,140,400,200);
         
         setSize(400,600);
         setLocation(20,20);
         getContentPane().setBackground(Color.WHITE);
         setVisible(true);
     }
    
    public static void main(String args[]){
        new  MiniStatement("");
    }
  
}

