package sample;

/* 
KIC-DCSAI-242-F-044--Kawishka
KIC-DCSAI-242-F-019--Bushra
KIC-DCSAI-242-F-036--Sandani
KIC-DCSAI-242-F-021--Amasha
**/

public class RegisterDetails {
    private String userName;
    private String password;
    private String fullName;
    private String contact;
    private String email;
    private String DOB;
    
    public RegisterDetails(String UserName, String Password,String FullName,String Contact, String Email,String dob){
    userName=UserName;
    password=Password;
    fullName=FullName;
    contact=Contact;
    email=Email;
    DOB=dob;
    }
    
    public String getUserName(){
    return userName;
    }
    public String getPassword(){
    return password;
    }
    public String getFullName(){
    return fullName;
    }
    public String getContact(){
    return contact;
    }
    public String getEmail(){
    return email;
    }
    public String getDOB(){
    return DOB ;
    }
    
}
