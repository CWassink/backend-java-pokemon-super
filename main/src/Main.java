//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String[] args) {

        System.out.println("--- Pokemon spel start --\n");

        FirePokemon charmander = new FirePokemon("Charmander", "Char-Char", 50, 0, 52, 43);
        WaterPokemon squirtle = new WaterPokemon("Squirtle", "Squirt", 44, 0, 0.5, 9.0);
        GrassPokemon bulbasaur = new GrassPokemon("Bulbasaur", "Bulba-Bulba", 45, 0, "Bessen", 5);
        ElectricPokemon pikachu = new ElectricPokemon("Pikachu", "Pika-Pika", 35, 0, "Static Shock", 90);

        System.out.println("--- Superklasse methoden testen ---");
        System.out.println(charmander.getName() + " maakt het geluid: " + charmander.getSound());
        System.out.println(squirtle.getName() + " maakt het geluid: " + squirtle.getSound());

        System.out.println("De start HP van Bulbasaur is: " + bulbasaur.getHp());
        System.out.println();


        System.out.println("--- Subklasse methoden (aanvallen) testen ---");
        charmander.flamethrower();
        squirtle.hydroPump();
        bulbasaur.leafStorm();
        pikachu.thunderPunch();
        System.out.println();

        System.out.println("--- Override en Setters testen ---");
        pikachu.setHp(20);
        System.out.println("De nieuwe HP van Pikachu is: " + pikachu.getHp());


        bulbasaur.setLevel(6);
        System.out.println("Bulbasaur is gestegen naar level: " + bulbasaur.getLevel());

        System.out.println("\n--- POKEMON SPEL EINDE ---");


    }
}


