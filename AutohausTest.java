import static org.junit.Assert.*;
import org.junit.Test;

public class AutohausTest
{
    @Test
    public void testAnzAuto()
    {
        Autohaus haus = new Autohaus();

        Auto a = new Auto("Tesla", 300, true);
        Auto b = new Auto("BMW", 200, false);
        Auto c = new Auto("VW", 150, false);
        Auto d = new Auto("Audi", 250, true);

        assertEquals(0, haus.anzAuto());

        haus.hinzufugen(a);
        assertEquals(1, haus.anzAuto());

        haus.hinzufugen(b);
        assertEquals(2, haus.anzAuto());

        haus.hinzufugen(c);
        assertEquals(3, haus.anzAuto());

        haus.hinzufugen(d);
        assertEquals(3, haus.anzAuto());
    }

    @Test
    public void testAnzElektrisch()
    {
        Autohaus haus = new Autohaus();

        assertEquals(0, haus.anzElektrisch());

        haus.hinzufugen(new Auto("Tesla", 300, true));
        assertEquals(1, haus.anzElektrisch());

        haus.hinzufugen(new Auto("BMW", 200, false));
        assertEquals(1, haus.anzElektrisch());

        haus.hinzufugen(new Auto("Audi", 250, true));
        assertEquals(2, haus.anzElektrisch());
    }

    @Test
    public void testMinPs()
    {
        Autohaus haus = new Autohaus();

        assertEquals(999999, haus.minPs());

        haus.hinzufugen(new Auto("BMW", 300, false));
        haus.hinzufugen(new Auto("VW", 100, false));
        haus.hinzufugen(new Auto("Tesla", 200, true));

        assertEquals(100, haus.minPs());
    }

    @Test
    public void testMaxPs()
    {
        Autohaus haus = new Autohaus();

        assertEquals(-9999, haus.maxPs());

        haus.hinzufugen(new Auto("BMW", 100, false));
        haus.hinzufugen(new Auto("VW", 200, false));
        haus.hinzufugen(new Auto("Tesla", 400, true));

        assertEquals(400, haus.maxPs());
    }

    @Test
    public void testMaxPsOhneElektrisch()
    {
        Autohaus haus = new Autohaus();

        assertEquals(-9999, haus.maxPsOhneElektrisch());

        haus.hinzufugen(new Auto("Tesla", 300, true));
        haus.hinzufugen(new Auto("Audi", 400, true));
        assertEquals(-9999, haus.maxPsOhneElektrisch());

        haus = new Autohaus();

        haus.hinzufugen(new Auto("BMW", 300, false));
        haus.hinzufugen(new Auto("Tesla", 500, true));
        haus.hinzufugen(new Auto("VW", 600, false));

        assertEquals(600, haus.maxPsOhneElektrisch());
    }
}