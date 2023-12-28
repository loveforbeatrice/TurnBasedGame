package BusinessLayer;

public class Squire extends Human<Weapon>{

    private final String job = "Squire";
    private final String generalType = "human";

    @Override
    public String getGeneralType() {
        return generalType;
    }

    public Squire() {
        super();
    }

    @Override
    public String getJob() {
        return job;
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking, Turn turn) {
            turn.setAttackModifier(0.5);
            setStamina(10);


    }
}
