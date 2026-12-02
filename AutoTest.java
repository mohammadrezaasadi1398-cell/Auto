import static org.junit.Assert.*;
import org.junit.Test;

public class AutoTest
{
    // Elektroauto

    @Test
    public void testElektroZuKlein()
    {
        Auto auto = new Auto("Tesla", 10, true);
        assertEquals(20, auto.getPs());
    }

    @Test
    public void testElektroGrenzeUnten()
    {
        Auto auto = new Auto("Tesla", 20, true);
        assertEquals(20, auto.getPs());
    }

    @Test
    public void testElektroGrenzeOben()
    {
        Auto auto = new Auto("Tesla", 500, true);
        assertEquals(500, auto.getPs());
    }

    @Test
    public void testElektroZuGross()
    {
        Auto auto = new Auto("Tesla", 501, true);
        assertEquals(500, auto.getPs());
    }

    // Nicht-Elektroauto

    @Test
    public void testNormalZuKlein()
    {
        Auto auto = new Auto("VW", 10, false);
        assertEquals(50, auto.getPs());
    }

    @Test
    public void testNormalGrenzeUnten()
    {
        Auto auto = new Auto("VW", 50, false);
        assertEquals(50, auto.getPs());
    }

    @Test
    public void testNormalGrenzeOben()
    {
        Auto auto = new Auto("VW", 1500, false);
        assertEquals(1500, auto.getPs());
    }

    @Test
    public void testNormalZuGross()
    {
        Auto auto = new Auto("VW", 1600, false);
        assertEquals(1500, auto.getPs());
    }

    // Änderung des Elektro-Status

    @Test
    public void testElektroStatusAendern()
    {
        Auto auto = new Auto("Tesla", 800, false);

        auto.setElektrisch(true);

        assertEquals(500, auto.getPs());
    }
}