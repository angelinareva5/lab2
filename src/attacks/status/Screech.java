package attacks.status;
import ru.ifmo.se.pokemon.*;
public class Screech extends StatusMove {
    public Screech() {
        super(Type.NORMAL, 0, 85);
    }
    @Override
    protected String describe() {
        return "Использует атаку Screech";
    }
    @Override
    protected void applyOppEffects(Pokemon p){
        p.setMod(Stat.DEFENSE,-2);
    }
}

