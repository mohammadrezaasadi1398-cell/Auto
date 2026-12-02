public class Auto
{
    private String marke = "UNKN";
    private int ps = 20;
    private boolean elektrisch = false;

    public Auto(String neuMarke, int neuPs, boolean neuElektrisch)
    {
        setMarke(neuMarke);
        setElektrisch(neuElektrisch);
        setPs(neuPs);
    }

    public void setMarke(String marke)
    {
        this.marke = marke;
    }

    public void setPs(int ps)
    {
        if (elektrisch == true)
        {
            if (ps < 20)
            {
                System.out.println("Fehler: PS zu niedrig!");
                this.ps = 20;
            }
            else if (ps > 500)
            {
                System.out.println("Fehler: PS zu hoch!");
                this.ps = 500;
            }
            else
            {
                this.ps = ps;
            }
        }
        else
        {
            if (ps < 50)
            {
                System.out.println("Fehler: PS zu niedrig!");
                this.ps = 50;
            }
            else if (ps > 1500)
            {
                System.out.println("Fehler: PS zu hoch!");
                this.ps = 1500;
            }
            else
            {
                this.ps = ps;
            }
        }
    }

    public void setElektrisch(boolean elektrisch)
    {
        this.elektrisch = elektrisch;
        setPs(this.ps);
    }

    public String getMarke()
    {
        return marke;
    }

    public int getPs()
    {
        return ps;
    }

    public boolean getElektrisch()
    {
        return elektrisch;
    }

    public void printAuto()
    {
        System.out.print(marke + ": " + ps + " PS - ");

        if (elektrisch)
        {
            System.out.println("ELEKTRISCH");
        }
        else
        {
            System.out.println("NICHT ELEKTRISCH");
        }
    }
}