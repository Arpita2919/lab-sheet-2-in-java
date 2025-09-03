public class MathOperation {
    public int add(int a, int b){
        if(a<0 || b<0){
            System.out.println("invalid inputs");
            return 0;
        }
        int sum=a+b;
        return sum;
    }
     public double add(double a, double b){  //method overloading same name method
         if(a<0 || b<0){
            System.out.println("invalid inputs");
            return 0;
        }    
        double sum=a+b;
        return sum;
    }
     public static void main(String[] args) {
     MathOperation a1 = new MathOperation();
     //int y = a1.add(5,7);
     System.out.println(a1.add(5,7));

    // MathOperation a2=new MathOperation();
     //double x = a1.add(5.6,7.8);
     System.out.println(a1.add(5.6,7.8));

    // MathOperation a3=new MathOperation();
     double r = a1.add(-5.6,7.8);
     System.out.println(r);

     double u=a1.add(5,9.8);
     System.out.println(u);

     int o=a1.add(-9,-8);
     System.out.println(o);

    }
}
