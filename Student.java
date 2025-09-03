public class Student {
    String name;
    double marks; 

    public Student(String name,double marks){
        if(marks<0 || marks>100){
           System.out.println("Invalid Marks ");
        }
        this.name=name;
        this.marks=marks;    
    }

    public void DisplayInfo(){
        System.out.println("Name: "+name +","+ "Marks: "+marks);
    }
    public static void main(String[] args) {
        Student obj=new Student("Amit", 85);
        obj.DisplayInfo();
    }

}

