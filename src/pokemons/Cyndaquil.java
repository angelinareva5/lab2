package pokemons;
import attacks.physical.FakeOut;
import attacks.status.DoubleTeam;
import attacks.status.Swagger;
import ru.ifmo.se.pokemon.*;
public final class Cyndaquil extends Pokemon {
    public Cyndaquil(String name, int level) {
        super(name, level);
        this.setType(Type.FIRE);
        this.setStats(39, 52, 43, 60, 50, 65);
        this.setMove(new Swagger(), new FakeOut(), new DoubleTeam());
    }
}