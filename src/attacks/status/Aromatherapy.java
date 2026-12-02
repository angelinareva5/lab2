package attacks.status;
import ru.ifmo.se.pokemon.*;
public class Aromatherapy extends StatusMove {
    public Aromatherapy() {
        super(Type.GRASS,0,100);

    }
    @Override
    protected String describe(){
        return "Использует атаку Aromatherapy";
    }
    @Override
    protected void applySelfEffects(Pokemon p){
        p.setCondition(new Effect().condition(Status.NORMAL));
    }

}
