class rectangle{
    double length;
    double width;
    void setdimension (double l, double w) {
        length = l;
        width= w;
    }
    double calculateArea() {
        double area = length* width;
        return(area);
    }

    void displayDetails() {
    System.out.println("Length: " + length + ", Width: " + width);
    System.out.println("Area: " + calculateArea());
    }
}



public class constr {
    public static void main(String[] args) {
        rectangle r1= new rectangle();
        r1.setdimension(15, 20);

        rectangle r2= new rectangle();
        r2.setdimension(42,10);

        System.out.println("Rectangle 1");
        r1.displayDetails();
        System.out.println("Rectangle 2");
        r2.displayDetails();

    }
    
}