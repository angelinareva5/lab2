package pokemons;
import attacks.physical.ViceGrip;
import attacks.status.Rest;
import ru.ifmo.se.pokemon.*;
public class Boldore extends Pokemon {
    public Boldore(String name, int level) {
        super(name, level);
        this.setType(Type.ROCK);
        this.setStats(70, 105, 105, 50, 40, 20);
        this.setMove(new Rest(), new ViceGrip());
    }
}