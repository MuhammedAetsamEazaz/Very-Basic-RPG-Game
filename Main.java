public class Main
{
    public static void main(String[] args)
    {
        RPG newGame = new RPG();

        try
        {
            newGame.buildTeams();
            newGame.playGame();
        }
        catch (final GameExceptions e)
        {
            System.out.println(e.displayError());
        }
    }

    public static void clearScreen()
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}
