public class student {
    String name = "Raj";
    int rollno = 101;
   String college="ABC college of engineering"
    public void display()
    {
        String college = "ABC Engineering College";
        System.out.println("Name : " + name);
        System.out.println("Rollno : " + rollno);
        System.out.println("College : " + college);
    }

    public static void main(String[] args)
    {
        student student = new student();
        student.display();
    }
}


