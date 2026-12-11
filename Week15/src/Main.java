//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() throws IOException {
    String[] departments = {"영업", "개발", "생산", "총무"};
    String[][][] employees = {
            // [0] 영업부 (3명)
            {
                    {"1111", "김영업", "1"},
                    {"1222", "박영업", "2"},
                    {"1333", "장영업", "3"}
            },
            // [1] 개발부 (2명)
            {
                    {"2111", "함개발", "2"},
                    {"2222", "손개발", "4"}
            },
            // [2] 생산부 (3명)
            {
                    {"3111", "김생산", "1"},
                    {"3222", "박생산", "5"},
                    {"3333", "이생산", "3"}
            },
            // [3] 총무부 (2명)
            {
                    {"4111", "김총무", "2"},
                    {"4222", "정총무", "1"}
            }
    };


    // 급여 정보 배열
    // [0] 저축액
    // [1] 급여액
    // [2] 지급액
    // [3] 세금
    // [4] 실 지급액

    Input input = new Input();
    Process process = new Process();
    Output output = new Output();

    int[][][] pay = new int[employees.length][][];

    for (int d = 0; d < employees.length; d++) {
        pay[d] = new int[employees[d].length][5];
        input.readSave(employees[d], pay[d], departments[d]);
    }



    process.calculateAll(employees, pay);

    process.sortSalary(employees, pay);

    output.display(employees, pay,departments, process);


}
