
public class Process {

    // 부서별 기본 수당
    // 영업, 개발, 생산, 총무
    int[] departmentAllowance = {
            600000, 300000, 400000, 100000
    };

    // 호봉별 기본급
    int[] basicSalary = {
            2450000,
            2880000,
            3300000,
            4120000,
            5450000
    };

    // 식대
    final int MEAL = 200000;

    // 교통비
    final int TRANSPORT = 100000;


    // 전체 회사 급여 계산
    public void calculateAll(
            String[][][] employees, int[][][] pay
    ) {

        for (int d = 0; d < employees.length; d++) {

            for (int e = 0; e < employees[d].length; e++) {

                // 호봉
                int grade = Integer.parseInt(
                        employees[d][e][2]
                );

                // 기본급
                int salary = basicSalary[grade - 1];

                // 부서별 수당
                int deptPay = departmentAllowance[d];

                // 식대
                int meal = MEAL;

                // 교통비
                int transport = 0;

                if (d == 0 || d == 3) {
                    transport = TRANSPORT;
                }

                // 전체 수당
                int allowance = deptPay + meal + transport;

                // 저축액
                int savings = pay[d][e][0];

                // 지급액
                int payment = salary + allowance - savings;

                // 세금 계산
                int tax = calculateTax(
                        payment, d, deptPay
                );

                // 실 지급액
                int realPay = payment - tax;

                // 배열에 저장
                pay[d][e][1] = allowance;
                pay[d][e][2] = tax;
                pay[d][e][3] = realPay;
            }
        }
    }


    // 세금 계산
    public int calculateTax(
            int payment, int department, int deptPay
    ) {

        // 과세 대상 금액
        int taxable = payment;

        // 개발부는 부서별 기본 수당 면세
        if (department == 1) {
            taxable -= deptPay;
        }

        // 지급액 기준 세율
        double rate;

        if (taxable < 3000000) {

            rate = 0.044;

        } else if (taxable < 4000000) {

            rate = 0.062;

        } else {

            rate = 0.086;
        }

        // 세금 계산
        int tax = (int)(taxable * rate);

        // 100원 미만 버림
        tax = (tax / 100) * 100;

        return tax;
    }


    // 실 지급액 내림차순 정렬
    public void sortSalary(
            String[][][] employees, int[][][] pay
    ) {

        for (int d = 0; d < employees.length; d++) {

            for (int i = 0; i < pay[d].length - 1; i++) {

                for (int j = i + 1; j < pay[d].length; j++) {

                    if (pay[d][i][3] < pay[d][j][3]) {

                        // 급여 배열 교환
                        int[] tempPay = pay[d][i];

                        pay[d][i] = pay[d][j];
                        pay[d][j] = tempPay;

                        // 사원 정보 배열 교환
                        String[] tempEmployee = employees[d][i];

                        employees[d][i] = employees[d][j];
                        employees[d][j] = tempEmployee;
                    }
                }
            }
        }
    }


    // 부서별 평균 실 지급액
    public int getAverage(int[][][] pay, int department) {

        int sum = 0;

        for (int e = 0; e < pay[department].length; e++) {

            sum += pay[department][e][3];
        }

        return sum / pay[department].length;
    }
}


