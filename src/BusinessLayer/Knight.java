package BusinessLayer;
public class Knight extends Human<Weapon> {


    private final String job = "Knight";
    public Knight() {
        super();
    }

    @Override
    public String getJob() {
        return job;
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking, Turn turn) {
        turn.setAttackModifier(3);
    }
    }

