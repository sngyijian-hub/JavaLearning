package Day02;
import java.util.Scanner;

/*请用if ... else编写一个程序，用于计算体质指数BMI，并打印结果。

BMI结果：
过轻：低于18.5
正常：18.5 ~ 25
过重：25 ~ 28
肥胖：28 ~ 32
非常肥胖：高于32
*/

public class D2_02 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入体重(kg):");
        double weight = scanner.nextDouble();
        System.out.print("请输入身高(m):");
        double height = scanner.nextDouble();

        double BMI = weight / (height * height);
        System.out.printf("你的 BMI 指数为：%.2f%n", BMI);

        // 判断 BMI 范围
        if (BMI < 18.5) {
            System.out.println("身体状况：过轻");
        } else if (BMI < 25) {
            System.out.println("身体状况：正常");
        } else if (BMI < 28) {
            System.out.println("身体状况：过重");
        } else if (BMI < 32) {
            System.out.println("身体状况：肥胖");
        } else {
            System.out.println("身体状况：非常肥胖");
        }
        scanner.close();
    }
}
