package BytexlProjects;
import java.util.Scanner;
abstract class Ride 
{
    private String name;
    private String vname;
    private double distance;
    abstract double calculateFare();
    String getname()
    {
       return name;  
    }
    String getvname()
    {
        return vname;
    }
    double getdistance()
    {
        return distance;
    }
    public Ride(String name,String vname,double distance)
    {
        this.name = name;
        this.vname = vname;
        this.distance = distance;
    }
}
class Bike extends Ride 
{
  public Bike(String name,String vname,double distance)
  {
     super(name,vname,distance);
  }
  double calculateFare()
  {
    return getdistance()*10;
  }  
}
class Car extends Ride 
{
    double calculateFare()
    {
        return getdistance()*20;
    }
    public Car(String name,String vname,double distance)
    {
        super(name,vname,distance);
    }
}
class MyException extends Exception
{
    public String toString()
    {
        return "KMS can not be negitive...";
    }
}
class RideSharing 
{
    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);
         Ride r = null;
         //Bike b = new Bike("Sai","Honda",15.0);
        //Car c = new Car("Sai","RR",23.0);
      try
      {
         String BikeType = sc.nextLine().trim().toLowerCase();
         double kms = sc.nextDouble();
         if(kms <= 0)
         {
            throw new MyException();
         }
         switch (BikeType) 
         {
            case "bike": 
               r = new Bike("Sai","Honda",kms);
                break;
            case "car":
                r = new Car("Sai","RR",kms);
                break;         
            default:
                System.out.println("Invaild Expression");
                break;
         }
         System.out.println("Driver name: "+r.getname());
         System.out.println("Vechile number: "+r.getvname());
         System.out.println("Distance(kms): "+r.getdistance());
         System.out.println("Amount: "+r.calculateFare()+"/-");
         sc.close();
      }
      catch(MyException e)
      {
          System.out.println("Error: "+e);
      }
    }
    
}