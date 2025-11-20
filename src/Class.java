public class Class {
    public static int[]secondBigNumber(int[]array){
        int[] arrayOrder = {1, 53, 82, 2, 5, 12, 57,46,67,666};

        int secondBig = arrayOrder[1];
        int big = arrayOrder[0];

        if (big>secondBig){
            int temp = big;
            big=secondBig;
            secondBig=temp;
        }

        for (int leftHand : arrayOrder) {
            if (leftHand > big) {
                secondBig = big;
                big = leftHand;
            } else if (leftHand > secondBig) {
                secondBig = leftHand;
            }


        }
        return new int[]{big,secondBig};
    }
}
