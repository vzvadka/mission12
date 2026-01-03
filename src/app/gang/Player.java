package app.gang;

import app.lawagents.LawEnforcementAgent;
import app.weapons.Bazooka;
import app.weapons.Weapon;

public class Player {
    private int health;
    private Weapon weapon;
    private boolean isDead;

    public Player() {
        this.health = 100;
        this.weapon = new Bazooka();
        this.isDead = false;
    }

    public Player(Weapon startWeapon) {
        this.health = 100;
        this.weapon = startWeapon;
        this.isDead = false;
    }

    public boolean isDead() { return isDead; }

    public void takeDamage(int damage) {
        System.out.println("Player took " + damage + " damage.");
        health -= damage;
        if (health > 0) {
            System.out.println("Player health is now " + health);
        } else {
            health = 0;
            isDead = true;
            System.out.println("Player died. Mission failed.");
        }
    }

    public void setWeapon(Weapon w) {
        this.weapon = w;
    }

    public Weapon getWeapon() {
        return weapon;
    }
     public void shootLawEnforcementAgent(LawEnforcementAgent agent) {
         System.out.println("Player shoots at " + agent.getName());
         if (weapon.isShootable()) {
             if (weapon.getAmmoCount() == 0) {
                 weapon.reload();
                 System.out.println("No ammo to shoot this turn.");
                 return;
             }
         }
         int dmg = weapon.attack();
         if (dmg <= 0) {

             return;
         }
         agent.takeDamage(dmg);
     }
}