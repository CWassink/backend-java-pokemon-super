public class GrassPokemon extends Pokemon {

    private String food;
    private int level;

    public GrassPokemon(String name, String sound, int hp, int xp, String food, int level) {
        super(name, sound, hp, xp);
        this.food = food;
        this.level = level;
    }

    public void leafStorm() {
        System.out.println(getName() + " gebruikt LeafStorm!");
    }
    public void solarBeam() {
        System.out.println(getName() + " gebruikt SolarBeam!");
    }

    @Override
    public void setHp(int hp) {
        System.out.println("De HP van GrassPokemon " + getName() + " verandert!");
        super.setHp(hp);
    }

    public String getFood() {
        return food;
    }
    public int getLevel() {
        return level;
    }

    public void setFood(String food) {
        this.food = food;
    }
    public void setLevel(int level) {
        this.level = level;
    }


}
