public class Calculator {
    private static int count = 0;
    protected static double lastResult=0;
    public static String name = "MyCalculator";

    public static float add(float a, float b){
        count ++;
        lastResult=(double) a+b;
        return a+b;
    }
    protected static float subtract(float a, float b){
        count ++;
        lastResult=(double) a-b;
        return a-b;
    }
    public static double multiply(double a, double b){
        count++;
        lastResult=a*b;
        return a*b;
    }
    public static double divide(double a, double b){
        count++;
        lastResult=a/b;
        return a/b;
    }
    private static void resetCalculator(){
        lastResult=0;
    }
    public static void monthlyReset(){
        resetCalculator();
    }
    public static void showTotalCalculations(){
        System.out.println("Total Calculation is: "+count);
    }
    public static void showLastResult(){
        int lastResult=50;
        System.out.println("Local Last Result: "+lastResult);
        System.out.println("Instance Last Result: "+Calculator.lastResult);
    }


    public static void main(String[] args) {
        System.out.println("Welcome to "+name);
        System.out.println("5 + 3.4 = "+add(5,3.4f));
        System.out.println("9 - 2 = "+subtract(9,2));
        showLastResult();
        monthlyReset();
        showLastResult();
        showTotalCalculations();
        System.out.println("6.2 x 50 = "+multiply(6.2,50));
        System.out.println("100 / 23 = "+divide(100,23));
        showLastResult();
        showTotalCalculations();
    }
}
