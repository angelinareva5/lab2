package pokemons;
import attacks.physical.FakeOut;
import attacks.special.DragonBreath;
import attacks.status.DoubleTeam;
import attacks.status.Swagger;
import ru.ifmo.se.pokemon.*;
public final class Cacturne extends Pokemon {
    public Cacturne(String name, int level) {
        super(name, level);
        this.setType(Type.GRASS, Type.DARK);
        this.setStats(70, 115, 60, 115, 60, 55);
        this.setMove(new Swagger(), new FakeOut(), new DoubleTeam(), new DragonBreath());
    }
}