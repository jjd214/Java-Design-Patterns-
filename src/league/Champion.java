package league;

public class Champion implements IChampion {
    String name;
    public Champion (String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }
    @Override
    public void addBuff() {

    }
}
