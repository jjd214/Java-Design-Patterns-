package league;

public class BlueBuffDecorator extends ChampionDecorator {
    public BlueBuffDecorator (IChampion champion) {
        super(champion);
    }
    @Override
    public void addBuff() {
        super.addBuff();
        System.out.println(getName() + " gained blue buff!");
    }
}
