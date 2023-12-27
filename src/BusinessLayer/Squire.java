package BusinessLayer;

public class Squire extends Human<Weapon>{

    public Squire() {
        super();
    }




    public void specialAction(Opponent OpponentThatHumanIsAttacking,Turn turn) {
        if(OpponentThatHumanIsAttacking.isGuard()){
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-(0.5*getAttack())*0.25));
            super.normalTurn(turn);
            setStamina(10);
        }
        else{
            OpponentThatHumanIsAttacking.setPoint((int)(OpponentThatHumanIsAttacking.getPoint()-getAttack()*0.5));
           super.normalTurn(turn);
            setStamina(10);

        }
    }
}
