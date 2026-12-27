import java.util.Scanner;

public class Healer extends Character implements HealingAbility
{
    public Healer(int level)
    { super("Healer",100+(100*level* 0.1),0,35+(35*level*0.1)); }

    public void heal(Character[] ownTeam)
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("Choose a live injured character's serial number from your team to heal it or remove its stun: ");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3 || !(ownTeam[choice-1].alive)) throw new GameExceptions("wrongChoice");
        Character injured = ownTeam[choice-1];

        if(injured.stun)
        {
            injured.stun = false;
            System.out.println("(stun has been removed)");
            return;
        }

        if(injured.hp == injured.health)
        {
            System.out.println("This character is already at full health.");
            return;
        }
        double finalHP = injured.health * 0.5;
        injured.hp += finalHP;
        if(injured.hp > injured .health)
            injured.hp = injured.health;
    }

    @Override
    public void performAction(Character[] ownTeam, Character[] enemyTeam) { heal(ownTeam); }

    @Override
    public boolean CastUlt(Character[] ownTeam, Character[] enemyTeam) throws GameExceptions
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("\\\\\\///Healer's ULT \"Absolute Recovery\" Activated///\\\\\\");
        System.out.println("Choose an alive and injured character to Completely restore its HP: ");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3 || !(ownTeam[choice-1].alive) || ownTeam[choice-1].hp == ownTeam[choice-1].health) throw new GameExceptions("wrongChoice");
        else
        {
            ownTeam[choice - 1].hp = ownTeam[choice - 1].health;
            ownTeam[choice - 1].stun = false;
        }
        return false;
    }
}
