package de.ultimateclient.launcher;

import javax.swing.*;
import java.awt.*;

public class LauncherApp {
    private static final Color BG = new Color(18, 20, 27);
    private static final Color PANEL = new Color(29, 32, 42);
    private static final Color GREEN = new Color(80, 220, 145);
    private static String profile = "Fabric";
    private static String mode = "Vanilla";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LauncherApp::showWindow);
    }

    private static void showWindow() {
        JFrame frame = new JFrame("UltimateClient");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 580);
        frame.setMinimumSize(new Dimension(760, 500));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(PANEL);
        sidebar.setPreferredSize(new Dimension(205, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(28, 20, 20, 20));

        JLabel logo = new JLabel("ULTIMATE");
        logo.setForeground(GREEN);
        logo.setFont(new Font("SansSerif", Font.BOLD, 25));
        sidebar.add(logo);

        JLabel sub = new JLabel("CLIENT");
        sub.setForeground(Color.WHITE);
        sub.setFont(new Font("SansSerif", Font.BOLD, 16));
        sidebar.add(sub);
        sidebar.add(Box.createVerticalStrut(38));

        for (String item : new String[]{"Home", "Game Profiles", "Settings"}) {
            JButton b = new JButton(item);
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            b.setMaximumSize(new Dimension(165, 42));
            b.setFocusPainted(false);
            b.setForeground(Color.WHITE);
            b.setBackground(PANEL);
            b.setBorderPainted(false);
            sidebar.add(b);
            sidebar.add(Box.createVerticalStrut(8));
        }

        JPanel content = new JPanel();
        content.setBackground(BG);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(32, 34, 28, 34));

        JLabel heading = new JLabel("Dein Minecraft. Dein Client.");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));
        content.add(heading);

        JLabel desc = new JLabel("Wähle einen Modus und dein Spielprofil.");
        desc.setForeground(new Color(175, 181, 195));
        content.add(desc);
        content.add(Box.createVerticalStrut(28));

        content.add(label("MODUS"));
        JPanel modes = new JPanel(new GridLayout(1, 2, 14, 0));
        modes.setBackground(BG);
        modes.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        modes.add(modeCard("Vanilla Mode", "HUD, Zoom und normale Client-Optionen", "Vanilla"));
        modes.add(modeCard("Hacker Mode", "Separates Modul-Menü und Client-Optionen", "Hacker"));
        content.add(modes);
        content.add(Box.createVerticalStrut(24));

        content.add(label("SPIELPROFIL"));
        String[] profiles = {"Vanilla", "Fabric", "Forge", "NeoForge"};
        JComboBox<String> select = new JComboBox<>(profiles);
        select.setSelectedItem(profile);
        select.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        select.addActionListener(e -> profile = (String) select.getSelectedItem());
        content.add(select);
        content.add(Box.createVerticalStrut(24));

        JButton launch = new JButton("  CLIENT VORBEREITEN  ");
        launch.setFont(new Font("SansSerif", Font.BOLD, 15));
        launch.setForeground(new Color(15, 25, 20));
        launch.setBackground(GREEN);
        launch.setFocusPainted(false);
        launch.setAlignmentX(Component.LEFT_ALIGNMENT);
        launch.addActionListener(e -> JOptionPane.showMessageDialog(
            frame,
            "Auswahl: " + mode + " / " + profile
            + "\nDies ist die erste Launcher-Version."
            + "\nDer Minecraft-Start ist noch nicht integriert.",
            "UltimateClient", JOptionPane.INFORMATION_MESSAGE
        ));
        content.add(launch);

        content.add(Box.createVerticalGlue());
        JLabel footer = new JLabel("ULTIMATECLIENT • EARLY BUILD");
        footer.setForeground(new Color(115, 123, 140));
        content.add(footer);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(GREEN);
        l.setFont(new Font("SansSerif", Font.BOLD, 12));
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private static JButton modeCard(String title, String detail, String value) {
        JButton b = new JButton("<html><div style='padding:8px;width:210px'>"
            + "<b>" + title + "</b><br><br><span style='font-size:10px'>"
            + detail + "</span></div></html>");
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(Color.WHITE);
        b.setBackground(PANEL);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(new Color(65, 75, 88)));
        b.addActionListener(e -> mode = value);
        return b;
    }
}
