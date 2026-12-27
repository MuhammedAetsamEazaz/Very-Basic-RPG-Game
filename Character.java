public abstract class Character
{
    protected final String type;
    protected final double health, attack, defense;
    protected double hp;
    protected boolean stun, alive;

    public Character(String t, double h, double a, double d)
    {
        this.type    = t;
        this.health  = h;
        this.attack  = a;
        this.defense = d;
        this.hp      = h;
        this.alive   = true;
        this.stun    = false;
    }

    public final double getAttack() { return this.attack; }

    public final double getDefense() { return this.defense; }

    public void takeDamage(double damage)
    {
        double finalDamage = damage-defense;
        if(finalDamage >= hp)
        {
            hp = 0;
            alive = false;
            return;
        }
        hp -= (finalDamage > 0 ? finalDamage : 0);
    }

    public final double HP() { return this.hp; }

    public final String getType() { return this.type; }

    public final boolean isStunned() { return this.stun; }

    public final boolean isAlive() { return this.alive; }

    public abstract boolean CastUlt(Character[] ownTeam, Character[] enemyTeam); // had to pass both teams because some classes use ownTeam while others use enemy team

    public abstract void performAction(Character[] ownTeam, Character[] enemyTeam); // wrapper function for doDamage, heal and stun
}
