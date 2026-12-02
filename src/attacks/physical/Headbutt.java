package attacks.physical;
import ru.ifmo.se.pokemon.*;
public final class Headbutt extends PhysicalMove {
    public Headbutt() {
        super(Type.NORMAL, 70, 100);
    }

    @Override
    protected String describe() {
        return "Использует атаку Headbutt";
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.3) {
            Effect.flinch(p);
        }
    }
}
