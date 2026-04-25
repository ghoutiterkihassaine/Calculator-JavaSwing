import javax.swing.*;
import javax.swing.plaf.basic.*;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class keysPanel implements ActionListener, KeyListener {
  JButton zero,one,two,three,four,five,six,seven,eight,nine,negative,addition
  ,substraction,multiplication,division,equal,delete,reset,point,icon;

  JLabel keys;
  txtfield txtfld;

  Color normal = new Color(0, 0, 0);
  Color hover  = new Color(40, 40, 40);
  Color press  = new Color(70, 70, 70);
  Color appBg = new Color(20, 20, 20);
  Color textBg = new Color(50, 50, 50);
  Color textColor = Color.WHITE;

  // ── Accept the JFrame so we can attach the KeyListener to it ──
  public keysPanel(txtfield txtfld, JFrame frame) {
    this.txtfld = txtfld;

    keys = new JLabel();
    keys.setBorder(BorderFactory.createEmptyBorder(20,20,10,10));
    keys.setLayout(new GridLayout(4,5,5,25));

    zero = new JButton("0");
    one = new JButton("1");
    two = new JButton("2");
    three = new JButton("3");
    four = new JButton("4");
    five = new JButton("5");
    six = new JButton("6");
    seven = new JButton("7");
    eight = new JButton("8");
    nine = new JButton("9");
    equal = new JButton("=");
    reset = new JButton("reset");
    delete = new JButton("delete");
    point = new JButton(".");
    negative = new JButton("+/-");
    addition = new JButton("+");
    substraction = new JButton("-");
    division = new JButton("÷");
    multiplication = new JButton("x");

    ImageIcon rawIcon = new ImageIcon("calculator/assets/CalculatorIcon.png");
    Image scaled = rawIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
    icon = new JButton(new ImageIcon(scaled));
    icon.setToolTipText("AlGhawti");

    styleButton(zero);
    styleButton(one);
    styleButton(two);
    styleButton(three);
    styleButton(four);
    styleButton(five);
    styleButton(six);
    styleButton(seven);
    styleButton(eight);
    styleButton(nine);
    styleButton(reset);
    styleButton(addition);
    styleButton(substraction);
    styleButton(division);
    styleButton(multiplication);
    styleButton(delete);
    styleButton(point);
    styleButton(icon);
    styleButton(equal);
    styleButton(negative);

    zero.addActionListener(this);
    one.addActionListener(this);
    two.addActionListener(this);
    three.addActionListener(this);
    four.addActionListener(this);
    five.addActionListener(this);
    six.addActionListener(this);
    seven.addActionListener(this);
    eight.addActionListener(this);
    nine.addActionListener(this);
    reset.addActionListener(this);
    addition.addActionListener(this);
    substraction.addActionListener(this);
    division.addActionListener(this);
    multiplication.addActionListener(this);
    delete.addActionListener(this);
    equal.addActionListener(this);
    negative.addActionListener(this);
    point.addActionListener(this);
    icon.addActionListener(this);

    keys.add(seven);
    keys.add(eight);
    keys.add(nine);
    keys.add(reset);
    keys.add(delete);

    keys.add(four);
    keys.add(five);
    keys.add(six);
    keys.add(substraction);
    keys.add(division);

    keys.add(one);
    keys.add(two);
    keys.add(three);
    keys.add(addition);
    keys.add(multiplication);

    keys.add(negative);
    keys.add(zero);
    keys.add(point);
    keys.add(equal);
    keys.add(icon);

    keys.setBackground(appBg);
    txtfld.result.setBackground(textBg);
    txtfld.result.setForeground(textColor);
    txtfld.result.setCaretColor(Color.WHITE);

    // ── Register keyboard listener on the frame ──
    frame.addKeyListener(this);
    frame.setFocusable(true);
    frame.requestFocusInWindow();
  }

  // ── KeyListener implementation ──

  @Override
  public void keyPressed(KeyEvent e) {
    String cmd = null;

    switch (e.getKeyCode()) {
      case KeyEvent.VK_0: case KeyEvent.VK_NUMPAD0: cmd = "0"; break;
      case KeyEvent.VK_1: case KeyEvent.VK_NUMPAD1: cmd = "1"; break;
      case KeyEvent.VK_2: case KeyEvent.VK_NUMPAD2: cmd = "2"; break;
      case KeyEvent.VK_3: case KeyEvent.VK_NUMPAD3: cmd = "3"; break;
      case KeyEvent.VK_4: case KeyEvent.VK_NUMPAD4: cmd = "4"; break;
      case KeyEvent.VK_5: case KeyEvent.VK_NUMPAD5: cmd = "5"; break;
      case KeyEvent.VK_6: case KeyEvent.VK_NUMPAD6: cmd = "6"; break;
      case KeyEvent.VK_7: case KeyEvent.VK_NUMPAD7: cmd = "7"; break;
      case KeyEvent.VK_8: case KeyEvent.VK_NUMPAD8: cmd = "8"; break;
      case KeyEvent.VK_9: case KeyEvent.VK_NUMPAD9: cmd = "9"; break;
      case KeyEvent.VK_ADD:        cmd = "+"; break;
      case KeyEvent.VK_SUBTRACT:   cmd = "-"; break;
      case KeyEvent.VK_MULTIPLY:   cmd = "x"; break;
      case KeyEvent.VK_DIVIDE:     cmd = "÷"; break;
      case KeyEvent.VK_DECIMAL:    cmd = "."; break;
      case KeyEvent.VK_PERIOD:     cmd = "."; break;
      case KeyEvent.VK_ENTER:      cmd = "="; break;
      case KeyEvent.VK_BACK_SPACE: cmd = "delete"; break;
      case KeyEvent.VK_ESCAPE:     cmd = "reset"; break;
      case KeyEvent.VK_MINUS:      cmd = "-"; break;
      case KeyEvent.VK_SLASH:      cmd = "÷"; break;
    }

    // Catch shift combos: Shift+= → '+', Shift+8 → '*'
    if (e.getKeyChar() == '+') cmd = "+";
    if (e.getKeyChar() == '*') cmd = "x";

    if (cmd != null) {
      actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, cmd));
    }
  }

  @Override public void keyReleased(KeyEvent e) {}
  @Override public void keyTyped(KeyEvent e) {}

  // ── existing calculate / formatResult / actionPerformed / styleButton unchanged ──

  private double calculate(String expr) {
    ArrayList<Double> numbers = new ArrayList<>();
    ArrayList<Character> operators = new ArrayList<>();

    int i = 0;
    int len = expr.length();

    while (i < len) {
      char c = expr.charAt(i);
      boolean isUnaryMinus = (c == '-') && (numbers.isEmpty());

      if (Character.isDigit(c) || c == '.' || isUnaryMinus) {
        StringBuilder num = new StringBuilder();
        if (isUnaryMinus) { num.append('-'); i++; }
        while (i < len && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
          num.append(expr.charAt(i));
          i++;
        }
        numbers.add(Double.parseDouble(num.toString()));
      } else if (c == '+' || c == '-' || c == '×' || c == '÷') {
        operators.add(c);
        i++;
      } else {
        i++;
      }
    }

    if (numbers.isEmpty()) return 0;

    int j = 0;
    while (j < operators.size()) {
      char op = operators.get(j);
      if (op == '×' || op == '÷') {
        double a = numbers.get(j);
        double b = numbers.get(j + 1);
        double res = (op == '×') ? a * b : a / b;
        numbers.set(j, res);
        numbers.remove(j + 1);
        operators.remove(j);
      } else {
        j++;
      }
    }

    double result = numbers.get(0);
    for (int k = 0; k < operators.size(); k++) {
      char op = operators.get(k);
      double b = numbers.get(k + 1);
      result = (op == '+') ? result + b : result - b;
    }

    return result;
  }

  private String formatResult(double val) {
    if (val == Math.floor(val) && !Double.isInfinite(val)) {
      return String.valueOf((long) val);
    }
    return String.valueOf(val);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    String current = txtfld.result.getText();

    switch (e.getActionCommand()) {
      case "0": case "1": case "2": case "3": case "4":
      case "5": case "6": case "7": case "8": case "9":
        txtfld.result.setText(current + e.getActionCommand());
        break;

      case ".":
        if (!current.isEmpty()) {
          int lastOp = -1;
          for (int idx = current.length()-1; idx >= 0; idx--) {
            char ch = current.charAt(idx);
            if (ch == '+' || ch == '-' || ch == '×' || ch == '÷') {
              lastOp = idx; break;
            }
          }
          String currentNum = current.substring(lastOp + 1);
          if (!currentNum.contains(".")) {
            txtfld.result.setText(current + ".");
          }
        }
        break;

      case "+": case "-": case "x": case "÷": {
        if (!current.isEmpty()) {
          char last = current.charAt(current.length() - 1);
          String base = (last == '+' || last == '-' || last == '×' || last == '÷')
              ? current.substring(0, current.length() - 1)
              : current;
          char symbol = e.getActionCommand().equals("x") ? '×' : e.getActionCommand().charAt(0);
          txtfld.result.setText(base + symbol);
        }
        break;
      }

      case "=":
        if (!current.isEmpty()) {
          try {
            double result = calculate(current);
            txtfld.result.setText(formatResult(result));
          } catch (Exception ex) {
            txtfld.result.setText("Error");
          }
        }
        break;

      case "+/-":
        if (!current.isEmpty() && !current.equals("0")) {
          if (current.startsWith("-")) {
            txtfld.result.setText(current.substring(1));
          } else {
            txtfld.result.setText("-" + current);
          }
        }
        break;

      case "reset":
        txtfld.result.setText("");
        break;

      case "delete":
        if (current.length() >= 1) {
          txtfld.result.setText(current.substring(0, current.length() - 1));
        }
        break;

    default:
        if (e.getSource() == icon) {
            String previous = txtfld.result.getText();
            txtfld.result.setText("AlGhawti");
            Timer timer = new Timer(1000, ev -> txtfld.result.setText(previous));
            timer.setRepeats(false);
            timer.start();
        }
        break;
    }
  }

  private void styleButton(JButton btn) {
    btn.setForeground(Color.WHITE);
    btn.setFocusPainted(false);
    btn.setBorderPainted(false);
    btn.setContentAreaFilled(false);
    btn.setOpaque(false);
    btn.setRolloverEnabled(true);

    btn.setUI(new BasicButtonUI() {
      @Override
      public void paint(Graphics g, JComponent c) {
        JButton b = (JButton) c;
        ButtonModel model = b.getModel();
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (model.isPressed())       g2.setColor(press);
        else if (model.isRollover()) g2.setColor(hover);
        else                         g2.setColor(normal);

        g2.fillRoundRect(0, 0, b.getWidth(), b.getHeight(), 25, 25);
        g2.dispose();
        super.paint(g, c);
      }
    });
  }
}