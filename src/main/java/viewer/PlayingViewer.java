package viewer;

import gui.GUI;
import model.Model;
import model.entities.StaticEntity;
import model.ghosts.Ghost;
import viewer.entity.GhostViewer;
import viewer.entity.PlayerViewer;
import viewer.entity.WallViewer;

import java.util.ArrayList;
import java.util.List;

public class PlayingViewer extends Viewer<Model> {

    private final PlayerViewer playerViewer;
    private final List<WallViewer> wallViewers;
    private final List<GhostViewer> ghostViewers;

    public PlayingViewer(Model model, GUI gui) {
        super(model, gui);

        this.playerViewer = new PlayerViewer(model.getPlayer(), gui);

        this.wallViewers = new ArrayList<>();
        for (StaticEntity s : model.getStaticEntities())
            wallViewers.add(new WallViewer(s, gui));

        this.ghostViewers = new ArrayList<>();
        for (Ghost g : model.getGhosts())
            ghostViewers.add(new GhostViewer(g, gui));
    }

    @Override
    public void draw() {
        for (WallViewer wv : wallViewers)
            wv.draw();

        for (GhostViewer gv : ghostViewers)
            gv.draw();

        playerViewer.draw();
    }
}
