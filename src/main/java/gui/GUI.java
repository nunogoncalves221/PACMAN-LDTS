package gui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;

public interface GUI {
    void clear();
    void refresh();
    void close();

    void setColor(TextColor color);
    void drawText(int x, int y, String text);
    void drawCharacter(int x, int y, char c);

    char getLastKeyPressed();
    KeyStroke pollInput();     // <-- NOVO

    int getWidth();
    int getHeight();

}
