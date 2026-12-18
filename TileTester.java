import java.util.Scanner;

/*
 * Activity 3.3.2
 */
public class TileTester
{
  private static String[] tileValues =
  { "lion", "lion",
    "penguin", "penguin",
    "dolphin", "dolphin",
    "fox", "fox",
    "monkey", "monkey",
    "turtle", "turtle" }; 

  private static Tile[][] gameboard = new Tile[3][4];
  private static Scanner input = new Scanner(System.in);

  public static String boardToString()
  {
    String result = "";
    for (int r = 0; r < gameboard.length; r++)
    {
      for (int c = 0; c < gameboard[r].length; c++)
      {
        Tile t = gameboard[r][c];
        if (t.matched() || t.isShowingValue())
          result += t.getValue() + "\t";
        else
          result += t.getHidden() + "\t";
      }
      result += "\n";
    }
    return result;
  }

  public static boolean allTilesMatch()
  {
    for (int r = 0; r < gameboard.length; r++)
    {
      for (int c = 0; c < gameboard[r].length; c++)
      {
        if (!gameboard[r][c].matched())
          return false;
      }
    }
    return true;
  }

  /**
   * Asks for a row and column until the choice is in bounds, not matched,
   * and not the same as 'avoid'. Returns null if a non-integer is entered.
   */
  public static int[] getChoice(String label, int[] avoid)
  {
    while (true)
    {
      System.out.print("Enter the row and column of the " + label + " tile (e.g. 0 1): ");

      if (!input.hasNextInt())
        return null;
      int row = input.nextInt();

      if (!input.hasNextInt())
        return null;
      int col = input.nextInt();

      if (row < 0 || row >= gameboard.length || col < 0 || col >= gameboard[0].length)
        System.out.println("Invalid choice: that location is out of bounds. Try again.");
      else if (gameboard[row][col].matched())
        System.out.println("Invalid choice: that tile is already matched. Try again.");
      else if (avoid != null && avoid[0] == row && avoid[1] == col)
        System.out.println("Invalid choice: that is the same tile you already picked. Try again.");
      else
        return new int[] { row, col };
    }
  }

  public static void main(String[] args)
  {
    // Populate gameboard: row-major traversal
    int index = 0;
    for (int r = 0; r < gameboard.length; r++)
    {
      for (int c = 0; c < gameboard[r].length; c++)
      {
        gameboard[r][c] = new Tile(tileValues[index]);
        index++;
        // System.out.println(gameboard[r][c]); // used for testing only
      }
    }

    // Game loop
    while (!allTilesMatch())
    {
      System.out.println(boardToString());

      int[] first = getChoice("first", null);
      if (first == null)
      {
        System.out.println("Non-integer entered. Game over.");
        return;
      }
      Tile firstTile = gameboard[first[0]][first[1]];
      firstTile.show();
      System.out.println(boardToString());

      int[] second = getChoice("second", first);
      if (second == null)
      {
        System.out.println("Non-integer entered. Game over.");
        return;
      }
      Tile secondTile = gameboard[second[0]][second[1]];
      secondTile.show();
      System.out.println(boardToString());

      if (firstTile.equals(secondTile))
      {
        System.out.println("Match found!");
        firstTile.foundMatch();
        secondTile.foundMatch();
      }
      else
      {
        System.out.println("No match. Remember those tiles!");
        firstTile.hide();
        secondTile.hide();
      }
      System.out.println();
    }

    System.out.println(boardToString());
    System.out.println("Congratulations! You matched all the tiles!");
  }
}