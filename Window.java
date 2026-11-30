import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Window {
    // Window
    private final JFrame window = new JFrame();

    // Panels & co.
    private final JPanel leftPanel = new JPanel();
    private final JPanel topPanel = new JPanel();
    private final HomePanel homePanel = new HomePanel(window);
    private final ExoplanetPanel exoplanetPanel = new ExoplanetPanel(this);
    private final WeatherPanel weatherPanel = new WeatherPanel(this);
    private final NEOPanel neoPanel = new NEOPanel(this);
    private final pastPanel pastPanel = new pastPanel(this);
    private final CardLayout card = new CardLayout();
    private final JPanel mainContainer = new JPanel(card);
    private final String defaultKey = "WfbWMjfkmfqgrqNQWhjMhPdJHTdgNGtkM8MCNNqK";
    private String key = defaultKey; // Set so that passes without interaction are accounted.

    // Left panel buttons
    private final JButton homeButton = new JButton("Home");
    private final JButton exoplanetButton = new JButton("Exoplanets");
    private final JButton weatherButton = new JButton("Weather");
    private final JButton neoButton = new JButton("NeoWs");
    private final JButton pastButton = new JButton("Past");

    public Window() {

        // Set up the window.
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setTitle("Hello World!");
        
        // Make left & top panel.
        initializeLeftPanelListeners();
        makeLeftPanel();
        makeTopPanel();

        // Add the panels to the card container.
        mainContainer.add(homePanel, "HOME");
        mainContainer.add(exoplanetPanel, "EXOPLANET");
        mainContainer.add(weatherPanel, "WEATHER");
        mainContainer.add(neoPanel, "NEO");
        mainContainer.add(pastPanel, "PAST");


        // Add the panel to the window.
        window.add(leftPanel, BorderLayout.WEST);
        window.add(topPanel, BorderLayout.NORTH);
        window.add(mainContainer, BorderLayout.CENTER);


        window.setSize(500, 500);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private void initializeLeftPanelListeners() {
        // This method mainly is here for clarity of the constructor since the code is not clean.,
        // Make Action Listeners for the buttons.
        // Lambda expressions were implemented at VSCode's suggestion.
        
        // Home button.
        homeButton.addActionListener((ActionEvent e) -> {
            card.show(mainContainer, "HOME");
        });

        // Exoplanet button.
        exoplanetButton.addActionListener((ActionEvent e) -> {
            card.show(mainContainer, "EXOPLANET");
        });

        // Weather button.
        weatherButton.addActionListener((ActionEvent e) -> {
            card.show(mainContainer, "WEATHER");
        });

        // NEO button.
        neoButton.addActionListener((ActionEvent e) -> {
            card.show(mainContainer, "NEO");
        });

        // Past Queries button
        pastButton.addActionListener((ActionEvent e) -> {
            card.show(mainContainer, "PAST");
        });
    }

    private void makeLeftPanel() {
        // The left panel is meant to be on screen the entire time.

        // Set up left panel.
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.white);
        leftPanel.add(homeButton);
        leftPanel.add(exoplanetButton);
        leftPanel.add(weatherButton);
        leftPanel.add(neoButton);
        leftPanel.add(pastButton);

        // Align Buttons
        homeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        exoplanetButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        weatherButton.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void makeTopPanel() {
    
        JTextField field = new JTextField(40);
        field.setText(defaultKey);
        JButton confirm = new JButton("Confirm");
        JButton reset = new JButton("Reset");

        topPanel.add(field);
        topPanel.add(confirm);
        topPanel.add(reset);

        // Confirm changes the key.
        confirm.addActionListener((ActionEvent e) -> {
            if (!field.getText().equals("")){
                key = field.getText();
                System.out.println(key);
            }
        });

        // Reset Key to default.
        reset.addActionListener((ActionEvent e) -> {
            field.setText(defaultKey);
        });
    }

    public String getKey() {
        return key;
    }
}
