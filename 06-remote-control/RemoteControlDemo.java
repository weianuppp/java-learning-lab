import java.util.Scanner;

public class RemoteControlDemo {
    public static void main(String[] args) {
        Television television = new Television();
        RemoteController remoteController = new RemoteController();
        remoteController.open(television);
        remoteController.change(television, "少儿频道");
        remoteController.close(television);
    }
}

class Television {
    private boolean poweredOn;

    public void open() {
        if (!poweredOn) {
            poweredOn = true;
            System.out.println("电视机已成功开机!");
        }
    }

    public void close() {
        if (poweredOn) {
            poweredOn = false;
            System.out.println("电视机已成功关机!");
        }
    }

    public void change(String channelName) {
        if (!poweredOn) {
            System.out.println("电视机尚未开机!");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("你确定要换台吗？(Y/N)");
            if (scanner.nextLine().equalsIgnoreCase("Y")) {
                System.out.println("电视机已切换{" + channelName + "}频道");
            } else {
                System.out.println("电视机频道没有切换!");
            }
        }
    }
}

class RemoteController {
    public void open(Television television) {
        television.open();
    }

    public void close(Television television) {
        television.close();
    }

    public void change(Television television, String channelName) {
        television.change(channelName);
    }
}
