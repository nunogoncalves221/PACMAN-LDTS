package viewer;

import gui.GUI;
import model.PlayingModel;
import model.entities.StaticEntity;
import model.Ghost;
import model.pellets.Pellet;
import viewer.entity.GhostViewer;
import viewer.entity.PelletViewer;
import viewer.entity.PlayerViewer;
import viewer.entity.WallViewer;

import java.util.ArrayList;
import java.util.List;

public class PlayingViewer extends Viewer<PlayingModel> {

    private final PlayerViewer playerViewer;
    private final List<WallViewer> wallViewers;
    private final List<GhostViewer> ghostViewers;
    private final List<PelletViewer> pelletViewers;

    public PlayingViewer(PlayingModel playingModel, GUI gui) {
        super(playingModel, gui);

        this.playerViewer = new PlayerViewer(playingModel.getPlayer(), gui);

        this.wallViewers = new ArrayList<>();
        for (StaticEntity s : playingModel.getStaticEntities())
            wallViewers.add(new WallViewer(s, gui));

        this.ghostViewers = new ArrayList<>();
        for (Ghost g : playingModel.getGhosts())
            ghostViewers.add(new GhostViewer(g, gui));

        this.pelletViewers = new ArrayList<>();
        for (Pellet p : playingModel.getPellets())
            pelletViewers.add(new PelletViewer(p, gui));
    }

    @Override
    public void draw() {
        for (WallViewer wv : wallViewers)
            wv.draw();

        for (GhostViewer gv : ghostViewers)
            gv.draw();

        for (PelletViewer pv : pelletViewers)
            pv.draw();

        playerViewer.draw();
    }
}
