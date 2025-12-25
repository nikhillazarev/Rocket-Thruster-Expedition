package core.reworked.highScore;

import java.io.*;

public class CoinScore {

    private int coins;
    public CoinScore()
    {
        coins  = 0;
    }
    public void setCoins(int coin)
    {
        coins = coin;
    }

    public void addCoins(int coin)
    {
        coins += coin;
    }
    public void removeCoins(int coin)
    {
        coins -=coin;
    }

    public void saveCoinToFile()
    {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("coinScore.txt")))
        {
            writer.write(String.valueOf(coins));
            writer.newLine();
        }
        catch(IOException io)
        {
            io.printStackTrace();
        }
    }
    public void loadCoins()
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("coinScore.txt")))
        {
            String line;
            while((line = reader.readLine()) != null)
            {
                setCoins(Integer.parseInt(line));
            }
        }
        catch(IOException io)
        {
            io.printStackTrace();
        }
    }

    public int getCoins()
    {
        return coins;
    }
}
