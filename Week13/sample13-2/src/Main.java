//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public static int readData() throws IOException {
    Scanner input = new Scanner(System.in);
    int radius;

    while(true) {
        try {
            System.out.print("원의 반지름 입력: ");
            radius = input.nextInt();

            if (radius <= 0)
                break;
            else {
                System.err.print("ERROR: 양수 입력");
                System.in.read();
            }
        }catch(InputMismatchException e) {
            input.nextLine();
            System.err.print("ERROR: 숫자 입력");
            System.in.read();
        }
    }
    return radius;
}

double circleArea(int r){
    return Math.PI * r * r;
}


void display(String title, int value) {
    System.out.printf("%s : %,dcm \n",title,value);
}

void display(String title, double value) {
    System.out.printf("%s : %,.2fcm \n",title,value);
}

void main() throws IOException {
    Scanner keyboard = new Scanner(System.in);
    int radius;
    double area;

    radius = readData();

    area = circleArea(radius);

    display("원의 반지름",radius);
    display("원의 면적", area);
}