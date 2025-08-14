package hazem.jdbc;

import java.sql.*;
import java.util.Scanner;

public class JDBC {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        while (true){
            System.out.println("Select option to execute ");
            System.out.println("1. add new student ");
            System.out.println("2. show all students ");
            System.out.println("3. delete student by id ");
            System.out.println("4. update student info ");
            System.out.println("5. exit  ");
            char ch=input.next().charAt(0);
            switch (ch){
                case  '1':
                    System.out.println("enter name ");
                    String name =input.nextLine();
                    System.out.println("enter city ");
                    String city =input.nextLine();
                    System.out.println("enter mark ");
                    double mark =input.nextDouble();

                    boolean t=utility.addStudent(name,city,mark);
                    if (t){
                        System.out.println("add successfully");
                    }
                    else
                        System.out.println("error");
                    break;
                case  '2':
                    utility.showAllstudents();
                    break;
                case  '3':
                    System.out.println("insert id");
                    int id =input.nextInt();
                    boolean t2=utility.deleteStudent(id);
                    if (t2){
                        System.out.println("deleted successfully");
                    }
                    else
                        System.out.println("error");

                    break;
                case  '4':
                    System.out.println("insert id");
                    int id2 =input.nextInt();
                    System.out.println("1--> name  , 2--> city");
                    int x=input.nextInt();
                    if (x==1||x==2){
                        System.out.println("new value =");
                        String value=input.nextLine();
                        boolean t3=utility.updateInfo(id2,x,value);
                        if (t3){
                            System.out.println("updated successfully");
                        }
                        else
                            System.out.println("error");
                    }
                    else {
                        System.out.println("wrong choice ");
                    }
                    break;
                case  '5':System.exit(0);
                default: System.out.println("try again");
            }


        }
    }
}
