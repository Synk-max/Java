public class jj{
public int findSum()
{
    String routingNumber = "212312311";
    String digits = "";

    // remove the dashes
    for (int i = 0; i < routingNumber.length(); i++)
    {
        String letter = routingNumber.substring(i, i + 1);
        if (!letter.equals("-"))
        {
            digits += letter;
        }
    }

    // multiply by 3, 7, 1 and add
    int sum = 0;
    for (int i = 0; i < digits.length(); i++)
    {
        int num = Integer.parseInt(digits.substring(i, i + 1));

        if (i % 3 == 0)
        {
            sum += num * 3;
        }
        else if (i % 3 == 1)
        {
            sum += num * 7;
        }
        else
        {
            sum += num;
        }
    }

    return sum;
}
}