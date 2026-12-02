import pokemons.*;
import ru.ifmo.se.pokemon.*;
public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        b.addAlly(new Whiscash("Whiscash", 33));
        b.addAlly(new Cyndaquil("Cyndaquil", 15));
        b.addAlly(new Cacturne("Cacturne", 32));

        b.addFoe(new Boldore("Boldore", 25));
        b.addFoe(new Gigalith("Gigalith", 25));
        b.addFoe(new Woobat("Woobat", 18));

        b.go();
    }
}