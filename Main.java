public class Main{
    public static void main(String[] args){
        Account account = new Account("123-123456", 50000);
        Manager manager = new Manager();

        manager.recordIncome("음식", 5, account);
        manager.recordIncome("운동", 10, account);
        manager.recordExpense("운동", 50, account);

        manager.printLedger();

        int foodTotal = manager.getTotalByCategory("음식");
        System.out.println("음식 총합: " + foodTotal + "원");

        System.out.println("운동 총합: " + manager.getTotalByCategory("운동") + "원");

        manager.printLedgerByCategory("운동");
    }
}