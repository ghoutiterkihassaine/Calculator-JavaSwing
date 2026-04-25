import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
class App extends JFrame implements ActionListener{
  keysPanel keyPanel ;
  ImageIcon appicon ;
  GridBagConstraints gbc;
  txtfield txtfld;
  
  

  App(){
    
    appicon = new ImageIcon("calculator/assets/CalculatorIcon.png");
    this.setLayout(new GridBagLayout());
    this.setSize(500, 700);
    this.setIconImage(appicon.getImage());
    this.setTitle("Calculator Java-Swing");
    this.setResizable(false);

    Color appBg = new Color(20, 20, 20);

    gbc = new GridBagConstraints();
    
    gbc.gridheight = 30; 
    gbc.gridwidth = 500;
    gbc.gridx = 250;
    gbc.gridy = 100;
    gbc.weightx = 0.6;
    gbc.weighty = 0.6;
    gbc.fill = GridBagConstraints.BOTH;
    gbc.insets = new Insets(20, 20, 20, 20);

    txtfld = new txtfield();

    this.add(txtfld.result,gbc);
    keyPanel = new keysPanel(txtfld, this);
    
    gbc.gridheight = 500; 
    gbc.gridwidth = 500;
    gbc.gridx = 250;
    gbc.gridy = 550;
    gbc.weightx = 8.0;
    gbc.weighty = 8.0;
    gbc.fill = GridBagConstraints.BOTH;
    gbc.insets = new Insets(2, 2, 2, 2);
    this.add(keyPanel.keys,gbc);
    
    this.getContentPane().setBackground(appBg);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);
    this.setVisible(true);
  }

  public static void main(String[] args) {
    new App();
  }

  @Override
  public void actionPerformed(ActionEvent e) {
      keyPanel.actionPerformed(e);
  }

  
  
}

