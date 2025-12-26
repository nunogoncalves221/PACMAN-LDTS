package controller.logic;

import model.Ghost;
import model.Position;
import model.PlayingModel;

public class TunnelController {

    private static final Position LEFT_TUNNEL  = new Position(0, 11);
    private static final Position RIGHT_TUNNEL = new Position(23, 11);

    private final PlayingModel model;

    public TunnelController(PlayingModel model) {
        this.model = model;
    }

    public void updatePlayerTunnel() {
        Position pos = model.getPlayer().getPosition();
        if (pos.equals(LEFT_TUNNEL)) {
            model.getPlayer().setPosition(RIGHT_TUNNEL);
        } else if (pos.equals(RIGHT_TUNNEL)) {
            model.getPlayer().setPosition(LEFT_TUNNEL);
        }
    }

    public void updateGhostTunnels() {
        for (Ghost g : model.getGhosts()) {
            Position pos = g.getPosition();
            if (pos.equals(LEFT_TUNNEL)) {
                g.setPosition(RIGHT_TUNNEL);
                g.setLastDirection(new int[]{-1, 0});
            } else if (pos.equals(RIGHT_TUNNEL)) {
                g.setPosition(LEFT_TUNNEL);
                g.setLastDirection(new int[]{1, 0});
            }
        }
    }

    public boolean isPlayerInTunnel() {
        Position p = model.getPlayer().getPosition();
        return p.getY() == 11 && (p.getX() == 0 || p.getX() == 23);
    }

    public boolean isGhostInTunnel(Ghost g) {
        Position p = g.getPosition();
        return p.getY() == 11 && (p.getX() == 0 || p.getX() == 23);
    }
}
