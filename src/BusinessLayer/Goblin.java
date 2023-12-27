package BusinessLayer;

public class Goblin extends Opponent{

    public Goblin() {
        super();
    }

    public void special(Human<Weapon> HumanBeingAttacked, Turn turn) {
        if(HumanBeingAttacked.isGuard()){
            HumanBeingAttacked.setPoint((int)(HumanBeingAttacked.getPoint()-(0.7*getAttack())*0.25));
           // getTurn().getAttackModifier().specialMemberAttack(3);
        }
        else{
            HumanBeingAttacked.setPoint((int)(HumanBeingAttacked.getPoint()-getAttack()*0.7));
         //   getTurn().getAttackModifier().specialMemberAttack(3);
        }
    }
}