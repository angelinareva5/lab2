package attacks.status;
import ru.ifmo.se.pokemon.*;
public final class Teleport extends StatusMove {
    public Teleport() {
        super(Type.PSYCHIC, 0, 0);
    }

    @Override
    protected String describe() {
        return "Использует атаку Teleport";
    }
}