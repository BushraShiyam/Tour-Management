
package sample;
/* 
KIC-DCSAI-242-F-044--Kawishka
KIC-DCSAI-242-F-019--Bushra
KIC-DCSAI-242-F-036--Sandani
KIC-DCSAI-242-F-021--Amasha
**/

public class User {
    private String userName;
    private String password;
   
    
    
    public User(String username,String Password){
        userName=username;
        password=Password;
        
    }
    
    public String getUserName(){
        return userName;
    }
    public String getPassword(){
        return password;
    }
  
            
}
