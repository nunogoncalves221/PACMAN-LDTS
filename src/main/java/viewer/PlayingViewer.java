package viewer;

import gui.GUI;
import model.PlayingModel;
import model.entities.StaticEntity;
import model.Ghost;
import viewer.entity.GhostViewer;
import viewer.entity.PlayerViewer;
import viewer.entity.WallViewer;

import java.util.ArrayList;
import java.util.List;

public class PlayingViewer extends Viewer<PlayingModel> {

    private final PlayerViewer playerViewer;
    private final List<WallViewer> wallViewers;
    private final List<GhostViewer> ghostViewers;

    public PlayingViewer(PlayingModel playingModel, GUI gui) {
        super(playingModel, gui);

        this.playerViewer = new PlayerViewer(playingModel.getPlayer(), gui);

        this.wallViewers = new ArrayList<>();
        for (StaticEntity s : playingModel.getStaticEntities())
            wallViewers.add(new WallViewer(s, gui));

        this.ghostViewers = new ArrayList<>();
        for (Ghost g : playingModel.getGhosts())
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
