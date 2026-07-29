import java.util.Scanner;

public  class mobileNumber{
    long mobnum;

    mobileNumber(long mobnum){
        this.mobnum=mobnum;
    }

    public boolean validnum(long num){
        if(((num/1000000000)!=9)  ){
            return false;
        }
        return true;

    }
    public static void  main(String args[]){
        mobileNumber m1=new mobileNumber(9345678987L);
        System.out.println(m1.validnum(9345678987L));
        System.out.println(m1.validnum(8345678987L));
        System.out.println(m1.validnum(7345678987L));
        System.out.println(m1.validnum(6345678987L));
    }
}
