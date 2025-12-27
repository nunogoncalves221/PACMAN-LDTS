package viewer;

import gui.GUI;
import model.PlayingModel;
import model.entities.StaticEntity;
import model.entities.Ghost;
import model.entities.pellets.Pellet;
import model.entities.pellets.PowerPellet;
import viewer.entities.*;

import java.util.ArrayList;
import java.util.List;

public class PlayingViewer extends Viewer<PlayingModel> {

    private final PlayerViewer playerViewer;
    private final List<WallViewer> wallViewers;
    private final List<GhostViewer> ghostViewers;
    private final List<PelletViewer> pelletViewers;
    private final List<PowerPelletViewer> powerPelletViewers;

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

        this.powerPelletViewers = new ArrayList<>();
        for (PowerPellet pp : playingModel.getPowerPellets())
            powerPelletViewers.add(new PowerPelletViewer(pp, gui));
    }

    @Override
    public void draw() {
        // draw score
        gui.drawText(0, 0, "Score: " + model.getScore().getValue());

        // draw lives in the top-right corner
        String livesText = "Lives: " + model.getLives().get();
        int x = gui.getWidth() - livesText.length();
        gui.drawText(x, 0, livesText);

        // draw walls (immutable)
        for (WallViewer wv : wallViewers)
            wv.draw();

        // draw pellets (mutable)
        pelletViewers.clear();
        for (Pellet p : model.getPellets())
            pelletViewers.add(new PelletViewer(p, gui));
        for (PelletViewer pv : pelletViewers)
            pv.draw();

        // draw power pellets (mutable)
        powerPelletViewers.clear();
        for (PowerPellet pp : model.getPowerPellets())
            powerPelletViewers.add(new PowerPelletViewer(pp, gui));
        for (PowerPelletViewer ppv : powerPelletViewers)
            ppv.draw();

        // draw ghosts (immutable for now)
        for (GhostViewer gv : ghostViewers)
            gv.draw();

        // draw player
        playerViewer.draw();
    }

}
