package KS;
import java.util.Scanner;
/**
 * PTA1001 题目：卡拉兹猜想（3n+1问题）
 * 要求：计算给定的正整数 n 计算到 1 需要的步骤
 */
public class PTA1001 {
    public static void main(String arg[]){// 主函数
        Scanner scanner=new Scanner(System.in);// 创建一个对象
        int a=scanner.nextInt();// 输入正整数
        int count=0;// 加入一个计数器
        while (a!=1){// a！=1时循环开始
            if (a%2==0){// 判断a是否为偶数
                a=a/2;// a为偶数时除以2
            }else {// a为奇数时
                a=(3*a+1)/2;// a为奇数时乘3加1再除以2
            }
            count++;// 计数器加1
        }
        System.out.println(count);// 输出结果即计数器count
        scanner.close();// 关闭对象
    }
}
