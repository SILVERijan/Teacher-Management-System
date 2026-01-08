
/**
 * Write a description of class Tutor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Tutor extends Teacher
{
    private double salary; //private instances
    private String specialization;
    private String academicQualifications;
    private int performanceIndex;
    private boolean isCertified;
    //below is a constructor
    public Tutor(int teacherID, String teacherName, String address, String workingType, String employmentStatus,int workingHours, double salary, String specialization, int performanceIndex,String academicQualifications){
        super(teacherID, teacherName, address, workingType, employmentStatus, workingHours); //calling teacher class using super
        this.salary=salary;
        this.specialization=specialization;
        this.academicQualifications=academicQualifications;
        this.performanceIndex=performanceIndex;
        this.isCertified=false;
    }
    public double getSalary(){ //getter method
        return salary;
    }
    public String getSpecialization(){ //getter method
        return specialization;
    }
    public String getAcademicQualifications(){ //getter method
        return academicQualifications;
    }
    public int getPerformanceIndex(){ //getter method
        return performanceIndex;
    }
    public boolean getIsCertified(){ //getter method
        return isCertified;
    }
    public void newSalary(double Salary, int newPerformanceIndex){ //setter method
        if(newPerformanceIndex>5 && getWorkingHours() >20){  
            this.performanceIndex=newPerformanceIndex;
            if(newPerformanceIndex>=5 && newPerformanceIndex<=7){   
                this.salary=salary + salary*0.05;
            }
            else if(newPerformanceIndex>=8 && newPerformanceIndex<=9){
                this.salary=salary + salary * 0.1;
            }
            else if(newPerformanceIndex==10){
                this.salary=salary + salary *0.2;
            }
            this.isCertified=true;
            System.out.println("youre salary and performance has been updated");
        }
            else{
                System.out.println("salary cannot be assigned on time");
            }
           
    }
    //below is a method which will remove the tutor (only if the tutor has not been certified yet)
    public void removeTutor(){
        if (!isCertified){
            this.salary=0;
            this.specialization="";
            this.academicQualifications="";
            this.performanceIndex=0;
            this.isCertified=false;
        }
        else{
            System.out.println("tutor cannot be dismissed or removed for the time being");
        }
    }
    public void Display(){
        super.Display();
        if (!isCertified) {
            System.out.println("salary:"+ salary);
        }
        else{
            System.out.println("Salary " +getSalary());
            System.out.println("Specialization " +getSpecialization());
            System.out.println("Academic Qualifications " +getAcademicQualifications());
            System.out.println("Performance Index " +getPerformanceIndex());
            System.out.println("Is Certified " +getIsCertified());
            
        }
    }
}
