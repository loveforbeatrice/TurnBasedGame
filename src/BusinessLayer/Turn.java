package BusinessLayer;

public class Turn {
    private String IdOrName;
    private AttackModifier attackModifier;
    Turn(String IdorName,AttackModifier attackModifier ){
        this.IdOrName=IdOrName;
        this.attackModifier=attackModifier;
    }

    public AttackModifier getAttackModifier() {
        return attackModifier;
    }{
//xds

    }

    //metotlara 1 2 3 4 5 atadık her biri için farklı skip etme tarzı olacak bunları TBGamede belirleyeğiz
    //1 düz oyun
    //2 bir el vuruş diğer el vurmayacak
    //3 bu el iki turn vuracak sonra vuramayacak goblin için
    //4 bu el Knight can skip the current turn and deals 3 × attack on his next turn. knight muhabbeti
    //5 hunter bu da bu el az vurup sonraki el daha çok vuracak mı iki turn atacak mı öyleyli bir şeyler
    //birkaç metot eksiği falan var unutmamak lazım
    //wolfun specialı da yok hala orada copy constructor falan filanzi
    

}
