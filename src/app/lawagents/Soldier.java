package app.lawagents;

import app.gang.Player;
import app.weapons.M16;
import app.weapons.ShootingAccuracy;
import app.weapons.Speed;

public class Soldier extends LawEnforcementAgent {
    public Soldier(String name, Player playerRef) {
        super(name, new M16(), 100, 100, 6, ShootingAccuracy.MASTER, Speed.VERY_FAST, playerRef);
    }
}

