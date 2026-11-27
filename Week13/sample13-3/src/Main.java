//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() throws IOException {
    int radius;
    double area;

    radius = Input.readData("원의 반지름");

    area = Computer.calcArea(radius);

    Output.display("원의 반지름",radius);
    Output.display("원의 면적", area);
}
