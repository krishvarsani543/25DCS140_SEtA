package club.model;
public class Basicmembership extends Membership{
    public Basicmembership(String name, int months){
        super(name, months);
    }
    public Basicmembership(String name){
        super(name);
    } 
    public String type(){
        return "BASIC";
    }
    protected double monthlyFee(){
        return 1000;
    }
}
