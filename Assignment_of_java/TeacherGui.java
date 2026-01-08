import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.text.DecimalFormat;
import javax.swing.ImageIcon;
import java.awt.Color;

// Main class for the Teacher GUI
public class TeacherGui {
    public static void main(String[] args) {
        // Create the main JFrame
        JFrame home = new JFrame("Main");
        home.setVisible(true);// Make the frame visible
        home.setSize(1600, 900); // Set size
        home.setLayout(null);// Set layout to null
        home.setBackground(Color.black); // Set background color
        ImageIcon image = new ImageIcon("fcb.png");
        home.setIconImage(image.getImage());
        home.getContentPane().setBackground(new Color(54, 46, 53));// Set content pane background color
        
        
        // Create and customize "WELCOME" button
        JButton lt = new JButton("WELCOME!!!!!");
        lt.setBounds(275, 200, 600, 100);// Set position and size
        lt.setFont(new Font("Arial", Font.BOLD, 120)); // Set font and size
        lt.setSize(1000,500);// Set button size
        lt.setBackground(new Color(206, 32, 41));// Set background color
        home.add(lt);// Add button to the main JFrame
        
        // Add action listener to "WELCOME" button
        lt.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent ae) {
                home.setVisible(false);// Hide the main frame
                LecturerGui.lect();// Open the lecturer GUI
            }
        }
        );

        
    }
}
// Class for the Lecturer GUI
class LecturerGui
{
    // Static list to store teachers
    public static ArrayList<Teacher> teacherList = new ArrayList<>();
    public static void lect() //teacher's new frame 
    {
        JFrame lecturer = new JFrame("Lecturer GUI");
        lecturer.setVisible(true);// Make the frame visible
        lecturer.setSize(400,600);// Set size
        lecturer.setLayout(null);// Set layout to null
        lecturer.setResizable(false);// Make frame not resizable
        lecturer.getContentPane().setBackground(new Color(206, 32, 41));
        
        // Create and customize labels and text fields for input
        JLabel ll1 = new JLabel("Adding Lecturer");
        
        ll1.setBounds(130,20,150,30);
        lecturer.add(ll1);
        
        JLabel ll2 = new JLabel("Teacher ID");
        
        ll2.setBounds(20,60,150,30);
        lecturer.add(ll2);
        
        JTextField lt1 = new JTextField("");
        lt1.setBackground(new Color(54, 46, 53));
        lt1.setForeground(Color.white);
        
        lt1.setBounds(180,60,150,30);
        lecturer.add(lt1);
        
        JLabel ll3 = new JLabel("Teacher Name");
        
        ll3.setBounds(20,100,150,30);
        lecturer.add(ll3);
        
        JTextField lt2 = new JTextField("");
        lt2.setBackground(new Color(54, 46, 53));
        lt2.setForeground(Color.white);
        
        
        lt2.setBounds(180,100,150,30);
        lecturer.add(lt2);
        
        JLabel ll4 = new JLabel("Address");
        
        ll4.setBounds(20,140,150,30);
        lecturer.add(ll4);
        
        JTextField lt3 = new JTextField("");
        lt3.setBackground(new Color(54, 46, 53));
        lt3.setForeground(Color.white);
        
        lt3.setBounds(180,140,150,30);
        lecturer.add(lt3);
        
        JLabel ll5 = new JLabel("Working Type");
        
        ll5.setBounds(20,180,150,30);
        lecturer.add(ll5);
        
        JTextField lt4 = new JTextField("");
        lt4.setBackground(new Color(54, 46, 53));
        lt4.setForeground(Color.white);
        
        
        lt4.setBounds(180,180,150,30);
        lecturer.add(lt4);
        
        JLabel ll6 = new JLabel("Employment Status");
        
        ll6.setBounds(20,220,150,30);
        lecturer.add(ll6);
        
        JTextField lt5 = new JTextField("");
        lt5.setBackground(new Color(54, 46, 53));
        lt5.setForeground(Color.white);
        
        
        lt5.setBounds(180,220,150,30);
        lecturer.add(lt5);
        
        JLabel ll7 = new JLabel("Graded Score");
        
        ll7.setBounds(20,260,150,30);
        lecturer.add(ll7);
        
        JTextField lt6 = new JTextField("");
        lt6.setBackground(new Color(54, 46, 53));
        lt6.setForeground(Color.white);
        
        
        lt6.setBounds(180,260,150,30);
        lecturer.add(lt6);
        
        JLabel ll8 = new JLabel("Years of Experience");
        
        ll8.setBounds(20,300,150,30);
        lecturer.add(ll8);
        
        JTextField lt7 = new JTextField("");
        lt7.setBackground(new Color(54, 46, 53));
        lt7.setForeground(Color.white);
        
        
        lt7.setBounds(180,300,150,30);
        lecturer.add(lt7);
        
        JLabel ll9 = new JLabel("Department");
        
        ll9.setBounds(20,340,150,30);
        lecturer.add(ll9);
        
        JTextField lt8 = new JTextField("");
        lt8.setBackground(new Color(54, 46, 53));
        lt8.setForeground(Color.white);
        
        
        lt8.setBounds(180,340,150,30);
        lecturer.add(lt8);
        
        JLabel ll10 = new JLabel("Working Hours");
        
        ll10.setBounds(20, 380, 150, 30);
        lecturer.add(ll10);
        
        JTextField lt9 = new JTextField("");
        lt9.setBackground(new Color(54, 46, 53));
        lt9.setForeground(Color.white);
        
        
        lt9.setBounds (180, 380, 150, 30);
        lecturer.add(lt9);
        
        // Create and customize "Add Lecturer" button
        JButton lbut1 = new JButton("Add Lecturer");
        lbut1.setBackground(new Color(54, 46, 53));
        lbut1.setForeground(Color.white);
        
        lbut1.setBounds(20,420,120,30);
        lecturer.add(lbut1);
        // Add action listener to "Add Lecturer" button
    
        lbut1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                // Input validation and adding lecturer functionality
                if (lt1.getText().isEmpty() || lt2.getText().isEmpty() || lt3.getText().isEmpty() || lt4.getText().isEmpty() || lt5.getText().isEmpty() || lt6.getText().isEmpty() 
                || lt7.getText().isEmpty() || lt8.getText().isEmpty() || lt9.getText().isEmpty())
                {
                    JOptionPane.showMessageDialog(lecturer , "Please Fill all Fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try{
                    int tid = Integer.parseInt(lt1.getText());
                    for (Teacher teacher : teacherList){
                        if (teacher.getTeacherID() == tid){
                            JOptionPane.showMessageDialog(lecturer, "Teacher ID already exists. Please use a different ID.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
                catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(lecturer, "Please enter a valid ID in integer", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int yearsOfExperience = Integer.parseInt(lt6.getText());
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturer , "Please enter a valid integer value for Graded Score.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    int yearsOfExperience = Integer.parseInt(lt7.getText());
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturer , "Please enter a valid integer value for Years of Experience.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    int workingHours = Integer.parseInt(lt9.getText());
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturer , "Please enter a valid integer value for Working Hour.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                Lecturer lect = new Lecturer(
                Integer.parseInt(lt1.getText()), // Teacher ID
                    lt2.getText(),                    // Teacher Name
                    lt3.getText(),                    // Address
                    lt4.getText(),                    // WorkingType
                    lt5.getText(),                    // Employment Status
                    Integer.parseInt(lt9.getText()),  // working hours
                    lt8.getText(),                    // Department
                    Integer.parseInt(lt7.getText())   // years of experience
                );
                teacherList.add(lect);
                JOptionPane.showMessageDialog(lecturer , "Lecturer added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                }
            });

        // Create and customize "Display" button
        JButton lbut2 = new JButton("Display");
        lbut2.setBackground(new Color(54, 46, 53));
        lbut2.setForeground(Color.white);
        
        lbut2.setBounds (150,420,100,30);
        lecturer.add(lbut2);
        // Add action listener to "Display" button
        lbut2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Displaying lecturer details functionality
                if (lt1.getText().isEmpty() || lt2.getText().isEmpty() || lt3.getText().isEmpty() ||
                    lt4.getText().isEmpty() || lt5.getText().isEmpty() || lt6.getText().isEmpty() ||
                    lt7.getText().isEmpty() || lt8.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(lecturer, "Please fill in all the required fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int teacherID = Integer.parseInt(lt1.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturer, "Please enter a valid integer value for Teacher ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    int yearsOfExperience = Integer.parseInt(lt7.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturer, "Please enter a valid integer value for Years of Experience.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    int gradedScore = Integer.parseInt(lt6.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturer, "Please enter a valid integer value for Graded Score.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                for(Teacher teacher : teacherList) {
                    if(teacher instanceof Lecturer) {
                        Lecturer lecturer = (Lecturer) teacher;
                        lecturer.Display();
                    }}
                String lecturerDetails = "Teacher ID: " + lt1.getText() + "\n" +
                                         "Teacher Name: " + lt2.getText() + "\n" +
                                         "Teacher Address: " + lt3.getText() + "\n" +
                                         "Working type: " + lt4.getText() + "\n" +
                                         "Employment Status: " + lt5.getText() + "\n" +
                                         "Graded Score: " + lt6.getText() + "\n" +
                                         "Department: " + lt8.getText() + "\n" +
                                         "Years of Experience: " + lt7.getText() + "\n" +
                                         "Working Hours: " + lt9.getText();
                JOptionPane.showMessageDialog(lecturer, lecturerDetails, "Lecturer Details", JOptionPane.INFORMATION_MESSAGE);
            }
        });


        // Create and customize "Clear" button
        JButton lbut3 = new JButton("Clear");
        lbut3.setBackground(new Color(54, 46, 53));
        lbut3.setForeground(Color.white);
        
        lbut3.setBounds (200, 460,100, 30);
        lecturer.add(lbut3);
        // Add action listener to "Clear" button
        lbut3.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ae)
            {
                // Clear all text fields
                lt1.setText("");
                lt2.setText("");
                lt3.setText("");
                lt4.setText("");
                lt5.setText("");
                lt6.setText("");
                lt7.setText("");
                lt8.setText("");
                lt9.setText("");
            }
        }
        );
        // Create and customize "Tutor" button
        JButton lbut4 = new JButton("Tutor");
        lbut4.setBackground(new Color(54, 46, 53));
        lbut4.setForeground(Color.white);
        
        lbut4.setBounds (260,420,100,30);
        lecturer.add(lbut4);
        // Add action listener to "Tutor" button
        lbut4.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ae)
            {
               lecturer.setVisible(false);
               TutorGui.tut(); //should open the next frame 
            }
        }
        );
        // Create and customize "Grade" button
        JButton lbut5 = new JButton("Grade");
        lbut5.setBackground(new Color(54, 46, 53));
        lbut5.setForeground(Color.white);
        
        lbut5.setBounds (80, 460,100, 30);
        lecturer.add(lbut5);
        // Add action listener to "Grade" button
        lbut5.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            try {
                // Grading functionality
                int gradedScore = Integer.parseInt(lt6.getText());
                // Grading assignments based on criteria
                if (gradedScore < 0 || gradedScore > 100) {
                    JOptionPane.showMessageDialog(lecturer, "Graded Score must be between 0 and 100.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                String department = lt8.getText();
                int yearsOfExperience = Integer.parseInt(lt7.getText());
                if (yearsOfExperience < 5) {
                    throw new Exception("Cannot grade assignments. Insufficient years of experience.");
                }
                boolean lecturerFound = false;
                for (Teacher teacher : teacherList) {
                    if (teacher instanceof Lecturer && ((Lecturer) teacher).getDepartment().equals(department)) {
                        lecturerFound = true;
                        // Grading assignments based on criteria
                        if (gradedScore >= 70) {
                            JOptionPane.showMessageDialog(null, "You have scored A grade", "Grade Result", JOptionPane.INFORMATION_MESSAGE);
                        } else if (gradedScore >= 60) {
                            JOptionPane.showMessageDialog(null, "You have scored B grade", "Grade Result", JOptionPane.INFORMATION_MESSAGE);
                        } else if (gradedScore >= 50) {
                            JOptionPane.showMessageDialog(null, "You have scored C grade", "Grade Result", JOptionPane.INFORMATION_MESSAGE);
                        } else if (gradedScore >= 40) {
                            JOptionPane.showMessageDialog(null, "You have scored D grade", "Grade Result", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "You have scored E grade", "Grade Result", JOptionPane.INFORMATION_MESSAGE);
                        }
                        break;
                    }
                }
                if (!lecturerFound) {
                    throw new Exception("No lecturer found in the specified department.");
                }
                for(Teacher teacher : teacherList) {
                    if (teacher instanceof Lecturer) {
                        Lecturer lecturer = (Lecturer) teacher;
                        lecturer.gradeAssigments(gradedScore, department, yearsOfExperience);
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(lecturer, "Please enter a valid numeric value for Graded Score and Years of Experience.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(lecturer, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        });
}
// Class for the Tutor GUI
class TutorGui
{
    // Static list to store teachers
    public static ArrayList<Teacher> teacherList = new ArrayList<>();
    // Function to display the tutor GUI
    public static void tut() //teacher's new frame 
    {
         // Create the JFrame for tutor GUI
        JFrame Tutor = new JFrame("Tutor GUI");
        Tutor.setVisible(true);// Make the frame visible
        Tutor.setSize(400,600); // Set size
        Tutor.setLayout(null);// Set layout to null
        Tutor.setResizable(false);// Make frame not resizable
        Tutor.getContentPane().setBackground(new Color(206, 32, 41));
        
        // Create and customize labels and text fields for input
        JLabel tl1 = new JLabel("Adding Tutor");
        
        tl1.setBounds(130,20,150,30);
        Tutor.add(tl1);
        
        JLabel tl2 = new JLabel("Teacher ID");
        
        tl2.setBounds(20,60,150,30);
        Tutor.add(tl2);
        
        JTextField tt1 = new JTextField("");
        tt1.setBackground(new Color(54, 46, 53));
        tt1.setForeground(Color.white);
        
        tt1.setBounds(180,60,150,30);
        Tutor.add(tt1);
        
        JLabel tl3 = new JLabel("Teacher Name");
        
        tl3.setBounds(20,100,150,30);
        Tutor.add(tl3);
        
        JTextField tt2 = new JTextField("");
        tt2.setBackground(new Color(54, 46, 53));
        tt2.setForeground(Color.white);
        
        tt2.setBounds(180,100,150,30);
        Tutor.add(tt2);
        
        JLabel tl4 = new JLabel("Address");
        
        tl4.setBounds(20,140,150,30);
        Tutor.add(tl4);
        
        JTextField tt3 = new JTextField("");
        tt3.setBackground(new Color(54, 46, 53));
        tt3.setForeground(Color.white);
        
        tt3.setBounds(180,140,150,30);
        Tutor.add(tt3);
        
        JLabel tl5 = new JLabel("Working Type");
        
        tl5.setBounds(20,180,150,30);
        Tutor.add(tl5);
        
        JTextField tt4 = new JTextField("");
        tt4.setBackground(new Color(54, 46, 53));
        tt4.setForeground(Color.white);
        
        tt4.setBounds(180,180,150,30);
        Tutor.add(tt4);
        
        JLabel tl6 = new JLabel("Employment Status");
        
        tl6.setBounds(20,220,150,30);
        Tutor.add(tl6);
        
        JTextField tt5 = new JTextField("");
        tt5.setBackground(new Color(54, 46, 53));
        tt5.setForeground(Color.white);
        
        tt5.setBounds(180,220,150,30);
        Tutor.add(tt5);
        
        JLabel tl7 = new JLabel("Working Hours");
        
        tl7.setBounds(20,260,150,30);
        Tutor.add(tl7);
        
        JTextField tt6 = new JTextField("");
        tt6.setBackground(new Color(54, 46, 53));
        tt6.setForeground(Color.white);
        
        tt6.setBounds(180,260,150,30);
        Tutor.add(tt6);
        
        JLabel tl8 = new JLabel("Salary");
        
        tl8.setBounds(20,300,150,30);
        Tutor.add(tl8);
        
        JTextField tt7 = new JTextField("");
        tt7.setBackground(new Color(54, 46, 53));
        tt7.setForeground(Color.white);
        
        tt7.setBounds(180,300,150,30);
        Tutor.add(tt7);

        JLabel tl9 = new JLabel("Specialization");
        
        tl9.setBounds(20,340,150,30);
        Tutor.add(tl9);
        
        JTextField tt8 = new JTextField("");
        tt8.setBackground(new Color(54, 46, 53));
        tt8.setForeground(Color.white);
        
        tt8.setBounds(180,340,150,30);
        Tutor.add(tt8);
        
        JLabel tl10 = new JLabel("Academic Qualifications");
        
        tl10.setBounds(20,380,150,30);
        Tutor.add(tl10);
        
        JTextField tt9 = new JTextField("");
        tt9.setBackground(new Color(54, 46, 53));
        tt9.setForeground(Color.white);
        
        tt9.setBounds(180,380,150,30);
        Tutor.add(tt9);
        
        JLabel tl11 = new JLabel("Performance Index");
        
        tl11.setBounds(20,420,150,30);
        Tutor.add(tl11);
        
        JTextField tt10 = new JTextField("");
        tt10.setBackground(new Color(54, 46, 53));
        tt10.setForeground(Color.white);
        
        tt10.setBounds(180,420,150,30);
        Tutor.add(tt10);
        
        // Create and customize "Add Tutor" button
        JButton tbut1 = new JButton("Add Tutor");
        tbut1.setBackground(new Color(54, 46, 53));
        tbut1.setForeground(Color.white);
        
        tbut1.setBounds(20,460,120,30);
        Tutor.add(tbut1);
        // Add action listener to "Add Tutor" button
        tbut1.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) {
                if (tt1.getText().isEmpty() || tt2.getText().isEmpty() || tt3.getText().isEmpty() || tt4.getText().isEmpty() || tt5.getText().isEmpty() || tt6.getText().isEmpty() 
                || tt7.getText().isEmpty() || tt8.getText().isEmpty() || tt9.getText().isEmpty() || tt10.getText().isEmpty())
                {
                    JOptionPane.showMessageDialog(Tutor , "Please Fill all Fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try{
                    int tid = Integer.parseInt(tt1.getText());
                    for (Teacher teacher : teacherList){
                        if (teacher.getTeacherID() == tid){
                            JOptionPane.showMessageDialog(Tutor, "Teacher ID already exists. Please use a different ID.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
                catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(Tutor, "Please enter a vlaid ID in integer", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int workingHours = Integer.parseInt(tt6.getText());
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Tutor , "Please enter a valid integer value for Graded Score.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    double salary = Double.parseDouble(tt7.getText());
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Tutor , "Please enter a valid integer value for Years of Experience.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    int performanceIndex = Integer.parseInt(tt10.getText());  
                } 
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Tutor , "Please enter a valid integer value for Working Hour.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; 
                }
                try {
                    int tId = Integer.parseInt(tt1.getText());
                    String teacherName = tt2.getText();
                    String address = tt3.getText();
                    String academicQualification = tt9.getText();
                    String specialization = tt8.getText();
                    String employmentStatus = tt5.getText();
                    String workingType = tt4.getText(); 
                    int performanceIndex = Integer.parseInt(tt10.getText());
                    double salary = Double.parseDouble(tt7.getText());
                    int workingHours = Integer.parseInt(tt6.getText());
                    boolean teacherExists = false;
                    
                    if (tId == 0 || teacherName.isEmpty())
                    for (Teacher teacher : teacherList) {
                        if (teacher.getTeacherID() == tId) {
                            teacherExists = true;
                            break;
                        }
                    }
                    if (teacherExists) {
                        JOptionPane.showMessageDialog(Tutor, "Teacher ID already exists. Please use a different ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    } 
                    else {
                        Tutor newTutor = new Tutor(
                                tId,
                                teacherName,
                                address,
                                workingType,
                                employmentStatus,
                                workingHours,
                                salary,
                                specialization,
                                performanceIndex,
                                academicQualification    
                        );
                        teacherList.add(newTutor);
                        JOptionPane.showMessageDialog(Tutor, "Tutor added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                } 
                catch (NumberFormatException ex) 
                {
                    JOptionPane.showMessageDialog(Tutor, "Please enter a valid numeric value for Teacher ID.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            });

        // Create and customize "Display" button
        JButton tbut2 = new JButton("Display");
        tbut2.setBackground(new Color(54, 46, 53));
        tbut2.setForeground(Color.white);
        tbut2.setBounds (150,460,100,30);
        Tutor.add(tbut2);
        // Add action listener to "Display" button
        tbut2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tt1.getText().isEmpty() || tt2.getText().isEmpty() || tt3.getText().isEmpty() || tt4.getText().isEmpty() || tt5.getText().isEmpty() || tt6.getText().isEmpty() 
                    || tt7.getText().isEmpty() || tt8.getText().isEmpty() || tt9.getText().isEmpty() || tt10.getText().isEmpty())
                    {
                        JOptionPane.showMessageDialog(Tutor, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    } 
                    else 
                    {
                        String tutorDetails = "Teacher ID: " + tt1.getText() + "\n" +
                                              "Teacher Name: " + tt2.getText() + "\n" +
                                              "Teacher Address: " + tt3.getText() + "\n" +
                                              "Academic Qualification: " + tt10.getText() + "\n" +
                                              "Specialization: " + tt9.getText() + "\n";
        
                        JOptionPane.showMessageDialog(Tutor, tutorDetails, "Tutor Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Tutor, "Please enter a valid integer value for Teacher ID.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                for(Teacher teacher : teacherList)
                {
                    if(teacher instanceof Tutor)
                    {
                        teacher.Display();
                    }
                }
            }
        });

        
        JButton tbut3 = new JButton("Clear");
        tbut3.setBackground(new Color(54, 46, 53));
        tbut3.setForeground(Color.white);
        
        tbut3.setBounds (130, 500,100, 30);
        Tutor.add(tbut3);
        
        tbut3.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ae)
            {
                tt1.setText("");
                tt2.setText("");
                tt3.setText("");
                tt4.setText("");
                tt5.setText("");
                tt6.setText("");
                tt7.setText("");
                tt8.setText("");
                tt9.setText("");
                tt10.setText("");
            }
        }
        );
        
        JButton tbut4 = new JButton("Lecturer");
        tbut4.setBackground(new Color(54, 46, 53));
        tbut4.setForeground(Color.white);
        
        tbut4.setBounds (260,460,100,30);
        Tutor.add(tbut4);
        
        tbut4.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ae)
            {
               Tutor.setVisible(false);
               LecturerGui.lect(); //should open the next frame 
            }
        }
        );
        
        JButton tbut5 = new JButton("Set Salary");
        tbut5.setBackground(new Color(54, 46, 53));
        tbut5.setForeground(Color.white);
        
        tbut5.setBounds (20,500,100,30);
        Tutor.add(tbut5);
        
        tbut5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (tt1.getText().isEmpty() || tt2.getText().isEmpty() || tt3.getText().isEmpty() || tt4.getText().isEmpty() || tt5.getText().isEmpty() || tt6.getText().isEmpty() 
                    || tt7.getText().isEmpty() || tt8.getText().isEmpty() || tt9.getText().isEmpty() || tt10.getText().isEmpty())
                    {
                        JOptionPane.showMessageDialog(Tutor, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                try {
                    int teacherId = Integer.parseInt(tt1.getText());
        
                    // Search for the tutor in the teacherList
                    boolean tutorFound = false;
        
                    for (Teacher teacher : teacherList) {
                        if (teacher instanceof Tutor && teacher.getTeacherID() == teacherId) {
                            tutorFound = true;
                            int workingHours = Integer.parseInt(tt6.getText());
                            int performanceIndex = Integer.parseInt(tt10.getText());
                            double salary = Double.parseDouble(tt7.getText());
                            boolean isCertified = ((Tutor) teacher).getIsCertified();
                            if (performanceIndex > 10) {
                                // Display an error message
                                JOptionPane.showMessageDialog(Tutor, "Performance Index cannot exceed 10.", "Error", JOptionPane.ERROR_MESSAGE);
                                return; // Exit the actionPerformed method
                            }
        
                            // Check if working hours and performance index meet criteria for salary appraisal
                            if (workingHours > 20 && performanceIndex > 5) {
                                double appraisal = 0;
                                // Calculating appraisal based on performance index
                                if (performanceIndex >= 5 && performanceIndex <= 7) {
                                    appraisal = 0.05;
                                } else if (performanceIndex >= 8 && performanceIndex <= 9) {
                                    appraisal = 0.10;
                                } else if (performanceIndex == 10) {
                                    appraisal = 0.20;
                                }
        
                                // Calculating new salary
                                salary = salary + (appraisal * salary);
        
                                // Setting isCertified to true after appraisal
                                isCertified = true;
        
                                // Display the new salary in a dialog box
                                JOptionPane.showMessageDialog(Tutor, "New Salary: $" + salary, "Salary Update", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                // Conditions not met for salary appraisal
                                JOptionPane.showMessageDialog(Tutor, "Salary cannot be updated. Tutor does not meet criteria.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            // Update the tutor's salary and performance index
                            ((Tutor) teacher).newSalary(salary, performanceIndex);
                            
                            break; // Exit the loop after processing the tutor
                        }
                    }
        
                    // If tutor with specified ID is not found, display error message
                    if (!tutorFound) {
                        JOptionPane.showMessageDialog(Tutor, "Tutor with specified ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    // Display a dialog box asking to input valid numeric values
                    JOptionPane.showMessageDialog(Tutor, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        
        JButton tbut6 = new JButton("Remove Tutor");
        tbut6.setBackground(new Color(54, 46, 53));
        tbut6.setForeground(Color.white);
        
        tbut6.setBounds (240,500,130,30);
        Tutor.add(tbut6);
        
        tbut6.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) {
                try {
                    int teacherIdToRemove = Integer.parseInt(tt1.getText());
                    boolean tutorFound = false;
                    for (Teacher teacher : teacherList) {
                        if (teacher instanceof Tutor && teacher.getTeacherID() == teacherIdToRemove) {
                            Tutor tutorToRemove = (Tutor) teacher;
                            if (tutorToRemove.getIsCertified()) {
                                JOptionPane.showMessageDialog(Tutor, "Certified tutors cannot be removed.", "Error", JOptionPane.ERROR_MESSAGE);
                            } else {
                                tutorToRemove.removeTutor();
                                JOptionPane.showMessageDialog(Tutor, "Tutor removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                            }
                            tutorFound = true;
                            break; 
                        }
                    }
                    if (!tutorFound) {
                        JOptionPane.showMessageDialog(Tutor, "Tutor with specified ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Tutor, "Please enter a valid numeric value for Teacher ID.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
}

