public class dateOfBirth {
    int date,year;
    String month;
    public dateOfBirth(int date, String month, int year) {
        if(checkDate(date)){
            this.date=date;
        }else{
            System.out.println("Invalid date");
        }
        if(checkMonth(month)){
            this.month=month;
        }else {
            System.out.println("Invalid month");
        }
        if(checkYear(year)){
            this.year=year;
        }else  {
            System.out.println("Invalid year");
        }


    }
    public static boolean checkMonth(String month) {
        String[] monthArr={"January","February","March","April","May","June","July","August","September","October","November","December"};
        for(int i=0;i<monthArr.length;i++) {
            if(monthArr[i].equals(month)) {
                return true;
            }

        }
        return false;
    }
    public static boolean checkYear(int year) {
        if(year>=1905 && year<=2026) {
            return true;
        }
        return false;
    }
    public static boolean checkDate(int date) {
        if(date>0 && date<=31) {
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        dateOfBirth dob = new dateOfBirth(1,"February",2018);
        System.out.println(dob.date);
        System.out.println(dob.month);
    }
}
