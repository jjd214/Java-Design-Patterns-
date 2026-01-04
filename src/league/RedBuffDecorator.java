package league;

public class RedBuffDecorator extends ChampionDecorator {
    public RedBuffDecorator (IChampion champion) {
        super(champion);
    }
    @Override
    public void addBuff() {
        super.addBuff();
        System.out.println(getName() + " gained red buff!");
    }
}
