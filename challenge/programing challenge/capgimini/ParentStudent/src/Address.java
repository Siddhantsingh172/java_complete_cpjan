public class Address {
    String doorNo, street, area,town,district,state,country ;
    int pincode;

    public Address(String doorNo,String street,String area,String town,String district,String state,String country,int pincode) {
        this.doorNo = doorNo;
        this.street = street;
        this.area = area;
        this.town = town;
        this.district = district;
        this.state =state ;
        this.country =country ;
        this.pincode = pincode;

    }
    public void displayAddress() {
        System.out.println("Door No: "+doorNo);
        System.out.println("Street: "+street);
        System.out.println("Area: "+area);
        System.out.println("Town: "+town);
        System.out.println("District: "+district);
        System.out.println("State: "+state);
        System.out.println("Country: "+country);
        System.out.println("Pincode: "+pincode);
    }
}
