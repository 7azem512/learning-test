package hazem.jdbc;

import java.sql.*;

public class utility {
    public static boolean addStudent(String name,String city, double mark){
        try {
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/schema1","root","root");

        String query ="insert into student (name , city , mark) "+"values (?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,name);
            ps.setString(2,city);
            ps.setDouble(3,mark);
            System.out.println("ps ="+ps);
            int r=ps.executeUpdate();
            con.close();
            ps.close();
            return r > 0;



    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

    }
    public static void showAllstudents(){
        try {
        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/schema1","root","root");
        Statement st=con.createStatement();
        String query ="select * from student";
        ResultSet rs = st.executeQuery(query);
        while (rs.next()){
            int id= rs.getInt("id");
           String name= rs.getString("name");
           String city= rs.getString("city");
           double mark= rs.getDouble("mark");

            System.out.println("id= "+id+"  name: "+name +"  city :  "+city+"   mark= " +mark);

        }
            con.close();
            rs.close();
            st.close();
    } catch (
    SQLException e) {
        throw new RuntimeException(e);
    }


    }

    public static boolean deleteStudent( int id){
        try {
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/schema1","root","root");

            String query ="delete from student where id =? ";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);

            System.out.println("ps ="+ps);
            int r=ps.executeUpdate();
            con.close();
            ps.close();
            if (r>0)
                return true;
            else return false;



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static boolean updateInfo(int id, int x, String value){
        try {
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/schema1","root","root");
            String query="";
            if (x==1)
                query ="update  student set name = ? where id = ? ";
           else
                query ="update  student set city = ? where id = ? ";

            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,value);
            ps.setInt   (2,id);

            System.out.println("ps ="+ps);
            int r=ps.executeUpdate();
            con.close();
            ps.close();
            if (r>0)
                return true;
            else return false;



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
//       try {
//        Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/schema1","root","root");
//        Statement st=con.createStatement();
//        String query ="select * from student";
//        ResultSet rs = st.executeQuery(query);
//        while (rs.next()){
//            int id= rs.getInt("id");
//            System.out.println("id="+id);
//            con.close();
//            rs.close();
//            st.close();
//        }
//
//    } catch (
//    SQLException e) {
//        throw new RuntimeException(e);
//    }
}
