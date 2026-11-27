import java.util.Scanner;

public class SinglePersonLottery {
    private static final String[] NAMES = {
            "美国队长", "钢铁侠", "绿巨人", "蜘蛛侠", "黑寡妇",
            "鹰眼", "蝙蝠侠", "金刚狼", "泰迦奥特曼", "假面骑士zeroone"
    };

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("************欢迎来到超级英雄抽奖系统************");
        System.out.println("点击s开始抽奖");

        String command = scanner.next();
        while (!command.equals("s")) {
            System.out.println("请输入s开始抽奖");
            command = scanner.next();
        }

        System.out.println("名单开始滚动...");
        for (int i = 0; i < 50; i++) {
            int index = i % NAMES.length;
            Thread.sleep(100);
            System.out.println(NAMES[index]);
        }

        int winnerIndex = (int) (Math.random() * NAMES.length);
        System.out.println("恭喜" + NAMES[winnerIndex] + "中奖了!");
    }
}
