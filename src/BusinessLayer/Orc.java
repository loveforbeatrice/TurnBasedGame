package BusinessLayer;

public class Orc extends Opponent{

    public Orc() {
        super();
    }

    public void special(Human<Weapon> HumanBeingAttacked,Turn turn){
        if(HumanBeingAttacked.isGuard()){
            HumanBeingAttacked.setPoint((int)(HumanBeingAttacked.getPoint()-getAttack()*2*0.25));
            skipNextTurn(turn);
        }
        else{
            HumanBeingAttacked.setPoint(HumanBeingAttacked.getPoint()-getAttack()*2);
            skipNextTurn(turn);
        }
    }
}
