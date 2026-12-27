import java.util.Scanner;

public class Swordsman extends Character implements InflictDamage
{
    public Swordsman(int level)
    { super("Swordsman",90+(90*level* 0.1),140+(140*level* 0.1),40+(40*level*0.1)); }

    public void doDamage(Character[] enemyTeam) throws  GameExceptions
    {
        try (Scanner cin = new Scanner(System.in))
        {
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
    }

    @Override
    public void performAction(Character[] ownTeam, Character[] enemyTeam) { doDamage(enemyTeam); }

    @Override
    public boolean CastUlt(Character[] ownTeam, Character[] enemyTeam) throws GameExceptions
    {
        Scanner cin = new Scanner(System.in);
        System.out.println("\\\\\\///Swordsman's ULT \"Beserker\" Activated///\\\\\\");
        System.out.println("Choose an alive Character from the enemy team to kill: ");
        int choice = cin.nextInt();
        cin.close();
        if(choice < 1 || choice > 3 || !(enemyTeam[choice-1].alive)) throw new GameExceptions("wrongChoice");
        enemyTeam[choice-1].hp = 0;
        enemyTeam[choice-1].alive = false;
        return false;
    }
}
