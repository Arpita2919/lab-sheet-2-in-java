
public class Rectangle {
    int length;
    int breadth;

    public Rectangle() {   //Default constructor
        this.length = 1;
        this.breadth = 1;
    }

    public Rectangle(int length, int breadth) {  //parameterized constructor
        if (length <= 0 || breadth <= 0) {
            System.out.println("Invalid, Length and Breadth must be greater than 0");
            
        } else {
            this.length = length;
            this.breadth = breadth;
        }
    }

    public void calculateArea() {   //method
        int area = length * breadth;
        System.out.println("Area = " + area);
    }
    public static void main(String[] args) {   //main function
        Rectangle r1 = new Rectangle(); 
        r1.calculateArea();   
        
        Rectangle r2 = new Rectangle(5, 3); 
        r2.calculateArea();                  

        Rectangle r3 = new Rectangle(-2, 4); 
        r3.calculateArea(); 
    
      
    }
}



