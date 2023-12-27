package BusinessLayer;
public class Knight extends Human<Weapon> {

    public Knight() {
        super();
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking,Turn turn) {
        if(OpponentThatHumanIsAttacking.isGuard()){
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-(3*getAttack())*0.25));
            super.skipThisTurn(turn);
        }
        else{
            OpponentThatHumanIsAttacking.setPoint(OpponentThatHumanIsAttacking.getPoint()-getAttack()*3);
            super.skipThisTurn(turn);
        }
    }
}


