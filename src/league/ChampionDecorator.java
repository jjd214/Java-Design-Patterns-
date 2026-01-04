package league;

public class ChampionDecorator implements IChampion {
    IChampion champion;
    public ChampionDecorator (IChampion champion) {
        this.champion = champion;
    }

    @Override
    public String getName() {
        return champion.getName();
    }

    @Override
    public void addBuff() {
        champion.addBuff();
    }

}
