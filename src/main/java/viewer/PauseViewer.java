package viewer;


import com.googlecode.lanterna.TextColor;
import gui.GUI;
import model.PauseModel;


public class PauseViewer {


    private final PauseModel model;
    private final GUI gui;


    public PauseViewer(PauseModel model, GUI gui) {
        this.model = model;
        this.gui = gui;
    }


    public void draw() {
        gui.setColor(new TextColor.RGB(255, 255, 0));
        gui.drawText(10, 5, "PAUSE");


        int y = 12;
        for (int i = 0; i < model.getOptions().size(); i++) {
            boolean sel = (i == model.getCurrent());
            String prefix = sel ? "> " : " ";
            gui.drawText(10, y++, prefix + model.getOptions().get(i));
        }
    }
}