// Employee salary calculation

package College;

 class Empl {
    int id;
    String name;
    String position;
    double salary;
    String companyname;
    void display(){
        System.out.println("ID :"+id);
        System.out.println("Name :"+name);
        System.out.println("Position :"+position);
        System.out.println("Salary :"+salary);
        System.out.println("Campany Name: "+companyname);
    }
    
}
public class view {
    public static void main(String[] args) {
        
        Empl s1= new Empl();
        s1.id=102;
        s1.name="Harry";
        s1.position="Software developer";
        s1.salary=50000;
        s1.companyname="TCS";
    
        Empl s2= new Empl();
        s2.id=108;
        s2.name="Tony";
        s2.position="Web developer";
        s2.salary=60000;
        s2.companyname="TCS";
     
        Empl s3= new Empl();
        s3.id=109;
        s3.name="alice";
        s3.salary=80000;
        s3.position="sale manager";
        s3.companyname="Hcl";

        s1.display();
        s2.display();
        s3.display();
        //System.out.println(s1);

    }


    
}