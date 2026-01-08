
/**
 * Write a description of class Lecturer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Lecturer extends Teacher
{
  private String Department; //private instance variables
  private int YearsOfExperience;
  private int gradedScore=0;
  private boolean hasGraded;
  //using constructor to acces instance variables 
  public Lecturer(int teacherID, String teacherName, String address, String workingType, String employmentStatus,int workingHours, String Department, int YearsOfExperience){
      super(teacherID, teacherName, address, workingType, employmentStatus,workingHours); //using super to access the data from parent class
      this.Department=Department;
      this.YearsOfExperience=YearsOfExperience;
      this.gradedScore=0;
      this.hasGraded=false;
  }
  public String getDepartment(){ //getter method
      return Department;
  }
  public int getYearsOfExperience(){ //getter method
      return YearsOfExperience;
  }
  public int getGradedScore(){ //getter method
      return gradedScore;
  }
  public boolean getHasGraded(){ //getter method
      return hasGraded;
  }
  public void setGradedScore(int newGradedScore){ //setter method
      this.gradedScore=newGradedScore;
  }
  //below method is used to assign grade
  public void gradeAssigments(int gradedScore, String Department, int YearsOfExperience){
      if(YearsOfExperience >= 5 && Department.equalsIgnoreCase(this.Department)){
          if (gradedScore>=70){
              this.gradedScore=70;
              System.out.println("you're grade is A");
          }
          else if(gradedScore>=60){
              this.gradedScore = 60;
              System.out.println("you're grade is B");
          }
          else if(gradedScore>=50){
              this.gradedScore = 50;
              System.out.println("you're grade is C");
          }
          else if(gradedScore>=40){
              this.gradedScore = 40;
              System.out.println("you're grade is D");
          }
          else{
              this.gradedScore = 0;
              System.out.println("you're grade is E");
          }
          this.hasGraded=true;
      }else{
          System.out.println("Assignment cannot be graded for now");
      }
  }
  public void display(){ //output
      super.Display();
      System.out.println("Department" + getDepartment());
      System.out.println("Years of Experience" +getYearsOfExperience());
      if(gradedScore==0){
          System.out.println("graded score has not been assigned yet ");
      }
      else{
          System.out.println("graded score has been assigned " + getGradedScore());
      }
      if(hasGraded==true){
          System.out.println("you're assignment has been graded " + getHasGraded());
      }
      else{
          System.out.println("you're assignment has not been graded ");
      }
  }
}
