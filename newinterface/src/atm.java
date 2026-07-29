public class atm {
    int amount;

    atm(int amount){
        this.amount = amount;
    }
    public void checkAmount(int amount){
        if(this.amount>10000){
            System.out.println("It will not work");
        }else{
            System.out.println("Amount is less than 10000  and it is withdrawable amount");
        }

    }

    public static void main(String[] args) {
        atm obj = new atm(10001);
        obj.checkAmount(10001);

    }
}
