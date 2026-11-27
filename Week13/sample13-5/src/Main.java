//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() throws IOException {
    int[] score;
    int sum;

    Input input = new Input();
    score = input.readData(Subject.values().length);  // call by Value

    Compute compute = new Compute();
    sum = compute.calcTotal(score);    // Call by Reference

    Output output = new Output();
    output.display(score, sum);  // 혼합 형태
}
