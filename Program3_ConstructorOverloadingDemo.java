class Box {
   double width, height, depth;

   Box() {
      width=1.0;
      height=1.0;
      depth=1.0;   
   }

   Box(double side) {
      width=side;
      height=side;
      depth=side;
   }

   Box(double w, double h, double d) {
      width=w;
      height=h;
      depth=d;
   }
   
   double getVolume() {
      return(width*height*depth);
   }
}
public class Program3_ConstructorOverloadingDemo {
   public static void main(String[] args) {
       Box b1=new Box();
       System.out.println("Box with no parameter");
       System.out.println("Volume  " +b1.getVolume());
       
       Box b2=new Box(5);
       System.out.println("Box with one parameter (cube)");
       System.out.println("Volume of Cube  " +b2.getVolume());
       
       Box b3=new Box(4,5,3);
       System.out.println("Box with three parameter (cuboid)");
       System.out.println("Volume of Cuboid  " +b3.getVolume());
}
}