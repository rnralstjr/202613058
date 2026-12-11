import java.io.IOException;
import java.util.Scanner;

public class Input {
    Scanner keyboard = new Scanner(System.in);

    public void readSave(String[][] employees, int[][] pay, String departments) throws IOException {
        System.out.println("\n[" + departments + "부]");
        for (int i = 0; i < employees.length; i++) {
            while (true) {
                System.out.printf("%s 저축액 입력(최대 500,000원) : ",employees[i][1]);
                int save = keyboard.nextInt();
                if (save < 0 || save >500000) {
                    System.err.print("ERROR : 최대 50만원 까지 입력");
                    System.in.read();
                }
                else {
                    pay[i][0] = save;
                    break;
                }

            }
        }

    }
}
