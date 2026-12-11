
public class Output {

    public void display(
            String[][][] employees,
            int[][][] pay,
            String[] departments,
            Process process
    ) {

        System.out.println("\n");
        System.out.println("==============================================");
        System.out.println("                 급 여 대 장");
        System.out.println("==============================================");

        for (int d = 0; d < employees.length; d++) {

            System.out.println("\n[" + departments[d] + "부]");

            System.out.println(
                    "**********************************************************************"
            );

            System.out.printf(
                    "%-8s %-8s %4s %14s %12s %12s %12s %14s%n",
                    "사번",
                    "이름",
                    "호봉",
                    "급여액",
                    "수당",
                    "저축액",
                    "세금",
                    "실지급액"
            );

            System.out.println(
                    "**********************************************************************"
            );

            for (int e = 0; e < employees[d].length; e++) {

                int grade = Integer.parseInt(
                        employees[d][e][2]
                );

                // 기본급
                int salary = process.basicSalary[grade - 1];

                System.out.printf(
                        "%-8s %-8s %4d %,14d %,12d %,12d %,12d %,14d%n",

                        employees[d][e][0],
                        employees[d][e][1],
                        grade,

                        salary,
                        pay[d][e][1],
                        pay[d][e][0],
                        pay[d][e][2],
                        pay[d][e][3]
                );
            }

            System.out.println(
                    "**********************************************************************"
            );

            System.out.printf(
                    "%s부 평균 실지급액 : %,d원%n",

                    departments[d],
                    process.getAverage(pay, d)
            );
        }

        System.out.println("\n==============================================");
        System.out.println("                  계산 종료");
        System.out.println("==============================================");
    }
}


