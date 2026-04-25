import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;

import java.awt.*;

public class txtfield{
  JTextField result ;
  public txtfield(){
    result = new JTextField();
    result.setBorder(new CompoundBorder( new LineBorder(Color.GRAY, 2, true),
    BorderFactory.createEmptyBorder(20, 20, 20, 20)));
    result.setFont(new Font( "Segoe UI", Font.PLAIN, 40));
    result.setEditable(false);
  }
  
}