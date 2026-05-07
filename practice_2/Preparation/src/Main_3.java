import java.io.*;
import java.util.*;

abstract class Patient{
    private int patientId;
    private String patientName;
    private String disease;

    Patient(int patientId , String patientName , String disease){
        this.patientId = patientId;
        this.patientName = patientName;
        this.disease = disease;
    }

    public void setValues(String patientName , int patientId , String disease){
        this.patientName = patientName;
        this.patientId = patientId;
        this.disease = disease;
    }
    public String getName(){
        return patientName;
    }
    public int getId(){
        return patientId;
    }
    public String getDisease(){
        return disease;
    }

    public void displayDetails(){
        System.out.println("Patient Name: " + patientName + "\n" +
                            "Patient ID: " + patientId + "\n" + 
                            "Disease: " + disease );
         
    }
    abstract void calculateBill(int days);
}

interface MedicalService{
    void scheduleAppointment(String date);
    void cancelAppointment(String date);
}

class ICUPatient extends Patient implements MedicalService{
    String assignedDoctor;
    double dailyCareCharge;
    double bill;
    final int minDay = 1;

    ICUPatient(int patientId , String patientName , String disease , String assignedDoctor , double dailyCareCharge){
        super(patientId , patientName , disease );
        this.assignedDoctor = assignedDoctor;
        this.dailyCareCharge = dailyCareCharge;
    }

    public void displayDetails(){
        System.out.println("Patient Name: " + getName() + "\n" +
                            "Patient ID: " + getId() + "\n" + 
                            "Disease: " + getDisease() + "\n" + 
                            "Doctor Assigned: " + assignedDoctor + "\n" +
                            "Care Charges: " + dailyCareCharge);
    }

    public void calculateBill(int days){
        try{
            if(days<minDay){
                throw new Exception("No.of days of stay is invalid");
            }
            System.out.println(bill = days*dailyCareCharge);
        }
        catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void scheduleAppointment(String date){
        try{
            if(assignedDoctor == null){
                throw new Exception("Doctor not assigned");
            }
            System.out.println("Appointment Scheduled for: " + date);
        }
        catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
        
    }
    public void cancelAppointment(String date){
        System.out.println("Appointment Canceled");
    }

    public final void generateBill(){
        System.out.println("-----------Bill Summary-----------" + "\n" +
                            "Patient Name: " + getName() + "\n" +
                            "Patient ID: " + getId() + "\n" + 
                            "Disease: " + getDisease() + "\n" + 
                            "Doctor Assigned: " + assignedDoctor + "\n" +
                            "Care Charges: " + bill + "\n" 
                            );
    }

    public void writeFile(){
        try{
            FileWriter writefile = new FileWriter("patient.txt" , true);
            writefile.write(getId() + "\n" + getName() + "\n" + getDisease());
            writefile.close();
            System.out.println("Sucessfully wrote in file");
        }
        catch(Exception e){
            System.out.println("Error couldnt write in file");
        }
    }
    public void readFile(){
        try(Scanner readfile = new Scanner(new File("patient.txt"))){
            System.out.println("Sucessfully read file");
            while(readfile.hasNextLine()){
                System.out.println(readfile.nextLine());
            }
            readfile.close();
        }
        catch(Exception e){
            System.out.println("Could not read file ");
        }
    }

}

public class Main_3 {
    public static void main(String[] args){
        ICUPatient patient = new ICUPatient(1001,"Benny" , "Skin allergy" , "Rahul" , 50000);
        patient.setValues("benny",1001 , "Skill Allergy");
        patient.displayDetails();
        patient.calculateBill(5);
        patient.scheduleAppointment("2026-01-01");
        patient.cancelAppointment("2026-02-01");
        patient.generateBill();
        patient.writeFile();
        patient.readFile();
    }
}
