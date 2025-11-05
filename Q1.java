class Student {
    String name;
    int rollNo;
    
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class BCAstudent extends Student {
    int sem;
    
    BCAstudent(String name, int rollNo, int sem) {
        super(name, rollNo);
        this.sem = sem;
    }


public class Q1{
    public static void main(String[] args) {
        String sanskarsingh = "    BCA Students Details    ";
        System.out.println(sanskarsingh);
        
        BCAstudent[] s = new BCAstudent[3];
        s[0] = new BCAstudent("sanskar", 1, 5);
        s[1] = new BCAstudent("manu", 2, 5);
        s[2] = new BCAstudent("aditya", 3, 5);
        
        for(int i = 0; i < s.length; i++) {
            System.out.println(s[i].name + " " + s[i].rollNo + " " + s[i].sem);
        }
        
        try {
            s[10].sem = 4;
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e);
        }
        
        try {
            int num = Integer.parseInt("not valid");  
        } catch(NumberFormatException e) {
            System.out.println("Error: " + e);
        }
    }
}
