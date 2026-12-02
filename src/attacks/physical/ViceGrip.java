package attacks.physical;
import ru.ifmo.se.pokemon.*;
public final class ViceGrip extends PhysicalMove {
    public ViceGrip() {
        super(Type.NORMAL, 55, 100);
    }

    @Override
    protected String describe() {
        return "Использует атаку Vice Grip";
    }
}
