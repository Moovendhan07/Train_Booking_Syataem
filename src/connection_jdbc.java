import java.util.*;
import java.sql.*;

public class connection_jdbc {

    public static void show(){
        System.out.println();
        System.out.println();
        System.out.println("press No : 1 -> to view all the train details");
        System.out.println("press No : 2 -> check the available train and tickets");
        System.out.println("press No : 3 -> book the ticket");
        System.out.println("press No : 4 -> show ticket");
        System.out.println("press No : 5 -> cancel ticket");
        System.out.println("press No : 6 -> exit");
        System.out.println();
        System.out.println("Press any above number : ");
    }



    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/train_booking_system";
        String username = "root";
        String password = "Moova2425@";
        Connection con = DriverManager.getConnection(url , username , password);
        Statement st = con.createStatement();
        String query = "";
        System.out.println("welcome to booking ticket");
        show();
        int arr[] = {12675,500 ,16057, 500,22625, 500,12639, 500,12296, 500,18189, 500,22160, 500,22637, 500,16551, 500,16053, 500,12679, 500,12695, 500 , 12607, 500,16054, 500};
        int n = sc.nextInt();
        int y = 0;
        String time = "";
        while(true) {
            if (n == 1) {
                query = "select * from train_details";
                ResultSet rs = st.executeQuery(query);
                while (rs.next()) {
                    System.out.println("no : " + rs.getInt(1) + " name : " + rs.getString(2) + " start : " + rs.getString(3) + " reach : " + rs.getString(4) + " cost : " + rs.getInt(5) + " day : " + rs.getString(6) + " type : " + rs.getString(7) + " duration : " + rs.getString(8));
                }
                show();

                System.out.println("Enter the time : HH:MM:SS : ");
                time = sc.next();
                n = sc.nextInt();
            }
            if (n == 2) {
                query = "select * from train_details where train_start_time >= '"+time+"'";
                ResultSet rs = st.executeQuery(query);
                while (rs.next()) {
                    System.out.println("no : " + rs.getInt(1) + "\t name : " + rs.getString(2) + "\t start : " + rs.getString(3) + "\t reach : " + rs.getString(4) + "\t cost : " + rs.getInt(5) + "\t day : " + rs.getString(6) + "\t type : " + rs.getString(7) + "\t duration : " + rs.getString(8));
                }
                System.out.println("Select any train and enter train number :");
                int num = sc.nextInt();
                int flog = 0;
                for (int a : arr) {
                    if (a == num) {
                        flog = 1;
                    }
                }
                if (flog == 1) {
                    query = "select * from train_tickets where train_no = " + "" + num;
                    ResultSet re = st.executeQuery(query);
                    while (re.next()) {
                        System.out.println("no : " + re.getInt(1) + " available tickets : " + re.getInt(2));
                    }
                    show();
                    n = sc.nextInt();
                } else {
                    System.out.println("there is no train available");
                    show();
                    n = sc.nextInt();
                }
            }
            if (n == 3) {
                System.out.println("Enter User Details : ");
                
                
                System.out.println("Enter User Name : ");
                String u_name = sc.next();
                sc.nextLine();
                
                
                System.out.println("Enter Aadhar Last 4 Digits : ");
                int Aathar_num = sc.nextInt();
                
                
                System.out.println("Enter Phone Number : ");
                long p_num = sc.nextLong();
                
                
                query = "insert into user_details values( '" +u_name+ "' , "+Aathar_num+" , "+p_num+" )";
                
                st.executeUpdate(query);
                
                
                System.out.println("successfully updated user details");
                System.out.println();
                
                
                System.out.println("Enter tain number");
                int num = sc.nextInt();


                int flog = 0;
                for (int a : arr) {
                    if(a == num) {
                        flog = 1;
                    }
                }

                if(flog == 1){

                    query = "select available_tickets from train_tickets where train_no = "+num;
                    ResultSet rs = st.executeQuery(query);
                    rs.next();
                    int rem = rs.getInt(1);
                    System.out.println(rem);
                    System.out.println("Enter number of tickets to Booking");
                    int t_num = sc.nextInt();


                    if(t_num < rem){
                        query = "update train_tickets set available_tickets = available_tickets - "+t_num+ " where train_no = "+num+"";
                        st.executeUpdate(query);

                            query = "insert into user_details_t_booked values("+num+" , '"+u_name+"' , "+Aathar_num+" , "+p_num+" , "+t_num+" )";
                        st.executeUpdate(query);

                        System.out.println("Train "+ t_num +" tickrt booked successfully");
                        show();
                        n = sc.nextInt();
                    }else{
                        System.out.println("There is no train tickets are available sorry!!!");
                    }

                }else{
                    System.out.println("There is no train available");
                }
            }
            if(n == 4) {
                System.out.println("Enter your Aathar last 4 digits");
                int Aathar_num = sc.nextInt();


                query = "select * from user_details_t_booked where aathar_name = "+Aathar_num+"";
                ResultSet re = st.executeQuery(query);
                while (re.next()) {
                    System.out.println("train_no : " + re.getInt(1) + " user_name : " + re.getString(2) + " Aathar_num : " + re.getInt(3) + " p_num : " + re.getLong(4) + " num_of_ticket : " + re.getInt(5));
                }
                show();
                n = sc.nextInt();
            }
            if(n == 5){
                System.out.println("Enter Aathar number to Cancel ticket");
                int Aathar_num = sc.nextInt();
                query = "delete from user_details_t_booked where aathar_name = "+Aathar_num+"";
                st.executeUpdate(query);
                System.out.println("Successfully Cancel the ticket ");
                show();
                n = sc.nextInt();
            }
            if(n == 6){
                break;
            }
        }

//        while(rs.next()){
//            System.out.println("no : "+ rs.getInt(1) +" name : " + rs.getString(2) +" start : "+ rs.getString(3) + " reach : " + rs.getString(4) + " cost : "+rs.getInt(5) +" day : "+rs.getString(6)+" type : "+rs.getString(7) +" duration : "+ rs.getString(8));
//        }
        con.close();
    }
}
