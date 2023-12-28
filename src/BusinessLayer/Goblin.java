package BusinessLayer;

public class Goblin extends Opponent{
    private final String type = "Goblin";

    public String getGeneralType() {
        return generalType;
    }

    private final String generalType = "opponent";

    public Goblin() {
        super();
    }

    public String getType() {
        return type;
    }

    public void special(Human<Weapon> HumanBeingAttacked, Turn turn) {
    turn.setAttackModifier(0.7);
    attack(HumanBeingAttacked,turn.getAttackModifier());
    //tbgame de kontrol sağlamamız lazım(if else) turn için

    }
}