package model.factory;

import model.Ghost;
import model.Position;
import model.pellets.Pellet;

import java.util.ArrayList;
import java.util.List;

public class PelletFactory {

    public List<Pellet> creatDefaultPellets() {
        List<Pellet> pellets = new ArrayList<>();

        // spawn four pellets
        pellets.add(new Pellet(new Position(6, 7)));
        pellets.add(new Pellet(new Position(6, 9)));
        pellets.add(new Pellet(new Position(5, 5)));
        pellets.add(new Pellet(new Position(3, 5)));

        return pellets;
    }

}
