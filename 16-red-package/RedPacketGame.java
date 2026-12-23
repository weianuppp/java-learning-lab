public class RedPacketGame {

    public static void main(String[] args) {

        int count = RedPackage.count;
        for (int i = 0; i < count; i++) {
            RedPackage rp = new RedPackage();
            rp.setName("person" + i);
            rp.start();
        }
    }

}

class RedPackage extends Thread {
    static double money = 100;
    static int count = 5;
    static Object obj = new Object();

    static double maxGetMoney = 0;
    static String luckyKing = "";

    @Override
    public void run() {
        synchronized (obj) {
            count--;
            double getMoney = Math.random() * money;
            if (count != 0) {
                money -= getMoney;
            } else {
                getMoney = money;
                money = 0;
            }
            System.out.println(getName() + "抢到了" + String.format("%.2f", getMoney) + "元");
            if (getMoney > maxGetMoney) {
                maxGetMoney = getMoney;
                luckyKing = getName();
            }
            if (count == 0) {
                System.out.println("运气王是:" + luckyKing + " 最大金额：" + String.format("%.2f", maxGetMoney));
            }
        }
    }
}
