import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class toDoList extends JFrame {
    private JTextField itemInput;
    private JPanel mainPanel;
    private JButton addButton;
    private JList<String> itemsList;
    private JButton deleteButton;
    private JLabel countLabel;
    private JPanel southPanel;
    private JPanel northPanel;
    private JScrollPane scrollPane;

    private DefaultListModel<String> listModel;

    public toDoList() {
        setContentPane(mainPanel);
        setTitle("ShoppingList");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);

        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        updateCounter();

        addButton.addActionListener(e -> {
            String text = itemInput.getText().trim();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
                updateCounter();
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
                updateCounter();
            }
        });

        itemsList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = itemsList.locationToIndex(e.getPoint());
                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });

        setVisible(true);
    }

    private void updateCounter() {
        countLabel.setText("Zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new toDoList());
    }
}
