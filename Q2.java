import java.awt.*;
import java.awt.event.*;

class SimpleAWTApp extends Frame implements ActionListener {
    Label l;
    TextField t;
    Button b;
    String sanskarsingh;


    public SimpleAWTApp() {
        sanskarsingh = "AWT App";
        setTitle(sanskarsingh);
        
        setLayout(new FlowLayout());
        
        l = new Label("Enter your name:");
        t = new TextField(12);
        b = new Button("Click Me");
        
        add(l);
        add(t);
        add(b);
        
        b.addActionListener(this);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        
        setSize(400, 300);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        String name = t.getText();
        System.out.println("Hello, " + name);
    }
    
    public static void main(String[] args) {
        new SimpleAWTApp();
    }
}
