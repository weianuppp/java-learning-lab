import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int fahrenheit = scanner.nextInt();
        int celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println("对应的摄氏温度(整数)为" + celsius + "°C");
    }
}
