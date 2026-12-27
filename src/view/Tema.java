package view;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

// culorile si stilul folosite in toata aplicatia
public class Tema {
    public static final Color ACCENT = new Color(225, 29, 46);   // rosu
    public static final Color GALBEN = new Color(245, 197, 66);  // stelele de la note
    public static final Color MENIU = new Color(10, 10, 10);
    public static final Color CASUTA = new Color(32, 32, 32);
    public static final Color TEXT_GRI = new Color(160, 160, 160);

    public static void aplica() {
        Map<String, String> stil = new HashMap<>();
        stil.put("@background", "#141414");
        stil.put("@accentColor", "#e11d2e");

        // colturi rotunjite
        stil.put("Button.arc", "12");
        stil.put("Component.arc", "12");
        stil.put("TextComponent.arc", "12");

        // spatiu in interiorul butoanelor
        stil.put("Button.margin", "6,16,6,16");

        // tabele si scroll
        stil.put("Table.showHorizontalLines", "true");
        stil.put("ScrollBar.width", "10");
        stil.put("ScrollPane.border", "0,0,0,0");

        FlatLaf.setGlobalExtraDefaults(stil);
        FlatDarkLaf.setup();
    }
}