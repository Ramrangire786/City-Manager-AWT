import java.awt.*;
import java.awt.event.*;

public class CityManagerAWT extends Frame implements ActionListener {

    Choice cityChoice;
    TextField textField;
    Button addBtn, deleteBtn, clearBtn;

    public CityManagerAWT() {

        setTitle(" Dropdown Example");
        setSize(400, 250);


        setLayout(new GridLayout(3, 2, 10, 10));


        cityChoice = new Choice();

        String[] cities = {
            "Pune", "Mumbai", "Delhi", "Chennai",
            "Kolkata", "Bangalore", "Hyderabad"
        };

        for (String city : cities) {
            cityChoice.add(city);
        }

        textField = new TextField(5);

        addBtn = new Button("Add");
        deleteBtn = new Button("Delete");
        clearBtn = new Button("Clear");


        addBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);


        add(new Label("Select City:"));
        add(cityChoice);

        add(new Label("Enter Your City:"));
        add(textField);


        Panel p = new Panel();
        p.setLayout(new FlowLayout());

        p.add(addBtn);
        p.add(deleteBtn);
        p.add(clearBtn);

        add(p);
        add(new Label(""));


        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {
            String city = textField.getText().trim();
            if (!city.isEmpty()) {
                cityChoice.add(city);
                textField.setText("");
            }
        }

        else if (e.getSource() == deleteBtn) {
            int index = cityChoice.getSelectedIndex();
            if (index != -1) {
                cityChoice.remove(index);
            }
        }

        else if (e.getSource() == clearBtn) {
            cityChoice.removeAll();
        }
    }

    public static void main(String[] args) {
        new CityManagerAWT();
    }
}