package pokemons;
import attacks.physical.Headbutt;
import attacks.physical.ViceGrip;
import attacks.status.Rest;
import ru.ifmo.se.pokemon.*;
public final class Gigalith extends Boldore {
    public Gigalith(String name, int level) {
        super(name, level);
        this.setType(Type.ROCK);
        this.setStats(85, 135, 130, 60, 80, 25);
        this.setMove(new Rest(), new ViceGrip(), new Headbutt());
    }
}