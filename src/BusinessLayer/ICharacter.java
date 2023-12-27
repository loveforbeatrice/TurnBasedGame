package BusinessLayer;

public interface ICharacter<W>{

    public void punch();
    public <W extends Weapon> void attackWithWeapon(Opponent opponent,W weapon,Turn turn, int input);
    public void guard();
    public void run();
    public void specialAction(Turn turn);




}
