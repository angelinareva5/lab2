package attacks.status;
import ru.ifmo.se.pokemon.*;
public final class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 0);
    }

    @Override
    protected String describe() {
        return "Использует атаку Rest";
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.HP, (int) (p.getStat(Stat.HP) - p.getHP()));
        p.setCondition(new Effect().condition(Status.SLEEP).turns(2));
    }
}
