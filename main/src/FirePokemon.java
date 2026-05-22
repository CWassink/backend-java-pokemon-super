public class FirePokemon extends Pokemon {

    private int attack;
    private int defence;


    public FirePokemon(String name, String sound, int hp, int xp,  int attack, int defence) {
        super(name, sound, hp, xp);
        this.attack = attack;
        this.defence = defence;
    }

    public void flamethrower() {
        System.out.println(getName() + " gebruikt Flamethrower! ");
    }

    public void pyroball() {
        System.out.println(getName() + " gebruikt Pyroball!");
    }

    @Override
    public void setHp(int hp) {
        System.out.println("de HP van" + getName() +  " verandert! ");
        super.setHp(hp);
    }

    public int getAttack() {
        return attack;
    }

    public int getDefence() {
        return defence;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefence(int defence) {
        this.defence = defence;
    }
}
