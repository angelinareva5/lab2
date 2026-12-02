package pokemons;
import attacks.physical.Headbutt;
import attacks.physical.ViceGrip;
import attacks.status.Rest;
import attacks.status.Teleport;
import ru.ifmo.se.pokemon.*;
public final class Woobat extends Pokemon {
    public Woobat(String name, int level) {
        super(name, level);
        this.setType(Type.PSYCHIC, Type.FLYING);
        this.setStats(65, 45, 43, 55, 43, 72);
        this.setMove(new Rest(), new ViceGrip(), new Headbutt(), new Teleport());
    }
}