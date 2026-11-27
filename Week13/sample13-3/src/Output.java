public class Output {

    public static void display(String message, int value){
        System.out.printf("%s = %,dcm\n", message, value);
    }

    public static void display(String message, double value){
        System.out.printf("%s = %,.2fcm² \n", message, value);
    }

}