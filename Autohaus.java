public class Autohaus
{
    private String name;
    private Auto auto0;
    private Auto auto1;
    private Auto auto2;

    public Autohaus()
    {
        setName("SuperAutohaus");
    }

    public Autohaus(String name)
    {
        setName(name);
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void hinzufugen(Auto neu)
    {
        if (auto0 == null)
        {
            auto0 = neu;
        }
        else if (auto1 == null)
        {
            auto1 = neu;
        }
        else if (auto2 == null)
        {
            auto2 = neu;
        }
        else
        {
            System.out.println("Fehler: Autohaus ist voll!");
        }
    }

    public void printAutohaus()
    {
        System.out.println(name);

        if (auto0 != null)
        {
            auto0.printAuto();
        }

        if (auto1 != null)
        {
            auto1.printAuto();
        }

        if (auto2 != null)
        {
            auto2.printAuto();
        }
    }

    public int anzAuto()
    {
        int anz = 0;

        if (auto0 != null)
        {
            anz++;
        }

        if (auto1 != null)
        {
            anz++;
        }

        if (auto2 != null)
        {
            anz++;
        }

        return anz;
    }

    public int anzElektrisch()
    {
        int anz = 0;

        if (auto0 != null && auto0.getElektrisch() == true)
        {
            anz++;
        }

        if (auto1 != null && auto1.getElektrisch() == true)
        {
            anz++;
        }

        if (auto2 != null && auto2.getElektrisch() == true)
        {
            anz++;
        }

        return anz;
    }

    public int minPs()
    {
        int min = 999999;

        if (auto0 != null && auto0.getPs() < min)
        {
            min = auto0.getPs();
        }

        if (auto1 != null && auto1.getPs() < min)
        {
            min = auto1.getPs();
        }

        if (auto2 != null && auto2.getPs() < min)
        {
            min = auto2.getPs();
        }

        return min;
    }

    public int maxPs()
    {
        int max = -9999;

        if (auto0 != null && auto0.getPs() > max)
        {
            max = auto0.getPs();
        }

        if (auto1 != null && auto1.getPs() > max)
        {
            max = auto1.getPs();
        }

        if (auto2 != null && auto2.getPs() > max)
        {
            max = auto2.getPs();
        }

        return max;
    }

    public int maxPsOhneElektrisch()
    {
        int max = -9999;

        if (auto0 != null && auto0.getElektrisch() == false)
        {
            if (auto0.getPs() > max)
            {
                max = auto0.getPs();
            }
        }

        if (auto1 != null && auto1.getElektrisch() == false)
        {
            if (auto1.getPs() > max)
            {
                max = auto1.getPs();
            }
        }

        if (auto2 != null && auto2.getElektrisch() == false)
        {
            if (auto2.getPs() > max)
            {
                max = auto2.getPs();
            }
        }

        return max;
    }
}