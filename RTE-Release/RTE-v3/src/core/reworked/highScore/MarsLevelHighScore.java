package core.reworked.highScore;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class MarsLevelHighScore {
    private ArrayList<Integer> scores;
    private int highScore;

    public MarsLevelHighScore()
    {
        scores = new ArrayList<>();
    }
    public void addScore(int score)
    {
        if(score > highScore) {
            highScore = score;
            scores.add(score);
            Collections.sort(scores, Collections.reverseOrder());
        }
    }

    public void saveToFile()
    {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("marsLevelHighScore.txt")))
        {
                writer.write(String.valueOf(scores.getFirst()));
                writer.newLine();
        }
        catch(IOException io)
        {
            io.printStackTrace();
        }
    }
    public void loadScores()
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("marsLevelHighScore.txt")))
        {
            String line;
            while((line = reader.readLine()) != null)
            {
                addScore(Integer.parseInt(line));
                highScore = Integer.parseInt(line);
            }
        }
        catch(IOException io)
        {
            io.printStackTrace();
        }
    }

    public int getHighScore()
    {
        return highScore;
    }
}
