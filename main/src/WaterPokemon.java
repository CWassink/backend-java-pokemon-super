public class WaterPokemon extends Pokemon {

    private double height;
    private double weight;

    public WaterPokemon(String name, String sound, int hp, int xp, double height, double weight) {
        super(name, sound, hp, xp);
        this.height = height;
        this.weight = weight;
    }

    public void surf() {
        System.out.println(getName() + " gebruikt Surf! ");
    }
    public void hydroPump() {
        System.out.println(getName() + " gebruikt HydroPump!");
    }

    @Override
    public void setHp(int hp) {
        System.out.println("De HP van Waterpokemon" + getName() +" verandert!");
        super.setHp(hp);
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}
