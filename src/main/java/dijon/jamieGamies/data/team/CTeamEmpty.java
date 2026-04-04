package dijon.jamieGamies.data.team;

import dijon.jamieGamies.data.LuckpermsManager;

import java.util.UUID;

public class CTeamEmpty extends CTeam{

    public CTeamEmpty(String name, int color) {
        super(name, "BLAHHHHHHBDFKUSBDDFYHBSDFG", color);
    }

    @Override
    protected void addPlayer(UUID uuid){
        LuckpermsManager.removePlayerFromAllTeamGroups(uuid);
    }

    @Override
    protected void addPoints(int points) {
        return;
    }
}
