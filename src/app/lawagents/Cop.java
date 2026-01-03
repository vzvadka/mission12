package app.lawagents;

import app.weapons.Baton;
import app.weapons.Pistol;
import app.gang.Player;
import app.weapons.ShootingAccuracy;
import app.weapons.Speed;

public class Cop extends LawEnforcementAgent {
    public Cop(String name, Player playerRef, int starAtCreation) {

        super(name, new Pistol(), 100, 1, 1, ShootingAccuracy.REGULAR, Speed.REGULAR, playerRef);

        if (starAtCreation >= 1) {

        }
    }

    @Override
    public void onStarChange(int currentStars) {

        if (isDead) return;
        if (currentStars >= 2) {
            this.weapon = new Pistol();
        } else if (currentStars >= 1) {
            this.weapon = new Baton();
        }
        super.onStarChange(currentStars);
    }
}