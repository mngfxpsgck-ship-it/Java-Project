public class Manager{
    private String[] ledger = new String[100];
    private String[] categoryList = new String[100];
    private int[] amountList = new int[100];
    private int count = 0;

    public void recordIncome(String category, int amount, Account account){
        int runDeposit = account.deposit(amount, category);  // deposit 실행 후 리턴값 저장

        if (runDeposit == 0){
            ledger[count] = category + ": " + "+" + amount + "원";

            categoryList[count] = category;
            amountList[count] = amount;

            count++;
        }  // 입금 금액이 0 이상이면 영수증 추가

        else if (runDeposit == -1){
            return;
        }  // 입금 금액이 0 아래면 그냥 return
    }

    public void recordExpense(String category, int amount, Account account){
        int runWithdraw = account.withdraw(amount, category);

        if (runWithdraw == 0){
            ledger[count] = category + ": " + "-" + amount + "원";

            categoryList[count] = category;
            amountList[count] = -amount;

            count++;
        }  // 출금 금액이 0 이상이면 영수증 추가

        else if (runWithdraw == -1){
            return;
        }  // 출금 금액이 0 아래면 종료
    }

    public void printLedger(){
        System.out.println("--------------[장부]--------------");

        for (int i = 0; i < count; i++){
            System.out.println(ledger[i]);
        }

        System.out.println("----------------------------------\n\n");
    }

    public int getTotalByCategory(String category){
        int sum = 0;

        for (int i = 0; i < count; i++){
            if (categoryList[i].equals(category)){
                sum += amountList[i];
            }
        }

        return sum;
    }

    public void printLedgerByCategory(String category){
        System.out.println("----------[" + category + " 장부]----------");

        for (int i = 0; i < count; i++){
            if (categoryList[i].equals(category)){
                System.out.println(ledger[i]);
            }
        }

        System.out.println("----------------------------------\n\n");
    }
}