package PresentationLayer;

import BusinessLayer.Human;
import BusinessLayer.Opponent;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        TBGame tb = new TBGame();
        ArrayList<Opponent> oplist = tb.createOpponents();
        System.out.println(oplist);
        TBGame TBH = new TBGame();
        ArrayList<Human> humlist = TBH.createHumans();
        System.out.println(humlist);
    }
}
