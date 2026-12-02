package pokemons;
import attacks.special.Overheat;
import attacks.special.Twister;
import attacks.status.Aromatherapy;
import attacks.status.Screech;
import ru.ifmo.se.pokemon.*;

public final class Whiscash extends Pokemon {
    public Whiscash(String name, int level) {
        super(name, level);
        this.setType(Type.WATER, Type.GROUND);
        this.setStats(110, 78, 73, 76, 71, 60);
        this.setMove(new Twister(), new Overheat(), new Aromatherapy(), new Screech());
    }
}
