package Day01.Test;


// Array  数组
public class Test02 {
    public static void main(String[] args){


        int[] ns = new int[]{68, 79, 91, 85, 62 };
//        int[] ns = {68, 79, 91, 85, 62 }

        // 数组下标从 0 开始，长度为 5 的数组合法下标是 0~4
        System.out.println(ns.length);

        ns = new int[]{34,56,78};
        System.out.println(ns.length);

        //字符串是引用类型
        String[] names ={"ABC", "XYZ", "zoo"};
        String s = names[1];
        names[1] = "cat";
        System.out.println(s); // s是"XYZ"还是"cat"?
        //输出XYZ  s绑定"XYZ",而不是names[1]


    }

}
