package app.lawagents;

import app.gang.Player;
import app.weapons.ShootingAccuracy;
import app.weapons.Smg;
import app.weapons.Speed;

public class Helicopter extends LawEnforcementAgent {
    public Helicopter(String name, Player playerRef) {
        super(name, new Smg(), 100, 100, 3, ShootingAccuracy.REGULAR, Speed.VERY_FAST, playerRef);
    }
}
