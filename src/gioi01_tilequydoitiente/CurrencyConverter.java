package gioi01_tilequydoitiente;

public class CurrencyConverter {
    public static double rate = 26;

    public static void setRate(double r)
    {
        if(r<0)
        {
            return;
        }
        rate = r;
    }

    public static double getRate()
    {
        return rate;
    }

    public static long toUSD(int vnd)
    {
        return (long) ((long)vnd/rate);
    }

    public static double formatUSD(double usd)
    {// LÀM tròn 2 chữ số thập phan
        return (double) Math.round(usd * 100) /100;
    }
}
