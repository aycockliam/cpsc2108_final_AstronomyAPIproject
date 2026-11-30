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

    // Panels
    private final JPanel leftPanel = new JPanel();
    private final JPanel topPanel = new JPanel();
    private final HomePanel homePanel = new HomePanel(window);
    private final ExoplanetPanel exoplanetPanel = new ExoplanetPanel();
    private final WeatherPanel weatherPanel = new WeatherPanel();
    private final NEOPanel neoPanel = new NEOPanel();
    private CardLayout card = new CardLayout();
    private JPanel mainContainer = new JPanel(card);

    // Keys.
    // The default is Liam's.
    // A user can put their own in.

    // Left panel buttons
    private JButton homeButton = new JButton("Home");
    private JButton exoplanetButton = new JButton("Exoplanets");
    private JButton weatherButton = new JButton("Weather");
    private JButton neoButton = new JButton("NeoWs");

    public Window() {
        // Learned from Java Code Junkie
        // https://www.youtube.com/@JavaCodeJunkie
        
        // Set up the window.
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setTitle("Hello World!");
        
        // Make left pane.
        initializeLeftPanelListeners();
        makeLeftPane();
        makeTopPanel();

        // Add the panels to the card container.
        mainContainer.add(homePanel, "HOME");
        mainContainer.add(exoplanetPanel, "EXOPLANET");
        mainContainer.add(weatherPanel, "WEATHER");
        mainContainer.add(neoPanel, "NEO");

        // Add the panel to the window.
        window.add(leftPanel, BorderLayout.WEST);
        window.add(topPanel, BorderLayout.NORTH);
        window.add(mainContainer, BorderLayout.CENTER);
        // mainContainer.setBackground(Color.BLACK);

        window.setSize(500, 500);
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        //window.pack();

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
        weatherButton.addActionListener((ActionEvent e) -> {
            card.show(mainContainer, "NEO");
        });

        


    }

    private void makeLeftPane() {
        // The left panel is meant to be on screen the entire time.

        // Set up left panel.
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.white);
        leftPanel.add(homeButton);
        leftPanel.add(exoplanetButton);
        leftPanel.add(weatherButton);
        leftPanel.add(neoButton);

        // Align Buttons
        homeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        exoplanetButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        weatherButton.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void makeTopPanel() {
        
        JTextField field = new JTextField(40);
        JButton confirm = new JButton("Confirm");

        topPanel.add(field);
        topPanel.add(confirm);
    }
}
