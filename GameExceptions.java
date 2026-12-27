public final class GameExceptions extends RuntimeException
{
    private final String message;

    public GameExceptions(String m)
    {
        super(m);
        message = m;
    }

    public String displayError()
    {
        return switch(message) // "[!] Error: [!]";
        {
          case "negValue" -> "[!] Error: Negative Values are forbidden [!]";
          case "wrongChoice" -> "[!] Error: Your choice was not a valid option. [!]";
          default -> "[!] Unexpected error occurred [!]";
        };
    }
}
