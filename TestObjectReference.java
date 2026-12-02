public class TestObjectReference
{
    public void testen()
    {
        Auto a, b, c, d, e;

        a = new Auto("Toyota", 122, true);
        c = new Auto("VW", 110, false);
        b = a;
        b.setPs(130);
        d = new Auto("Tesla", 283, false);
        e = c;

        a = d;
        a.setPs(250);
        c.setElektrisch(false);
        e.setMarke("Skoda");

        d = b;
        d.setMarke("Ford");
        d.setElektrisch(false);
        b = new Auto("Opel", 145, true);
        b.setPs(150);

        c = a;
        c.setMarke("Audi");
        e.setPs(115);
        a.setElektrisch(true);

        d = e;
        d.setPs(105);
        e = new Auto("BMW", 200, false);
        e.setMarke("Volvo");

        System.out.println(a);
        a.printAuto();
        System.out.println(b);
        b.printAuto();
        System.out.println(c);
        c.printAuto();
        System.out.println(d);
        d.printAuto();
        System.out.println(e);
        e.printAuto();
    }
}