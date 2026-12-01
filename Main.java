import java.util.Scanner;
interface GPS {
   public void location();
}

interface FuelMonitor
{
    public void fuel();
}

class ElectricVehicle implements GPS , FuelMonitor
{
   String loc;
   int level;
   ElectricVehicle (String a)
   {
      this.loc=a;
   }
   ElectricVehicle (int b)
   {
      this.level=b;
   }
   public void location()
   {
      System.out.println("Location of the Vehicle:"+loc);
   }
   
   public void fuel()
   {
      System.out.println("Battery Level:"+level);
   }
}

class Main
{
   public static void main (String []args) {
   
      Scanner scan= new Scanner(System.in);
      
      System.out.println("Enter location:");
      String sc=scan.nextLine();
      
      System.out.println("Enter Battery Level:");
      int s=scan.nextInt();

      GPS l1=new ElectricVehicle(sc);
      FuelMonitor f1=new ElectricVehicle(s);
      l1.location();
      f1.fuel();
      scan.close();
      
   }
}