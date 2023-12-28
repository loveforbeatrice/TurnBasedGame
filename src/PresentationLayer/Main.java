package PresentationLayer;

import BusinessLayer.Human;
import BusinessLayer.Opponent;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        TBGame tb = new TBGame();
        TBGame.Initializer initializer = tb.new Initializer();
        ArrayList<Opponent> oplist = initializer.createOpponents();
        System.out.println(oplist);
        ArrayList<Human> humlist = initializer.createHumans();
        System.out.println(humlist);
    }
}
