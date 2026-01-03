package app;

import app.gang.GangMember;
import app.gang.Player;
import app.gang.Stars;
import app.lawagents.*;
import app.weapons.Bazooka;

import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Player player = new Player(new Bazooka());

        GangMember gangMember = new GangMember("Gangster");
        Stars stars = new Stars(gangMember);


        Cop cop1 = new Cop("Cop 1", player, 0);
        Cop cop2 = new Cop("Cop 2", player, 0);
        Cop cop3 = new Cop("Cop 3", player, 0);

        Helicopter heli1 = new Helicopter("Helicopter 1", player);
        Helicopter heli2 = new Helicopter("Helicopter 2", player);

        SWAT swat = new SWAT("SWAT Unit 1", player);

        FBI fbi = new FBI("FBI Agent 1", player);

        Soldier soldier = new Soldier("Soldier 1", player);

        // Register all agents
        stars.registerLawEnforcementAgent(cop1);
        stars.registerLawEnforcementAgent(cop2);
        stars.registerLawEnforcementAgent(cop3);
        stars.registerLawEnforcementAgent(heli1);
        stars.registerLawEnforcementAgent(heli2);
        stars.registerLawEnforcementAgent(swat);
        stars.registerLawEnforcementAgent(fbi);
        stars.registerLawEnforcementAgent(soldier);


        stars.setCurrentStarStatus(6);


        System.out.println("\n=== Combat begins ===\n");

        List<LawEnforcementAgent> activeAgents = stars.getActiveAgents();


        boolean playerWon = false;
        while (!player.isDead()) {

            activeAgents = stars.getActiveAgents();
            if (activeAgents.isEmpty()) {
                playerWon = true;
                break;
            }



            Iterator<LawEnforcementAgent> it = activeAgents.iterator();
            while (it.hasNext() && !player.isDead()) {
                LawEnforcementAgent agent = it.next();
                if (agent.isDead()) continue;


                player.shootLawEnforcementAgent(agent);


                if (agent.isDead()) {
                    System.out.println(agent.getName() + " has been neutralized by Player.");
                    continue;
                }


                agent.shootPlayer();


                if (player.isDead()) break;
            }


            activeAgents = stars.getActiveAgents();
            if (activeAgents.isEmpty()) {
                playerWon = true;
                break;
            }


            System.out.println("\n--- End of combat round ---\n");

        }

        System.out.println("\n=== Combat ended ===");
        if (playerWon) {
            System.out.println("Victory! Player survived and neutralized all pursuing agents.");
        } else {
            System.out.println("Defeat. Player was killed.");
        }

    }
}
