package Day01.Test;


/*
print     不换行
printf    %d %s...  参数
println   自动换行

*/
public class Test01 {
    public static void main(String[] args) {
        // 请将下面一组int值视为字符的Unicode码，把它们拼成一个字符串：
        int a = 72;
        int b = 105;
        int c = 65281;
        // FIXME:
        //   如果用+连接字符串和其他数据类型，会将其他数据类型先自动转型为字符串，再连接
        String s = ""+a + b + c;
        System.out.println(s);

    }
}