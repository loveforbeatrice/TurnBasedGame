package BusinessLayer;

public class Hunter extends Human<Weapon> {
    private final String job = "Hunter";
    public Hunter() {
        super();
    }



    //stamina durumuna bakamadık tam (Serkan sanırım 0 dedi)
    //burada da ilk 0.5 vurup sonraki turn dönünce onun hemen ardından bir turn daha alıyor.

    @Override
    public String getJob() {
        return job;
    }

    public void specialAction(Opponent OpponentThatHumanIsAttacking, Turn turn) {
        turn.setAttackModifier(0.5);
        //goblince çağrılan methodu çağırcaz



}
}
