import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.HierarchyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class DialogTheme {

    private static final Color NAVY = new Color(0, 15, 46);
    private static final Color FIELD_BG = new Color(23, 42, 70);
    private static final Color FIELD_LINE = new Color(51, 65, 85);
    private static final Color GOLD = new Color(0xF5B301);
    private static final Color GOLD_HOVER = new Color(0xFFC933);
    private static final Color SECONDARY_HOVER = new Color(33, 58, 98);
    private static final String FONT = "Segoe UI";

    private static boolean installed = false;

    private DialogTheme() {
    }

    public static void install() {

        if (installed) {
            return;
        }

        installed = true;

        Toolkit.getDefaultToolkit().addAWTEventListener(event -> {

            if (!(event instanceof HierarchyEvent)) {
                return;
            }

            HierarchyEvent he = (HierarchyEvent) event;

            if ((he.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) == 0) {
                return;
            }

            if (he.getComponent() instanceof JOptionPane) {
                theme((JOptionPane) he.getComponent());
            }

        }, AWTEvent.HIERARCHY_EVENT_MASK);
    }


    private static void theme(JOptionPane pane) {

        if (Boolean.TRUE.equals(pane.getClientProperty("vaultify.themed"))) {
            return;
        }

        Window window = SwingUtilities.getWindowAncestor(pane);

        if (!(window instanceof JDialog)) {
            return;
        }

        pane.putClientProperty("vaultify.themed", Boolean.TRUE);

        JDialog dialog = (JDialog) window;

        boolean hasFields = containsTextField(pane);

        pane.setBackground(NAVY);
        pane.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        dialog.getContentPane().setBackground(NAVY);

        styleTree(pane, okLabelFor(dialog.getTitle()), hasFields);

        dialog.setResizable(false);
        dialog.pack();
        dialog.setLocationRelativeTo(dialog.getOwner());
    }

    private static String okLabelFor(String title) {

        if ("Create Account".equals(title)) {
            return "Create Account";
        }
        if ("Account Login".equals(title)) {
            return "Log In";
        }
        if ("Recover Account Password".equals(title)) {
            return "Reset Password";
        }

        return null;
    }

    private static boolean containsTextField(Container container) {

        for (Component c : container.getComponents()) {

            if (c instanceof JTextField) {
                return true;
            }
            if (c instanceof Container && !(c instanceof JScrollPane)
                    && containsTextField((Container) c)) {
                return true;
            }
        }

        return false;
    }

    private static void styleTree(Container container, String okLabel, boolean hasFields) {

        boolean hasButton = false;

        for (Component c : container.getComponents()) {

            if (c instanceof JButton) {

                hasButton = true;
                styleButton((JButton) c, okLabel);

            } else if (c instanceof JTextField) {

                styleField((JTextField) c);

            } else if (c instanceof JLabel) {

                styleLabel((JLabel) c, hasFields);

            } else if (c instanceof JPanel) {

                c.setBackground(NAVY);
            }

            if (c instanceof Container && !(c instanceof JScrollPane)
                    && !(c instanceof JButton)) {
                styleTree((Container) c, okLabel, hasFields);
            }
        }

        if (hasButton && container instanceof JPanel) {
            ((JPanel) container).setBorder(
                    BorderFactory.createEmptyBorder(10, 0, 10, 0)
            );
        }
    }

    private static void styleLabel(JLabel label, boolean hasFields) {

        label.setForeground(Color.WHITE);

        if (hasFields) {
            label.setFont(new Font(FONT, Font.BOLD, 14));
            label.setBorder(BorderFactory.createEmptyBorder(10, 0, 6, 0));
        } else {
            label.setFont(new Font(FONT, Font.PLAIN, 15));
        }
    }

    private static void styleField(JTextField field) {

        field.setFont(new Font(FONT, Font.PLAIN, 15));
        field.setBackground(FIELD_BG);
        field.setForeground(Color.WHITE);
        field.setCaretColor(GOLD);
        field.setSelectionColor(GOLD);
        field.setSelectedTextColor(NAVY);
        field.setBorder(fieldBorder(FIELD_LINE));
        field.setPreferredSize(new Dimension(400, 44));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(fieldBorder(GOLD));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(fieldBorder(FIELD_LINE));
            }
        });
    }

    private static javax.swing.border.Border fieldBorder(Color line) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line, 2),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        );
    }

    private static void styleButton(JButton button, String okLabel) {

        String text = button.getText();
        boolean primary = "OK".equals(text) || "Yes".equals(text);

        if ("OK".equals(text) && okLabel != null) {
            button.setText(okLabel);
        }

        button.setFont(new Font(FONT, Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 42));

        final Color base;
        final Color hover;

        if (primary) {
            base = GOLD;
            hover = GOLD_HOVER;
            button.setForeground(NAVY);
            button.setBorder(BorderFactory.createEmptyBorder());
        } else {
            base = FIELD_BG;
            hover = SECONDARY_HOVER;
            button.setForeground(GOLD);
            button.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        }

        button.setBackground(base);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(base);
            }
        });
    }
}