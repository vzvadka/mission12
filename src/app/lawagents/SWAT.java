package app.lawagents;

import app.gang.Player;
import app.weapons.ShootingAccuracy;
import app.weapons.Smg;
import app.weapons.Speed;

public class SWAT extends LawEnforcementAgent {
    public SWAT(String name, Player playerRef) {
        super(name, new Smg(), 50, 100, 4, ShootingAccuracy.EXPERT, Speed.FAST, playerRef);
    }
}