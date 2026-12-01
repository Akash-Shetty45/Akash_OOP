class student {
   String name;
   String USN;
   void data ( String a, String b) {
      name=a;
      USN=b;
   }
   
   void display() {
      System.out.println("NAME :" +name);
      System.out.println("USN :" +USN);
   }
}
class program4_student {
   public static void main (String[] args) {
      student s1= new student();
      s1.data("AKASH" , "1WA2");
      student s2= new student();
      s2.data ("ADI" , "1SHS");
      s1.display();
      s2.display();
   }
}