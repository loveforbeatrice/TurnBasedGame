package BusinessLayer;

public class Squire extends Human<Weapon>{

    private final String job = "Squire";
    public Squire() {
        super();
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking,Turn turn) {
            turn.setAttackModifier(0.5);
            setStamina(10);


    }
}
