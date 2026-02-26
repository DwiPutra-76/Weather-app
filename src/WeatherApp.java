import org.json.simple.JSONObject;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class WeatherApp extends JFrame {
    public WeatherApp () {
        super("Wheather App");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450,650);

        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        addGuiComponents ();
    }
    private void addGuiComponents() {
        //search field
        JTextField searchTextField = new JTextField();
        searchTextField.setBounds(15, 15, 351, 45);

        //chamge font size and style
        searchTextField.setFont(new Font("Dialog", Font.PLAIN, 24));

        add(searchTextField);

        //Search Button
        JButton searchButton = new JButton(loadImage("src/Assets/search.png"));

        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setBounds(375, 13, 47, 45);
        add(searchButton);

        JLabel weatherConditionImage = new JLabel(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\cloudy.png"));
        weatherConditionImage.setBounds(0, 125, 450, 217);
        add(weatherConditionImage);

        JLabel temperature = new JLabel("10 C");
        temperature.setBounds(0, 350, 450, 54);
        temperature.setFont(new Font("Dialog", Font.BOLD, 48));
        temperature.setHorizontalAlignment(SwingConstants.CENTER);
        add(temperature);

        JLabel weatherDesc = new JLabel("Cloudly");
        weatherDesc.setBounds(0, 405, 450, 36);
        weatherConditionImage.setFont(new Font("Dialog", Font.PLAIN, 32));
        weatherDesc.setHorizontalAlignment(SwingConstants.CENTER);
        add(weatherDesc);

        JLabel humidity = new JLabel(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\humidity.png"));
        humidity.setBounds(15, 500, 74, 66);
        add(humidity);

        JLabel humidityText = new JLabel("<html><b>Humidity</b> 100%</html>");
        humidityText.setBounds(90, 500, 85, 55);
        humidityText.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(humidityText);

        JLabel windSpeed = new JLabel(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\windspeed.png"));
        windSpeed.setBounds(220, 500, 74, 66);
        add(windSpeed);

        JLabel windspeedText = new JLabel("<html><b>Windspeed</b> 15km/h</html>");
        windspeedText.setBounds(310, 500, 85, 55);
        windSpeed.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(windspeedText);

        
    }
    private ImageIcon loadImage(String resourchPath) {
        try {
            BufferedImage image = ImageIO.read(new File(resourchPath));

            return new ImageIcon(image);
        }catch(IOException e) {
            e.printStackTrace();;
        }
        System.out.println("Could not find resource");
        return null;
    }
}
