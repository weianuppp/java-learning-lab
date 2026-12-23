public class TicketSalesSystem {
    public static void main(String[] args) {
        // TicketWindow window1 = new TicketWindow();
        // window1.setName("窗口1");
        // window1.start();
        // TicketWindow window2 = new TicketWindow();
        // window2.setName("窗口2");
        // window2.start();
        // TicketWindow window3 = new TicketWindow();
        // window3.setName("窗口3");
        // window3.start();

        Runnable window = new ThicketWindow2();
        new Thread(window, "窗口4").start();
        new Thread(window, "窗口5").start();
        new Thread(window, "窗口6").start();
    }
}

class TicketWindow extends Thread {
    static private int tickets = 300;

    @Override
    public void run() {
        while (true) {
            try {
                sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (tickets > 0) {
                Thread th = Thread.currentThread();
                String name = th.getName();
                System.out.println(name + "正在出售第" + tickets-- + "张门票");
            } else {
                System.out.println("票卖完了");
                break;
            }
        }
    }
}

class ThicketWindow2 implements Runnable {
    private int tickets = 100;

    @Override
    public void run() {
        while (true) {
            if (tickets > 0) {
                Thread th = Thread.currentThread();
                String name = th.getName();
                System.out.println(name + "正在出售第" + tickets-- + "张门票");
            } else {
                System.out.println("票卖完了");
                break;
            }
        }
    }
}
