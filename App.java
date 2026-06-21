package maven.Spring_Jdbc;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class App {
    public static void main(String[] args) 
    {

        System.out.println("Hello World!");

        ApplicationContext context =
                new AnnotationConfigApplicationContext(configJdbc.class);

       // JdbcTemplate template = context.getBean(JdbcTemplate.class);
        

   /* 	int id=6;
    	String name="komal";
    	String village ="bisaru";
    	int pincode=100022;
    	String state="DH";

      String  query="insert into address1 values(?,?,?,?,?)";
      
       int count= template.update(query,id,name,village,pincode,state); 
        

       if(count>0)
       {
    	   System.out.println("Insert data succsseful");
       }
       else
       {
    	   System.out.println(" data is not insert succsseful");  
       }  
       
       
       // --------Updation code here start---------
       
       System.out.println(template);
       int id=1;
        int pincode=111111;
        
        String query="update address1 set pincode=? where id=?";
       
        
    
        int count= template.update(query,id,pincode); 
        		
        if(count>0)
        {
     	   System.out.println("update data succsseful");
        }
        else
        {
     	   System.out.println(" data is not update succsseful");  
        } 
        
        //---------DEletion code start-------
        
 String query = "delete from address1 where id=?";
        
        int id=6;
        int count= template.update(query,id); 
        		
        if(count>0)
        {
     	   System.out.println("Delet data succsseful");
        }
        else
        {
     	   System.out.println(" data is not Delet succsseful");  
        } 
        
        
        //------------Selection Operation ---------
        
        JdbcTemplate jt = context.getBean(JdbcTemplate.class);

        String sql = "select * from address1 ";

        List<Student> list =jt.query(sql, new StudentRowMap());

        for(Student s : list) {
            System.out.println(s);
        }
        */
        
        //------------Selection Operation second methods---------
        
        
        JdbcTemplate jt = context.getBean(JdbcTemplate.class);


        int id = 2;

        String sql = "select * from address1 where id=?";

        try {

            Student std = jt.queryForObject(sql, new StudentRowMap(),id);

            System.out.println("Record Found");
            System.out.println("");
            System.out.println(std); 
            System.out.println(" ");
            System.out.println("Student Id = "+std.getId());
            System.out.println("Student Name = "+std.getName());
            System.out.println("Student Village = "+std.getVillage());
            System.out.println("Student Area Pincode = "+std.getPincode());
            System.out.println("Student State = "+std.getState());

        } catch (Exception e) {

            System.out.println("Record Not Found");
            System.out.println(e.getMessage());
        }
        
        
    }
}