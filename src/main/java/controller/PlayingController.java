package controller;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.Position;
import model.Ghost;
import controller.logic.InputController;
import controller.logic.CollisionController;
import java.util.ArrayList;
import java.util.List;


public class PlayingController {


    private final PlayingModel playingModel;
    private final InputController inputController;
    private final CollisionController collisionController;


    private int dx = 0;
    private int dy = 0;
    private boolean pause = false;
    private boolean exit = false;


    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;
        this.inputController = new InputController();
        this.collisionController = new CollisionController(playingModel);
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


        Position currentPos = playingModel.getPlayer().getPosition();
        Position nextPos = currentPos.move(nextDx, nextDy);


        if (collisionController.canMoveTo(nextPos)) {
            dx = nextDx;
            dy = nextDy;
        }


        Position newPos = currentPos.move(dx, dy);
        if (collisionController.canMoveTo(newPos)) {
            playingModel.getPlayer().setPosition(newPos);
        } else {
            dx = 0;
            dy = 0;
        }


        for (Ghost g : playingModel.getGhosts()) moveGhost(g);


        if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
            exit = true;
            return true;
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