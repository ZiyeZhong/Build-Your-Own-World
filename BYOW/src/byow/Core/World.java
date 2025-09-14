package byow.Core;

import byow.TileEngine.TETile;

//import java.awt.geom.Point2D;
import java.io.Serializable;

public class World implements Serializable {
    private TETile[][] world;
    private Position avatar;

    public World(TETile[][] w, Position a) {
        this.world = w;
        this.avatar = a;
    }

    public TETile[][] world() {
        return this.world;
    }

    public Position avatar() {
        return this.avatar;
    }
}


//public class CrazyWorld implements Serializable {
//    private Posit lockedDoor;
//    private Posit player;
//    private TETile[][] world;
//
//    public CrazyWorld(Posit l, Posit p, TETile[][] w) {
//        this.lockedDoor = l;
//        this.player = p;
//        this.world = w;
//    }
//
//    public Posit lockedDoor() {
//        return this.lockedDoor;
//    }
//
//    public Posit player() {
//        return this.player;
//    }
//
//    public TETile[][] world() {
//        return this.world;
//    }
//}
