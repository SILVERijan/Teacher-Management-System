
/**
 * Write a description of class Teacher here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Teacher
{
    //below declaring instances variables
    private int teacherID;
    private String teacherName;
    private String address;
    private String workingType;
    private String employmentStatus;
    private int workingHours=0;
    //below using constructor to acces instance variables
    public Teacher(int teacherID, String teacherName, String address, String workingType, String employmentStatus,int workingHours){
        this.teacherID=teacherID;
        this.teacherName=teacherName;
        this.address=address;
        this.workingType=workingType;
        this.employmentStatus=employmentStatus;
        this.workingHours=workingHours;
    }
    public int getTeacherID(){  //getter method
        return teacherID;
    }
    public String getTeacherName(){  //getter method
        return teacherName;
    }
    public String getAddress(){   //getter method
        return address;
    }
    public String getWorkingType(){    // getter method
        return workingType;
    }
    public String getEmploymentStatus(){  //getter method
        return employmentStatus;
    }
    public int getWorkingHours(){  //getter method
        return workingHours;   
    }
    public void setWorkingHours(int newWorkingHours){  //setter method
        this.workingHours=newWorkingHours;
    }
    // displaying the values of teacher
    public void Display(){
        System.out.println("teacherID " + this.getTeacherID());
        System.out.println("teacherName " + this.getTeacherName());
        System.out.println("address " + this.getAddress());
        System.out.println("workingType " + this.getWorkingType());
        System.out.println("employmentStatus " + this.employmentStatus);
        if(workingHours==0){
           System.out.println("working hour is not assigned");
        }
        else
        {
            System.out.println("working hour is assigned properly" + workingHours);
        }
        
    }
    
    
}
