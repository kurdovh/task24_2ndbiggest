import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Scanner scanner = new Scanner(System.in);
//
        int[] arrayOrder = {1, 53, 82, 2, 5, 12, 57,46,67,666};

        int [] result = Class.secondBigNumber(arrayOrder);

//        int secondBig = arrayOrder[1];
//        int big = arrayOrder[0];
//
//        if (big>secondBig){
//            int temp = big;
//            big=secondBig;
//            secondBig=temp;
//        }
//
//        for (int leftHand : arrayOrder) {
//            if (leftHand > big) {
//                secondBig = big;
//                big = leftHand;
//            } else if (leftHand > secondBig) {
//                secondBig = leftHand;
//            }
//
//
//        }
        System.out.println(Arrays.toString(result));
//        System.out.println(secondBig);
        }


    }


