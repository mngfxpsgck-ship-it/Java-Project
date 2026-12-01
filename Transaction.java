public class Transaction{
    private String type;
    private String category;
    private int amount;
    private int createdAt;

    public Transaction(String category, int amount, String type){
        this.category = category;
        this.amount = amount;
        this.type = type;
    }

    public String getCategory(){
        return category;
    }

    public int getAmount(){
        return amount;
    }

    public String getSummary(){
        if (type.equals("입금")){
            return category + ": +" + amount + "원";
        }
        else{
            return category + ": " + amount + "원";
        }
    }
}
