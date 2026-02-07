import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Model model = new Model();
            Control control = new Control(model);
            RumourListView mainView = new RumourListView(control);
            mainView.setVisible(true);
        });
    }
}
