public class ChargeCalculationDemo {
    public static void main(String[] args) {
        Charge bus = new Bus();
        Taxi taxi = new Taxi();
        taxi.setDistance(40);
        Charge cinema = new Cinema();
        bus.receive();
        taxi.receive();
        cinema.receive();
    }
}

interface Charge {
    void receive();
}

class Bus implements Charge {
    @Override
    public void receive() {
        System.out.println("公交车收费2元");
    }
}

class Taxi implements Charge {
    private double distance;

    @Override
    public void receive() {
        double fee = 8 + distance / 2 * 0.4;
        System.out.println("出租车收费" + fee + "元");
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
}

class Cinema implements Charge {
    @Override
    public void receive() {
        System.out.println("电影院收费50元");
    }
}
