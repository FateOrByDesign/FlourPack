public class Main{
    public static void main(String[] args){
        System.out.println(canPack(2,3, 14));
    }
    public static boolean canPack(int bigCount, int smallCount, int goal) {
        if (bigCount < 0 || smallCount < 0 || goal < 0) {
            return false;
        }
        int possibleBigCount = goal / 5;
        int possibleSmallCount = goal % 5;
        int difference = 0;
        if (bigCount >= possibleBigCount &&  possibleSmallCount <= smallCount) {
            return true;
        }
        else if (possibleBigCount > bigCount){
            difference = goal - bigCount * 5;
            if (smallCount >= difference){
                return true;
            }
            return false;
        }
        return false;
    }
}