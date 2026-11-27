public class BusCardDemo {
    public static void main(String[] args) {
        BusCard elderCard = new ElderCard("老年卡");
        BusCard studentCard = new StudentCard("学生卡");
        elderCard.voice();
        studentCard.voice();
    }
}

abstract class BusCard {
    protected final String type;

    public BusCard(String type) {
        this.type = type;
    }

    public abstract void voice();
}

class ElderCard extends BusCard {
    public ElderCard(String type) {
        super(type);
    }

    @Override
    public void voice() {
        System.out.println("老年卡");
    }
}

class StudentCard extends BusCard {
    public StudentCard(String type) {
        super(type);
    }

    @Override
    public void voice() {
        System.out.println("学生卡");
    }
}
