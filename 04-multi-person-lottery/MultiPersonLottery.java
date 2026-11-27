import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class MultiPersonLottery {
    private static final String[] NAMES = {
            "美国队长", "钢铁侠", "绿巨人", "蜘蛛侠", "黑寡妇",
            "鹰眼", "蝙蝠侠", "金刚狼", "泰迦奥特曼", "假面骑士zeroone"
    };

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("************欢迎来到超级英雄抽奖系统************");
        System.out.println("请设置中奖人数:");
        int winnerCount = scanner.nextInt();

        if (winnerCount < 1 || winnerCount > NAMES.length) {
            System.out.println("中奖人数必须在 1 到 " + NAMES.length + " 之间");
            return;
        }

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

        chooseWinners(winnerCount);
    }

    private static void chooseWinners(int winnerCount) {
        Set<Integer> winnerIndexes = new HashSet<>();
        while (winnerIndexes.size() < winnerCount) {
            winnerIndexes.add((int) (Math.random() * NAMES.length));
        }

        if (winnerCount == 1) {
            int winnerIndex = winnerIndexes.iterator().next();
            System.out.println("恭喜" + NAMES[winnerIndex] + "中奖了");
            return;
        }

        System.out.println("恭喜以下" + winnerCount + "位，你们中奖了 ");
        for (int index : winnerIndexes) {
            System.out.println(NAMES[index]);
        }
    }
}
