import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(new Runnable () {
            @Override
            public void run() {
                new WeatherApp().setVisible(true);
            
                //System.out.println(WeatherAppAPI.getLocationData("Tokyo"));

                System.out.println(WeatherAppAPI.getCurrentTime());
            }
        });
    }
}
