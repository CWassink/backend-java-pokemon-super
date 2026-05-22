import java.security.PublicKey;

public class ElectricPokemon extends Pokemon {

    private String special;
    private int accuracy;

    public ElectricPokemon(String name, String sound, int hp, int xp, String special, int accuracy) {
        super(name, sound, hp, xp);
        this.special = special;
        this.accuracy = accuracy;
    }

    public void thunderPunch() {
        System.out.println(getName() + " gebruikt Thunderpunch!");
    }

    public void electroBall() {
        System.out.println(getName() + " gebruikt electroball!");
    }

    @Override
    public void setHp(int hp) {
        System.out.println("De HP van Electric Pokemon " + getName() + " verandert!");
        super.setHp(hp);
    }
    public String getSpecial() {
        return special;
    }
    public int getAccuracy() {
        return accuracy;
    }

    public void setSpecial(String special) {
        this.special = special;
    }
    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }


}
