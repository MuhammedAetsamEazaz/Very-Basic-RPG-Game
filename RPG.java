import java.util.Scanner;

public class RPG
{
    private static final Scanner CIN = new Scanner(System.in);
    private final Character[] team_A, team_B;
    private int level_A, level_B;
    private boolean A_alive, B_alive;

    public RPG()
    {
        this.level_A = 1;
        this.level_B = 1;
        this.team_A = new Character[3];
        this.team_B = new Character[3];
    }

    private Character makeCharacter(String character,int level) throws GameExceptions
    {
        return switch (character)
        {
            case "Swordsman" -> new Swordsman(level);
            case "Healer"    -> new Healer(level);
            case "Tank"      -> new Tank(level);
            case "Mage"      -> new Mage(level);
            default -> throw new GameExceptions("null");
        };
    }

    private void makeAmove(char team) throws GameExceptions
    {
        if(team == 'A')
        {
            System.out.println("Characters of Team A ->");
            for (int i = 0; i < 3; i++) System.out.println((i+1) + ": " + team_A[i].getType() + (team_A[i].isAlive()?(team_A[i].isStunned()?"   Stunned":""):"   Dead"));
            System.out.println("Enter the serial number of the character you want to play with: ");
            int choice = CIN.nextInt();
            if (choice < 1 || choice > 3 || !(team_A[choice - 1].alive) || team_A[choice - 1].stun)
                throw new GameExceptions("wrongChoice");

            team_A[choice - 1].performAction(team_A, team_B);
        }
        else
        {
            System.out.println("Characters of Team B ->");
            for (int i = 0; i < 3; i++) System.out.println(i + 1 + ": " + team_B[i].getType() + (team_B[i].isAlive()?(team_B[i].isStunned()?"   Stunned":""):"   Dead"));
            System.out.println("Enter the serial number of the character you want to play with: ");
            int choice = CIN.nextInt();
            if (choice < 1 || choice > 3 || !(team_B[choice - 1].alive) || team_B[choice - 1].stun)
                throw new GameExceptions("wrongChoice");

            team_B[choice - 1].performAction(team_B, team_A);
        }
    }

    public void buildTeams() throws GameExceptions
    {
        char[] teams = {'A','B'};
        String[] characters = {"Swordsman" , "Healer" , "Tank" , "Mage"};
        int choice;

        for(int i = 0; i < 2; i++)
        {
            System.out.println("\nTeam "+teams[i]+": Choose 3 Characters wisely.");
            for(int j = 0; j < 4; j++) System.out.println(j+1+": "+characters[j]);
            System.out.println("\nEnter the serial number of the Character you want in your team.\nOnly 3 characters are allowed per-team.");

            for(int j = 0; j < 3; j++)
            {
                System.out.print("\nCharacter No."+(j+1)+" for Team "+teams[i]+" is ");
                choice = CIN.nextInt();
                if(choice < 1 || choice > 4) throw new GameExceptions("wrongChoice");

                if(teams[i] == 'A') this.team_A[j] = makeCharacter(characters[choice-1],this.level_A);
                else this.team_B[j] = makeCharacter(characters[choice-1],this.level_B);

                System.out.println("\nThe Character "+characters[choice-1]+" has been successfully added into your team.");
            }
        }
        this.A_alive = (this.team_A[0].HP() != 0 || this.team_A[1].HP() != 0 || this.team_A[2].HP() != 0);
        this.B_alive = (this.team_B[0].HP() != 0 || this.team_B[1].HP() != 0 || this.team_B[2].HP() != 0);
    }

    public void playGame()
    {
        int ultCharge = 1;
        boolean nullify =false;

        while(this.A_alive && this.B_alive)
        {
            Main.clearScreen();
            if(ultCharge == 1) System.out.println("<<<--- Game Starts Now --->>>\n");
            printStats();
            // Team A's turn
            System.out.println("\nTeam A is required to make there move ->");

            if(nullify)
	    {
		System.out.println("Opponent has used Tank's ULT \"Absolute Nullification\" which causes you to lose one move.");
		nullify = false;
	    }
            else if(ultCharge % 5 == 0) nullify = castULT('A');
            else makeAmove('A');

            Main.clearScreen();
	    printStats();
	    
	    // Team B's turn

            System.out.println("\nTeam B is required to make there move ->");

            if(nullify)
	    {
		System.out.println("Opponent has used Tank's ULT \"Absolute Nullification\" which causes you to lose one move.");
		nullify = false;
	    }
            else if(ultCharge % 5 == 0) nullify = castULT('B');
            else makeAmove('B');

            ultCharge++;
        }

        if(A_alive) increaseLevel('A');
        else increaseLevel('B');
    }

    private void printStats()
    {
        System.out.println("\nTeam A Stats");

        for(int i = 0; i < 3; i++)
        {
            System.out.println(team_A[i].getType());
            if(team_A[i].isStunned()) System.out.println("Stunned\n");
            else if(!(team_A[i].isAlive())) System.out.println("Dead\n");
            else
            {
                System.out.print("HP:  "+team_A[i].HP());
                System.out.print("   Attack:  "+team_A[i].getAttack());
                System.out.println("   Defense:  "+team_A[i].getDefense()+'\n');
            }
        }

        System.out.println("====================\nTeam B Stats");

        for(int i = 0; i < 3; i++)
        {
            System.out.println(team_B[i].getType());
            if(team_B[i].isStunned()) System.out.println("Stunned\n");
            else if(!(team_B[i].isAlive())) System.out.println("Dead\n");
            else
            {
                System.out.print("HP:  "+team_B[i].HP());
                System.out.print("   Attack:  "+team_B[i].getAttack());
                System.out.println("   Defense:  "+team_B[i].getDefense()+'\n');
            }
        }
    }

    private boolean castULT(char team) throws GameExceptions
    {
        System.out.println("Your ULT charge is ready to use! Now one of your characters can make an ultimate move.\nEvery character has its own unique ultimate move. Choose wisely: ");
        int choice = CIN.nextInt();

        if(team == 'A')
        {
            if (choice < 1 || choice > 3 || !(team_A[choice-1].alive) || team_A[choice-1].stun)
                throw new GameExceptions("wrongChoice");
            else
                return team_A[choice-1].CastUlt(team_A,team_B);
        }

        else
        {
            if (choice < 1 || choice > 3 || !(team_B[choice-1].alive) || team_B[choice-1].stun)
                throw new GameExceptions("wrongChoice");
            else
                return team_B[choice-1].CastUlt(team_B,team_A);
        }

    }

    private void increaseLevel(char team)
    {
        if(team == 'A')
        {
            this.level_A++;
            System.out.println("Congratulations to Team A for winning this round of the RPG_Game and ascending to Level "+this.level_A+"~~~");
        }
        else
        {
            this.level_B++;
            System.out.println("~~~Congratulations to Team B for winning this round of the RPG_Game and ascending to Level "+this.level_B+"~~~");

        }
    }
}