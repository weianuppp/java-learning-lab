import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入您的姓名:");
        String name = scanner.nextLine();
        System.out.println("请输入您的性别（true代表男性，false代表女性）:");
        boolean isMale = scanner.nextBoolean();
        System.out.println("请输入您的身高，精确到小数点后2位，单位为米:");
        double height = scanner.nextDouble();
        System.out.println("请输入您的体重，单位公斤:");
        int weight = scanner.nextInt();

        double bmi = weight / height / height;
        if (isMale) {
            if (bmi < 20) {
                System.out.println("先生，您的体重过轻，请加强膳食的补充！");
            } else if (bmi < 30) {
                System.out.println("先生，您的体重已经过重，请注意锻炼身体！");
            } else if (bmi < 35) {
                System.out.println("先生，您已经属于肥胖行列，请注意饮食习惯！");
            } else {
                System.out.println("先生，您已经非常肥胖，必须下定决心减肥了！");
            }
        } else {
            if (bmi < 19) {
                System.out.println("女士，您的体重过轻，请加强膳食的补充！");
            } else if (bmi < 24) {
                System.out.println("女士，恭喜您，您的体重适中，请保持！");
            } else if (bmi < 34) {
                System.out.println("女士，您已经属于肥胖行列，请注意饮食习惯！");
            } else {
                System.out.println("女士，您已经非常肥胖，必须下定决心减肥了！");
            }
        }
    }
}
