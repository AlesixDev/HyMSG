package dev.alesixdev.hymsg.utils;

import com.hypixel.hytale.server.core.Message;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class MessageFormatter {

    private static final Map<String, Color> COLOR_MAP = new HashMap<>();

    static {
        COLOR_MAP.put("black", Color.BLACK);
        COLOR_MAP.put("dark_blue", new Color(0, 0, 170));
        COLOR_MAP.put("dark_green", new Color(0, 170, 0));
        COLOR_MAP.put("dark_aqua", new Color(0, 170, 170));
        COLOR_MAP.put("dark_red", new Color(170, 0, 0));
        COLOR_MAP.put("dark_purple", new Color(170, 0, 170));
        COLOR_MAP.put("gold", new Color(255, 170, 0));
        COLOR_MAP.put("gray", Color.GRAY);
        COLOR_MAP.put("dark_gray", Color.DARK_GRAY);
        COLOR_MAP.put("blue", Color.BLUE);
        COLOR_MAP.put("green", Color.GREEN);
        COLOR_MAP.put("aqua", new Color(85, 255, 255));
        COLOR_MAP.put("red", Color.RED);
        COLOR_MAP.put("light_purple", new Color(255, 85, 255));
        COLOR_MAP.put("yellow", Color.YELLOW);
        COLOR_MAP.put("white", Color.WHITE);
    }

    public static Color parseColor(String colorName) {
        return COLOR_MAP.getOrDefault(colorName.toLowerCase(), Color.WHITE);
    }
}
