package attacks.special;
import ru.ifmo.se.pokemon.*;
public class Twister extends SpecialMove {
    public Twister() {
        super(Type.DRAGON,40,100);
    }

    @Override
    protected String describe(){
        return "Использует атаку Twister";
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.20) {
            Effect.flinch(p);
        }
    }

}
