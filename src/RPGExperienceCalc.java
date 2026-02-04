import java.awt.*;
import java.util.*;

public static int exp = 0;
public static int targetLevel = 0;

void main() {
    introScript();
}

public static void introScript() {

        // Initialize the scanner.
    Scanner input = new Scanner(System.in);

        // Quick explanation of tool, questions the user, and prompts an answer.
    IO.println("""
            Welcome to the RPG Experience Calculator!
            This tool will help you figure out how many enemies, and what type of enemies,
            you will need to hunt in order to get to your desired level!
            
            First, tell me what your current level is!""");
    int currentLevel = input.nextInt();

        // Asks for target level and prompts an answer.
    IO.println("\nNow, tell me what level you want to achieve?");
    targetLevel = input.nextInt();

        // If the provided integers are positive and the second number is bigger than the first, then it passes.
    if (currentLevel < targetLevel && currentLevel > 0) {
        options(currentLevel, targetLevel);
    } else {
            // Room for human error
        IO.println("Ope!\nIt looks like you input invalid numbers...\nPlease try again!");
    }
}

public static void options(int x, int y) {

        // Initialize the scanner for a new method.
    Scanner input = new Scanner(System.in);

    IO.print("\nTotal amount of experience needed: ");
    exp = experienceCalc(x, y);
    IO.println(exp);

        // Offers different methods to earn the XP through hunting.
    IO.println("""
            
            
            What monster would you like to hunt?
            Type [1] for Slime
            Type [2] for Skeleton
            Type [3] for Living Armor
            """);
    int hunt = input.nextInt();

        // Allows for the value of hunt to effect the output.
    if (hunt >= 1 && hunt <= 3) {
        monsterHunt(hunt);
    } else {
            // Leaves room for user error.
        IO.println("\nThat was not a valid option...\nPlease try again!");
    }
}

public static void monsterHunt(int monster) {

        // Initializes an integer and string for use in final result.
    int expValue;
    String monsterType;

        // Give unique values based on the type of monster selected.
    if (monster == 1) {
        monsterType = "Slimes";
        expValue = 25;
    } else if (monster == 2) {
        monsterType = "Skeletons";
        expValue = 65;
    } else {
        monsterType = "Living Armor";
        expValue = 155;
    }

        // Calculates the number of said monsters needs to be hunted to get to X level.
    int monsterNum = monsterCalc(expValue, exp);

        // Prints final answer.
    IO.println("\nYou would need to hunt " + monsterNum + " " + monsterType + " to get to level " + targetLevel +
                ".\nBest of luck to you on that!");

        // Determines difficulty rating and creates a Graphic for it.
    int rating = difficultyRating(monsterNum);
    drawDifficultyBar(rating);
}

        // Methods used for all the nerdy Math things.



public static int experienceCalc(int start, int end) {
        for (int i = start; i <= end - 1; i++) {
            exp += (100 * i);
        }
        return exp;
}

public static int monsterCalc(int xpPerMonster, int xpTotal) {
       int totalMonsters = xpTotal / xpPerMonster;
       if (xpTotal % xpPerMonster == 0) {
           return totalMonsters;
       } else {
           return totalMonsters + 1;
       }
}

    // Methods used to create the Graphic of the Difficulty bar.



public static int difficultyRating(int monsterNum) {
    if (monsterNum <= 10) {
        return 1;
    } else if (monsterNum <= 25) {
        return 2;
    } else if (monsterNum <= 50) {
        return 3;
    } else if (monsterNum <= 100) {
        return 4;
    } else {
        return 5;
    }
}

public static void drawDifficultyBar(int rating) {
    DrawingPanel panel = new DrawingPanel(250, 80);
    panel.setBackground(Color.WHITE);
    Graphics g = panel.getGraphics();

        // Sets the X and Y for where to start drawing in the Panel.
    int x = 9;
    int y = 35;

        // Labels to get rid of "magic" numbers.
    int blocks = 5;
    int blockW = 40;
    int blockH = 18;
    int gap = 8;

        // Label for the boxes, to make it clear that it is displaying the difficulty.
    g.setColor(Color.BLACK);
    g.drawString("Difficulty:", x, y - 8);

        // for Loop to draw the boxes.
    for (int i = 0; i < blocks; i++) {

            // Formula to spaces out boxes.
        int bx = x + i * (blockW + gap);

            // Sets outline.
        g.setColor(Color.BLACK);
        g.drawRect(bx, y, blockW, blockH);

            // if statement to fill the block if its within rating.
        if (i < rating) {
                g.setColor(Color.GRAY);
                g.fillRect(bx + 1, y + 1, blockW - 1, blockH - 1);
        }
    }
}