abstract class Employee{
    String name;
    int id;

    Employee(String name,int id){
        this.name=name;
        this.id=id;
    }

    abstract double calculateSalary();

    void display(){
        System.out.println("Name:"+name);
        System.out.println("ID:"+id);
    }



}
class FulltimeEmployee extends Employee{
       double monthlySalary;

       FulltimeEmployee(String name,int id,double monthlySalary){
            super(name,id);
            this.monthlySalary=monthlySalary;
       }
       //overriding abstract method
       double calculateSalary(){
            return monthlySalary;

       }
}

class ParttimeEmployee extends Employee{
    double hoursworked;
    double hourlyrate;

    ParttimeEmployee(String name,int id, double hoursworked,double hourlyrate){
        super(name,id);
        this. hoursworked= hoursworked;
        this.hourlyrate=hourlyrate;
    }
        //override abstract
      double calculateSalary(){
        return hoursworked*hourlyrate;
      }
}


public class SALARYCALCULATOR {
   public static void main(String[] args) {
    Employee e1=new FulltimeEmployee("Shweta",1,50000);
    System.out.println("Fulltime Employee Details");
    e1.display();
    System.out.println("Salary:"+e1.calculateSalary());
     System.out.println("   ");

     Employee e2=new ParttimeEmployee("Rahul",2, 20, 500);
     System.out.println("Parttime Employee Details");
     e2.display();
     System.out.println("Salary:"+e2.calculateSalary());
    


   } 
}
