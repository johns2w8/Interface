public class ShortWordFilter implements Filter
{
    @Override
    public boolean accept(Object x)
    {
        boolean ret = false;
        String s = (String) x;

        if (s.length() < 5)
        {
            ret = true;
        }
        return ret;
    }
}
