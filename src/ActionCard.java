import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ActionCard extends JPanel {

    private Color fill = BankingSystem.BLUE;

    public ActionCard(String title, String description,
                      Runnable onClick) {

        setOpaque(false);
        setLayout(new GridBagLayout());
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel text = new JPanel();

        text.setOpaque(false);
        text.setLayout(
                new BoxLayout(text, BoxLayout.Y_AXIS)
        );

        JLabel t = new JLabel(title);

        t.setFont(new Font(
                BankingSystem.FONT, Font.BOLD, 24
        ));

        t.setForeground(Color.WHITE);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel d = new JLabel(description);

        d.setFont(new Font(
                BankingSystem.FONT, Font.PLAIN, 14
        ));

        d.setForeground(new Color(214, 226, 255));
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        text.add(t);
        text.add(Box.createVerticalStrut(6));
        text.add(d);

        add(text);

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                fill = BankingSystem.BLUE_HOVER;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {

                fill = BankingSystem.BLUE;
                repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {

                onClick.run();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(fill);

        g2.fillRoundRect(
                0, 0, getWidth(), getHeight(),
                18, 18
        );

        g2.dispose();

        super.paintComponent(g);
    }
}
