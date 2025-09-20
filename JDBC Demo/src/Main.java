import java.sql.*;
import java.util.Scanner;

public class Main {

    private static final String url = "jdbc:mysql://localhost:3306/mydb";

    private static final String username = "root" ;

    private static final String password = "SP25@hit";


    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection connection = DriverManager.getConnection(url, username, password );
//            String query = "INSERT INTO students(name,age,marks) VALUES(?,?,?)";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            Scanner scanner = new Scanner(System.in);
//            while(true){
//                System.out.print("Enter name: ");
//                String name = scanner.next();
//                System.out.print("Enter age: ");
//                int age = scanner.nextInt();
//                System.out.print("Enter marks: ");
//                double marks = scanner.nextDouble();
//                System.out.print("Enter more data(Y/N): ");
//                String choice = scanner.next();
//                preparedStatement.setString(1,name);
//                preparedStatement.setInt(2,age);
//                preparedStatement.setDouble(3,marks);
//                preparedStatement.addBatch();
//                if(choice.toUpperCase().equals("N")){
//                    break;
//                }
//            }
//            int[] arr = preparedStatement.executeBatch();
//
//            for(int i=0; i<arr.length; i++){
//                if(arr[i] == 0){
//                    System.out.println("Query: "+i+ " not executed Successfully!");
//                }
//            }

            // step 1 - for reteriving data
             Statement statement = connection.createStatement();
            String query = "select * from students";
            ResultSet resultset = statement.executeQuery(query);
           // PreparedStatement preparedStatement = connection.prepareStatement(query);
            while(resultset.next()){
                int id = resultset.getInt("id");
                String name = resultset.getString("name");
                int age = resultset.getInt("age");
                double marks = resultset.getDouble("marks");
                System.out.println("ID: "+id);
                System.out.println("NAME: "+name);
                System.out.println("AGE: "+age);
                System.out.println("MARKS: "+marks);
            }
    //step 1 second method using PreparedStatement
//            String query = "INSERT INTO student(name,age, marks) VALUES(?,?,?)";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            preparedStatement.setString(1,"Ankita");
//            preparedStatement.setInt(2, 25);
//            preparedStatement.setDouble(3, 84.7);
//            int rowsAffected = preparedStatement.executeUpdate();
//            if(rowsAffected>0) {
//                System.out.println("Data Inserted Successfully!");
//            }else{
//                System.out.println("Data Not Inserted");
//            }


            //step 2 for Insert data in db

//            String query = String.format("INSERT INTO student(name, age, marks) VALUES('%s', %o, %f)","Rahul",23, 74.5);
//            int rowsAffected = statement.executeUpdate(query);
//            if(rowsAffected>0) {
//                System.out.println("Data Inserted Successfully!");
//            }else{
//                System.out.println("Data Not Inserted");
//            }

         //   Step 2 second method
//            String query = "SELECT marks FROM students WHERE id = ?";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            preparedStatement.setInt(1,2);
//            ResultSet resultSet = preparedStatement.executeQuery();
//            if(resultSet.next()){
//                double marks = resultSet.getDouble("marks");
//                System.out.println("Marks:"+ marks);
//            }else{
//                System.out.println("Marks not found!");
//            }

           // step-3 for update data into db
//            String query = String.format("UPDATE student SET marks = %f WHERE id = %d", 89.5,2);
//            int rowsAffected = statement.executeUpdate(query);
//            if(rowsAffected>0) {
//                System.out.println("Data Updated Successfully!");
//            }else{
//                System.out.println("Data Not Updated");
//            }

            //step 3 second method to update data
//            String query = "UPDATE students SET marks = ? WHERE id = ?";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            preparedStatement.setDouble(1,87.5);
//            preparedStatement.setInt(2,3);
//            int rowsAffected = preparedStatement.executeUpdate();
//            if(rowsAffected>0) {
//               System.out.println("Data Updated Successfully!");
//             }else{
//              System.out.println("Data Not Updated");
//            }



//        }catch(SQLException e){
//            System.out.println(e.getMessage());
//        }

       // step-4 for delete data from db
//        String query = "DELETE FROM student WHERE ID = 1";
//        int rowsAffected = statement.executeUpdate(query);
//        if(rowsAffected>0) {
//            System.out.println("Data Deleted Successfully!");
//        }else{
//            System.out.println("Data Not Deleted");
//        }

            //step 4 second method for delete

//            String query = "DELETE FROM students WHERE id =?";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//          //  preparedStatement.setDouble(1,87.5);
//            preparedStatement.setInt(1,3);
//            int rowsAffected = preparedStatement.executeUpdate();
//            if(rowsAffected>0) {
//                System.out.println("Data Deleted Successfully!");
//            }else{
//                System.out.println("Data Not Deleted");
//            }
        }catch(SQLException e){
        System.out.println(e.getMessage());

        }

    }
}
