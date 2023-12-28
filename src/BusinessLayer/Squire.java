package BusinessLayer;

public class Squire extends Human<Weapon>{
    private final String job = "Squire";
    private final String generalType = "human";

    public Squire() {super();}

    public void specialAction(Opponent OpponentThatHumanIsAttacking, Turn turn) {
            turn.setAttackModifier(0.5);
            setStamina(10);
    }
    @Override
    public String getGeneralType() {return generalType;}
    @Override
    public String getJob() {return job;}
}
