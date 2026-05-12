package Vistas.SideBar;

import javax.swing.*;
import java.awt.*;

public class SideBar {
    public JPanel sidebar = new JPanel();

    public SideBar() {
        sidebar.setLayout(new BorderLayout());
        sidebar.setBackground(new Color(18, 24, 40));
        sidebar.setPreferredSize(new Dimension(230, 0));

        sidebar.add(buildTop(), BorderLayout.NORTH);
        sidebar.add(buildBottom(), BorderLayout.SOUTH);
    }

    private JPanel buildTop() {
        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        top.add(buildLogo());
        top.add(Box.createVerticalStrut(16));
        top.add(buildMenu());

        return top;
    }

    private JPanel buildLogo() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 16));
        panel.setOpaque(false);

        JLabel icon = new JLabel("🔧");
        icon.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JLabel text = new JLabel("AutoGestor");
        text.setFont(new Font("Segoe UI", Font.BOLD, 17));
        text.setForeground(Color.WHITE);

        panel.add(icon);
        panel.add(text);
        return panel;
    }

    private JPanel buildMenu() {
        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("MENÚ PRINCIPAL");
        label.setForeground(new Color(100, 116, 139));
        label.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        label.setBorder(BorderFactory.createEmptyBorder(0, 20, 8, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        menu.add(label);

        // Botones con íconos
        menu.add(crearBoton("tablero.png", "Dashboard", false));
        menu.add(crearBoton("inventario.png", "Inventario", false));
        menu.add(crearBoton("pedidos.png", "Pedidos", false));
        menu.add(crearBoton("cuenta.png", "Tienda y Personal", false));
        menu.add(crearBoton("configuracion.png", "Configuración", false));

        return menu;
    }

    private JPanel crearBoton(String nombreImagen, String texto, boolean activo) {
        JPanel wrapper = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (activo) {
                    g2.setColor(new Color(59, 130, 246));
                    g2.fillRoundRect(10, 2, getWidth() - 20, getHeight() - 4, 10, 10);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        wrapper.setOpaque(false);
        wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        wrapper.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel content = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        content.setOpaque(false);


        JLabel iconLabel = new JLabel();
        iconLabel.setPreferredSize(new Dimension(24, 24));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            java.net.URL img = getClass().getResource("/Icon/" + nombreImagen);
            if (img != null) {
                ImageIcon icon = new ImageIcon(img);
                Image image = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
                iconLabel.setIcon(new ImageIcon(img));
            }
        }catch (Exception e){
            System.err.println("Error al obtener el imagen: "+e.getMessage());
        }

        JLabel textLabel = new JLabel(texto);
        textLabel.setFont(new Font("Segoe UI", activo ? Font.BOLD : Font.PLAIN, 13));
        textLabel.setForeground(activo ? Color.WHITE : new Color(148, 163, 184));

        content.add(iconLabel);
        content.add(textLabel);
        wrapper.add(content);

        // Hover para botones no activos
        if (!activo) {
            wrapper.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                    wrapper.setOpaque(true);
                    wrapper.setBackground(new Color(30, 40, 60));
                    wrapper.repaint();
                }
                @Override public void mouseExited(java.awt.event.MouseEvent e) {
                    wrapper.setOpaque(false);
                    wrapper.repaint();
                }
            });
        }

        return wrapper;
    }

    private JPanel buildBottom() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 14));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(30, 41, 59)));

        // Avatar circular con iniciales
        JLabel avatar = new JLabel("AD") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(59, 130, 246));
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
                FontMetrics fm = g2.getFontMetrics();
                String t = getText();
                g2.drawString(t, (getWidth() - fm.stringWidth(t)) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        };
        avatar.setPreferredSize(new Dimension(36, 36));
        avatar.setOpaque(false);

        // Nombre y rol
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel nombre = new JLabel("Admin Usuario");
        nombre.setFont(new Font("Segoe UI", Font.BOLD, 12));
        nombre.setForeground(Color.WHITE);

        JLabel rol = new JLabel("Tienda Central");
        rol.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        rol.setForeground(new Color(148, 163, 184));

        info.add(nombre);
        info.add(rol);

        panel.add(avatar);
        panel.add(info);
        return panel;
    }

    public JPanel getSidebar() {
        return sidebar;
    }
}