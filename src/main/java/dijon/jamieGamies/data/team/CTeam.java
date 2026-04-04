package dijon.jamieGamies.data.team;

import dijon.jamieGamies.JamieGamies;
import dijon.jamieGamies.data.LuckpermsManager;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class CTeam {

    String name;
    String luckGroup;
    int color;
    double points;
    Set<UUID> players = new HashSet<>();

    public CTeam(String name, String luckGroup, int color) {
        this.name = name;
        this.luckGroup = luckGroup;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public int getColor() {
        return color;
    }

    protected String getLuckGroup() {
        return luckGroup;
    }

    protected void setLuckGroup(String luckGroup) {
        this.luckGroup = luckGroup;
    }

    protected void addPlayer(UUID uuid){
        players.add(uuid);
        LuckpermsManager.addPlayerToTeamGroup(uuid, this);
    }

    protected void removePlayer(UUID uuid){
        players.remove(uuid);
    }

    protected boolean containsPlayer(UUID uuid){
        return players.contains(uuid);
    }

    public Set<UUID> getPlayers() {
        return players;
    }


    protected void addPoints(int points){
        animateChange(points, 40);
    }

    protected void addPointsDirectly(double points){
        this.points += points;
        if(this.points < 0){
            this.points = 0;
        }
    }

    protected int getPoints(){
        return (int) Math.round(points);
    }

    protected void setPoints(int points) {
        this.points = points;
    }

    private void animateChange(int money, int length){
        ArrayList<Double> animationFrames = new ArrayList<>();
        double sum = 0;
        for(int i=1; i<length + 1; i++){
            double easeAddition = easingFunctionInterval(length, i);
            easeAddition *= money;
            animationFrames.add(easeAddition);
            sum += easeAddition;
        }

        double remaining = money - sum;

        animationFrames.set(0, animationFrames.getFirst() + remaining);

        CTeam self = this;

        BukkitRunnable animation = new BukkitRunnable() {
            int count = 0;
            @Override
            public void run() {
                self.addPointsDirectly(animationFrames.get(count));
                count++;
                if(count >= animationFrames.size()) cancel();
            }
        };

        animation.runTaskTimer(JamieGamies.INSTANCE, 0, 1);
    }

    private double easingFunctionInterval(double max, double x){
        double cumulativePosition = max - Math.pow(1 - (x/max), 5);

        if(x <= 1) return cumulativePosition;

        double prevCumulativePosition = max - Math.pow(1 - ((x - 1)/max), 5);

        return cumulativePosition - prevCumulativePosition;
    }


    public void setPlayers(Set<UUID> players) {
        this.players = players;
    }

    public String getDisplayName() {
        String displayName = name;
        return displayName.replace("_", " ");
    }
}
