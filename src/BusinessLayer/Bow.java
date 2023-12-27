package BusinessLayer;

public class Bow extends Weapon{
    private int reduceStamina;
    public double attackType1(Turn turn){
        //Single Arrow
        reduceStamina=1;
       normalTurn(turn);

        return 0.8;
    }
    public double attackType2(Turn turn){
        //Double Arrow
        reduceStamina=3;
      skipNextTurn(turn);
       return 2.5;
        //return 2.5;
    }

    public int getReducedStamina() {
        return reduceStamina;
    }
}
