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
    private JSONObject weatherData;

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

        JLabel weatherConditionImage = new JLabel(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\cloudy.png"));
        weatherConditionImage.setBounds(0, 125, 450, 217);
        add(weatherConditionImage);

        JLabel temperatureText = new JLabel("10 C");
        temperatureText.setBounds(0, 350, 450, 54);
        temperatureText.setFont(new Font("Dialog", Font.BOLD, 48));
        temperatureText.setHorizontalAlignment(SwingConstants.CENTER);
        add(temperatureText);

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

        //Search Button
        JButton searchButton = new JButton(loadImage("src/Assets/search.png"));

        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setBounds(375, 13, 47, 45);
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //get location from user
                String userInput = searchTextField.getText();
                if(userInput.replaceAll("\\s+", "").length() <= 0) {
                    return;
                }
                weatherData = WeatherAppAPI.getWeatherData(userInput);
                String weatherCondition = (String) weatherData.get("weather_condition");
                switch (weatherCondition) {
                    case "Clear":
                        weatherConditionImage.setIcon(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\clear.png"));
                        break;
                    case "Cloudy":
                        weatherConditionImage.setIcon(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\cloudy.png"));
                        break;
                    case "Rain":
                        weatherConditionImage.setIcon(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\rain.png"));
                        break;
                    case "Snow":
                        weatherConditionImage.setIcon(loadImage("C:\\Users\\PC_32\\Documents\\WeatherApp\\src\\Assets\\snow.png"));
                         break;
                
                    default:
                        break;
                }

                double temperature = (double) weatherData.get("temperature");
                temperatureText.setText(temperature + " C");

                weatherDesc.setText(weatherCondition);

                long humidity = (long) weatherData.get("humidity");
                humidityText.setText("<html><b>Humidity</b> " + humidity + "%</html>");

                double windspeed = (double) weatherData.get("windspeed");
                windspeedText.setText("<html><b>Windspeed</b> " + windspeed + "km/h</html>");

            }
        });
        add(searchButton);

        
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
