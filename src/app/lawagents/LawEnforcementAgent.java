package app.lawagents;

import app.gang.Player;
import app.weapons.ShootingAccuracy;
import app.weapons.Speed;
import app.weapons.Weapon;

import java.util.Random;

public abstract class LawEnforcementAgent {
    protected String name;
    protected Weapon weapon;
    protected int health;
    protected int armorLevel;
    protected int requiredStars;
    protected ShootingAccuracy shootingAccuracy;
    protected Speed speed;
    protected int hitChance; // percent
    protected boolean isDead;
    protected Player playerRef;

    public LawEnforcementAgent(String name, Weapon weapon, int health, int armorLevel, int requiredStars,
                               ShootingAccuracy acc, Speed speed, Player playerRef) {
        this.name = name;
        this.weapon = weapon;
        this.health = health;
        this.armorLevel = armorLevel;
        this.requiredStars = requiredStars;
        this.shootingAccuracy = acc;
        this.speed = speed;
        this.playerRef = playerRef;
        this.isDead = false;
        computeBaseHitChance();
    }

    private void computeBaseHitChance() {

        int base = 50;
        // speed adds
        switch (speed) {
            case Speed.REGULAR -> base += 5;
            case Speed.FAST -> base += 10;
            case Speed.VERY_FAST -> base += 20;
        }
        // accuracy adds
        switch (shootingAccuracy) {
            case ShootingAccuracy.REGULAR -> base += 5;
            case ShootingAccuracy.EXPERT -> base += 10;
            case ShootingAccuracy.MASTER -> base += 20;
        }
        // сохраняем
        this.hitChance = base;
    }

    public String getName() {
        return name;
    }

    public boolean isDead() { return isDead; }


    public void onStarChange(int currentStars) {
        if (isDead) return;
        if (shouldChase(currentStars)) {
            System.out.println("I am " + name + ", I join the chase at " + currentStars + " stars!");
        }
    }


    public boolean shouldChase(int currentStars) {
        return currentStars >= requiredStars;
    }


    public void shootPlayer() {
        if (isDead) return;
        Random rnd = new Random();
        int roll = rnd.nextInt(100); // 0..99
        System.out.println("Agent " + name + " (accuracy=" + shootingAccuracy + ", speed=" + speed + ") attempts to hit. Hit chance = " + hitChance + "%");
        if (roll < hitChance) {
            System.out.println("Agent " + name + " hit the player!");
            int dmg = weapon.attack();
            if (dmg > 0) {
                playerRef.takeDamage(dmg);
            } else {
                System.out.println("Agent " + name + " didn't deal damage this turn (maybe reloading).");
            }
        } else {
            System.out.println("Agent " + name + " missed the shot.");
        }
    }


    public void takeDamage(int damage) {
        if (isDead) return;
        System.out.println("Agent " + name + " took " + damage + " damage.");
        if (armorLevel >= damage) {
            armorLevel -= damage;
            System.out.println(name + "'s armor absorbed the damage. Armor left: " + armorLevel);
        } else {
            int remaining = damage - Math.max(armorLevel, 0);
            armorLevel = Math.max(0, armorLevel - damage);
            health -= remaining;
            System.out.println(name + " health is now " + Math.max(0, health));
        }
        if (health <= 0) {
            isDead = true;
            health = 0;
            System.out.println(name + " died.");
        }
    }

    @Override
    public String toString() {
        return String.format("%s (%s) HP:%d ARM:%d weapons.Weapon:%s", name, this.getClass().getSimpleName(), health, armorLevel, weapon.getWeaponName());
    }
}
