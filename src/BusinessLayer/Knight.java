package BusinessLayer;
public class Knight extends Human {

    public Knight(Turn turn) {
        super(turn);
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking) {
        if(OpponentThatHumanIsAttacking.isGuard()){
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-(3*getAttack())*0.25));
            getTurn().getAttackModifier().specialMemberAttack(4);
        }
        else{
            OpponentThatHumanIsAttacking.setPoint(OpponentThatHumanIsAttacking.getPoint()-getAttack()*3);
            getTurn().getAttackModifier().specialMemberAttack(4);
        }
    }
}


