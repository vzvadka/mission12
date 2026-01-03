package app.gang;

import app.lawagents.*;

public class GangMember {
    private String name;

    public GangMember(String name) {
        this.name = name;
    }

    public void shout(LawEnforcementAgent agent) {
        // Behaviour: print who arrived based on agent type
        if (agent instanceof Cop) {
            System.out.println("Gang shouts: Cop arrived!");
        } else if (agent instanceof Helicopter) {
            System.out.println("Gang shouts: Helicopter arrived!");
        } else if (agent instanceof SWAT) {
            System.out.println("Gang shouts: SWAT arrived!");
        } else if (agent instanceof FBI) {
            System.out.println("Gang shouts: FBI arrived!");
        } else if (agent instanceof Soldier) {
            System.out.println("Gang shouts: Soldier arrived!");
        } else {
            System.out.println("Gang shouts: Reinforcements arrived!");
        }
    }
}

