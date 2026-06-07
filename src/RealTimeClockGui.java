import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class RealTimeClockGui{
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Real-Time Clock");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        
        JLabel timeLabel = new JLabel();
        timeLabel.setFont(new Font("Serif", Font.BOLD, 40));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        
        frame.add(timeLabel);

        
        frame.setVisible(true);

        
        Timer timer = new Timer(1000, e -> {
            
            String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

            
            timeLabel.setText(time);
        });

        
        timer.start();
    }
}
