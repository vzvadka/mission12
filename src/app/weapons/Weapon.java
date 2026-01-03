package app.weapons;

public class Weapon {
    private final String name ;
    private final int maxAmmo;
    private final int damage;
    private int currentAmmo;
    private final boolean isShootable ;

    public String getWeaponName()
    {
        return this.name;
    }

    public int getAmmoCount()
    {
        return this.currentAmmo;
    }

    public Weapon(String name, int maxAmmo, int damage, boolean isShootable) {
        this.name = name;
        this.maxAmmo = maxAmmo;
        this.damage = damage;
        this.currentAmmo = maxAmmo;
        this.isShootable = isShootable;
    }

    public int fire()
    {
        if(this.currentAmmo>0) {
            this.currentAmmo-=1;
            System.out.println(name + " shooting and takes " + getDamage() + " damage") ;
            return this.getDamage();
        }
        return 0;
    }


    public void reload()
    {
        if(this.currentAmmo!=this.maxAmmo)
        {
            this.currentAmmo = this.maxAmmo;
        }
    }
    public int attack() {
        if (!isShootable()) {
            System.out.println("Attack (melee) with " + name);
            return getDamage();
        } else {
            if (currentAmmo > 0) {
                currentAmmo--;
                System.out.println("Fired " + name + ", ammo left: " + currentAmmo);
                return getDamage();
            } else {
                System.out.println(name + " has no ammo. Reloading...");
                reload();

                return 0;
            }
        }
    }

    public int getDamage() {
        return damage;
    }

    public boolean isShootable() {
        return isShootable;
    }

}
