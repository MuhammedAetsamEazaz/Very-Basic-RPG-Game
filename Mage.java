import java.util.Scanner;

public class Mage extends Character implements HealingAbility , InflictDamage , StunAbility
{
    public Mage(int level)
    { super("Mage",80+(80*level* 0.1),115+(115*level* 0.1),55+(55*level*0.1)); }

    public void doDamage(Character[] enemyTeam) throws GameExceptions
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("Choose an alive character's serial number from the enemy's team to inflict damage on: ");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3 || !(enemyTeam[choice-1].alive)) throw new GameExceptions("wrongChoice");
        else
        {
            boolean tankPresent = false;
            int tankIdx = 0;
            for(int i = 0; i < 3; i++)
            {
                if(enemyTeam[i].getType().equals("Tank"))
                {
                    tankPresent = true;
                    tankIdx = i;
                    break;
                }
            }
            if(tankPresent)
            {
                enemyTeam[tankIdx].takeDamage(this.attack  * 0.5);
                enemyTeam[choice-1].takeDamage(this.attack * 0.5);
            }
            else
                enemyTeam[choice-1].takeDamage(this.attack);
        }
    }

    public void stun(Character[] enemyTeam) throws  GameExceptions
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("Choose an alive character's serial number from the enemy's team to cast Stun: ");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3 || !(enemyTeam[choice-1].alive) || enemyTeam[choice-1].isStunned()) throw new GameExceptions("wrongChoice");
        else enemyTeam[choice-1].stun = true;
    }

    public void heal(Character[] ownTeam)throws GameExceptions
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
            return;
        }

        if(injured.hp == injured.health)
        {
            System.out.println("This character is already at full health.");
            return;
        }
        double finalHP = injured.health * 0.25;
        injured.hp += finalHP;
        if(injured.hp > injured .health)
            injured.hp = injured.health;
    }

    @Override
    public void performAction(Character[] ownTeam, Character[] enemyTeam) throws GameExceptions
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("Choose 1 from the following ->");
        System.out.println("1: Attack\n2: Heal\n3: Stun");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3) throw new GameExceptions("wrongChoice");

        if (choice == 1) doDamage(enemyTeam);
        else if (choice == 2) heal(ownTeam);
        else stun(enemyTeam);
    }

    @Override
    public boolean CastUlt(Character[] ownTeam, Character[] enemyTeam)
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("\\\\\\///Mage's ULT \"Necromancy\" Activated///\\\\\\");
        System.out.println("Choose a dead Character to Resurrect: ");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3 || ownTeam[choice-1].alive) throw new GameExceptions("wrongChoice");
        else
        {
            ownTeam[choice-1].alive = true;
            ownTeam[choice-1].hp = ownTeam[choice-1].health;
            ownTeam[choice-1].stun = false;
        }
        return false;
    }
}
