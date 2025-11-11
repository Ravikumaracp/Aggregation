import java.util.ArrayList;
import java.util.List;

public class Aggregationex2 {
    public static void main(String[] args){
        Address add1=new Address("chikkaganni","Hasan");
        Address add2=new Address("gudevasahalli","Mandya");

//        List<Address> addressList=new ArrayList<>();
//        addressList.add(add1);
//        addressList.add(add2);

        Person p1=new Person("Shiva",add1);
        p1.printDetails();
        Person p2=new Person("Indra",add2);
        p2.printDetails();
    }
}
