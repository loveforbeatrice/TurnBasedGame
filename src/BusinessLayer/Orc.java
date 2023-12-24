package BusinessLayer;

public class Orc extends Opponent{

    public Orc(Turn turn) {
        super(turn);
    }

    public void special(Human HumanBeingAttacked){
        if(HumanBeingAttacked.isGuard()){
            HumanBeingAttacked.setPoint((int)(HumanBeingAttacked.getPoint()-getAttack()*0.25));
            getTurn().getAttackModifier().specialMemberAttack(2);
        }
        else{
            HumanBeingAttacked.setPoint(HumanBeingAttacked.getPoint()-getAttack());
            getTurn().getAttackModifier().specialMemberAttack(2);
        }
    }
}
