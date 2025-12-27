package controller.logic;

import model.entities.Ghost;
import model.entities.Position;
import model.PlayingModel;

public class TunnelController {

    private static final Position LEFT_TUNNEL  = new Position(0, 11);
    private static final Position RIGHT_TUNNEL = new Position(22, 11);

    private final PlayingModel model;

    public TunnelController(PlayingModel model) {
        this.model = model;
    }

    // update player position when going through a tunnel
    public void updatePlayerTunnel() {
        Position pos = model.getPlayer().getPosition();
        if (pos.equals(LEFT_TUNNEL)) {
            model.getPlayer().setPosition(new Position(RIGHT_TUNNEL.getX(), RIGHT_TUNNEL.getY()));
        } else if (pos.equals(RIGHT_TUNNEL)) {
            model.getPlayer().setPosition(new Position(LEFT_TUNNEL.getX(), LEFT_TUNNEL.getY()));
        }
    }

    // update ghost positions when going through a tunnel
    public void updateGhostTunnels() {
        for (Ghost g : model.getGhosts()) {
            Position pos = g.getPosition();
            if (pos.equals(LEFT_TUNNEL)) {
                g.setPosition(new Position(RIGHT_TUNNEL.getX() - 1, RIGHT_TUNNEL.getY()));
                g.setLastDirection(null); // reset last direction
            } else if (pos.equals(RIGHT_TUNNEL)) {
                g.setPosition(new Position(LEFT_TUNNEL.getX() + 1, LEFT_TUNNEL.getY()));
                g.setLastDirection(null); // reset last direction
            }
        }
    }

    // check if player is currently in a tunnel
    public boolean isPlayerInTunnel() {
        Position p = model.getPlayer().getPosition();
        return p.getY() == 11 && (p.getX() == LEFT_TUNNEL.getX() || p.getX() == RIGHT_TUNNEL.getX());
    }

    // check if a ghost is currently in a tunnel
    public boolean isGhostInTunnel(Ghost g) {
        Position p = g.getPosition();
        return p.getY() == 11 && (p.getX() == LEFT_TUNNEL.getX() || p.getX() == RIGHT_TUNNEL.getX());
    }
}
