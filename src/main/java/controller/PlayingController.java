package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Player;
import model.PlayingModel;
import model.pellets.Pellet;
import model.pellets.PowerPellet;
import model.Ghost;
import model.playerstate.PoweredState;
import movement.PlayerMovementController;
import movement.GhostMovementController;
import controller.logic.CollisionController;
import controller.logic.InputController;
import model.Position;
import java.util.ArrayList;
import java.util.List;

public class PlayingController {

    private final PlayingModel playingModel;
    private final InputController inputController;
    private final CollisionController collisionController;
    private final PlayerMovementController playerMovementController;
    private final GhostMovementController ghostMovementController;
    private int dx = 0;
    private int dy = 0;
    private boolean pause = false;
    private boolean exit = false;

    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;
        this.inputController = new InputController();
        this.collisionController = new CollisionController(playingModel);
        this.playerMovementController = new PlayerMovementController(playingModel, collisionController);
        this.ghostMovementController = new GhostMovementController(playingModel, collisionController);
    }

    public boolean isPauseRequested() { return pause; }
    public void clearPauseRequest() { pause = false; }
    public boolean shouldExit() { return exit; }

    public boolean update(KeyStroke key) {

        if (key != null && key.getKeyType() == KeyType.Escape) {
            pause = true;
            return false;
        }

        inputController.handleInput(key);
        int nextDx = inputController.getNextDx();
        int nextDy = inputController.getNextDy();

        playerMovementController.updateDirection(nextDx, nextDy);
        playerMovementController.movePlayer();

        if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
            exit = true;
            return true; // end game
        }

        ghostMovementController.moveAllGhosts();

        if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
            exit = true;
            return true; // end game
        }

        Pellet pellet = collisionController.getCollidingPellet(playingModel.getPlayer().getPosition());
        if (pellet != null) {
            playingModel.getPellets().remove(pellet);
            playingModel.getScore().add(pellet.getValue());
        }

        PowerPellet powerPellet = collisionController.getCollidingPowerPellet(playingModel.getPlayer().getPosition());
        if (powerPellet != null) {
            playingModel.getPowerPellets().remove(powerPellet);
            playingModel.getScore().add(powerPellet.getValue());

            // activate power mode
            playingModel.getPlayer().setState(new PoweredState(200)); // duration in frames
        }

        playingModel.getPlayer().update();
        Player player = playingModel.getPlayer();
        boolean isPowered = player.getState() instanceof PoweredState;

        for (Ghost g : playingModel.getGhosts()) {
            g.setPoweredColor(isPowered);
        }



        return false;
    }

    private final int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
    private void moveGhost(Ghost ghost) {
        List<int[]> valid = new ArrayList<>();
        Position c = ghost.getPosition();

        for (int[] d : dirs) {
            Position n = c.move(d[0], d[1]);
            if (!collisionController.isCollidingWithStatic(n)) valid.add(d);
        }
    }
}
