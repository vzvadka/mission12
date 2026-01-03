package app.gang;

import app.lawagents.LawEnforcementAgent;

import java.util.ArrayList;
import java.util.List;

public class Stars {
    private int currentStarStatus = 0;
    private List<LawEnforcementAgent> lawEnforcementAgents = new ArrayList<>();
    private GangMember gangMember;

    public Stars(GangMember gm) {
        this.gangMember = gm;
    }

    public void registerLawEnforcementAgent(LawEnforcementAgent agent) {
        lawEnforcementAgents.add(agent);
    }

    public void setCurrentStarStatus(int stars) {
        System.out.println("***** Stars changed to " + stars + " *****");
        this.currentStarStatus = stars;
        // Notify agents
        for (LawEnforcementAgent agent : lawEnforcementAgents) {
            if (agent.shouldChase(stars) && !agent.isDead()) {
                agent.onStarChange(stars);
                // gang member shouts when reinforcements arrive
                gangMember.shout(agent);
            }
        }
    }

    public int getCurrentStarStatus() {
        return currentStarStatus;
    }

    public List<LawEnforcementAgent> getActiveAgents() {
        List<LawEnforcementAgent> res = new ArrayList<>();
        for (LawEnforcementAgent a : lawEnforcementAgents) {
            if (!a.isDead() && a.shouldChase(currentStarStatus)) res.add(a);
        }
        return res;
    }
}
