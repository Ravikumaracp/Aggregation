import java.util.ArrayList;
import java.util.List;

public class Person {
    String name;
    Address address;

    Person(String name,Address address){
        this.name=name;
        this.address=address;
    }
    void printDetails(){
            System.out.println(this.name+" from"+" "+address.place+" place  "+address.city+" City");
    }
}
