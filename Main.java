import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("계좌번호를 적어주세요: ");
        String accountNumber = sc.nextLine();

        Account account = new Account(accountNumber, 10000);
        Manager manager = new Manager();

        int checkMenu = 0;
        int chooseOption = 0;
        String category = "";
        int amount = 0;
        boolean loopCheck = true;

        while(loopCheck == true){
            System.out.println("무엇을 하시겠습니까?");
            System.out.println("--------------고르시오--------------");
            System.out.println("1.입금  2.출금  3.장부 출력  4.종료");
            System.out.println("----------------------------------");
            System.out.print("숫자입력: ");

            checkMenu = sc.nextInt();

            if(checkMenu == 1){
                sc.nextLine();

                System.out.print("어디에 입금하시겠습니까? ");
                category = sc.nextLine();

                System.out.print("얼마를 입금하시겠습니까? ");
                amount = sc.nextInt();

                System.out.println("");
                manager.recordIncome(category, amount, account);
            }

            else if(checkMenu == 2){
                sc.nextLine();

                System.out.print("어디에 출금하시겠습니까? ");
                category = sc.nextLine();

                System.out.print("얼마를 출금하시겠습니까? ");
                amount = sc.nextInt();

                manager.recordExpense(category, amount, account);
            }

            else if(checkMenu == 3){
                System.out.println("무슨 장부를 출력하시겠습니까?");
                System.out.println("1.전체  2.입금  3.출금  4.카테고리");
                chooseOption = sc.nextInt();

                // TODO : 위에 옵션 구현하기
                
                manager.printLedger();
            }

            else if(checkMenu == 4){
                System.out.println("종료합니다.");
                loopCheck = false;
            }

        /* manager.recordIncome("운동", 10, account);
        manager.recordExpense("운동", 50, account);

        manager.printLedger();

        int foodTotal = manager.getTotalByCategory("음식");
        System.out.println("음식 총합: " + foodTotal + "원");

        System.out.println("운동 총합: " + manager.getTotalByCategory("운동") + "원");

        manager.printLedgerByCategory("운동");
        */
        }
    }
}