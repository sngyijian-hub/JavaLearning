package Day02;
import java.util.Scanner;

/*请帮小明同学设计一个程序，输入上次考试成绩（int）和本次考试成绩（int），
 然后输出成绩提高的百分比，保留两位小数位（例如，21.75%  */
public class D2_01 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.printf("请输入上次考试成绩:");
        int score01 = scanner.nextInt();
        System.out.printf("请输入本次考试成绩:");
        int score02 = scanner.nextInt();
        //成绩 提高或下降。
        float diff = score02 - score01;
        float percent = diff / score01;

        System.out.printf(diff > 0? "成绩提高了%.2f%%" : "成绩下降了%.2f%%",percent);

    }
}
