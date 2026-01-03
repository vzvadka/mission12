package app.lawagents;

import app.gang.Player;
import app.weapons.ShootingAccuracy;
import app.weapons.Smg;
import app.weapons.Speed;

public class FBI extends LawEnforcementAgent {
    public FBI(String name, Player playerRef) {
        super(name, new Smg(), 100, 100, 5, ShootingAccuracy.MASTER, Speed.VERY_FAST, playerRef);
    }
}