/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.patientone;

import java.util.InputMismatchException;
import java.util.Scanner;
/**
 *
 * @author amant
 */
public class Main {

    // Made this static so every method in this class can use the same
    // Scanner and the same system object without passing them everywhere.
    private static Scanner scanner = new Scanner(System.in);
    private static HospitalPatientAdmissionSystem system = new HospitalPatientAdmissionSystem();
    
    public static void main(String[] args) {
        
        boolean running = true;
        
        // The whole program basically just lives inside this loop until
        // the user chooses to exit.
        while (running) {
            printMenu();
            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    registerPatientMenu();
                    break;
                case 2:
                    searchPatientMenu();
                    break;
                case 3:
                    updatePatientMenu();
                    break;
                case 4:
                    deletePatientMenu();
                    break;
                case 5:
                    system.displayAllPatients();
                    break;
                case 6:
                    allocateBedMenu();
                    break;
                case 7:
                    releaseBedMenu();
                    break;
                case 8:
                    system.displayWardLayout();
                    break;
                case 9:
                    system.displayAvailableBeds();
                    break;
                case 10:
                    system.displayOccupiedBeds();
                    break;
                case 11:
                    system.displayReportSummary();
                    break;
                case 12:
                    sortMenu();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye! Thanks for using MediCare Hospital System.");
                    break;
                default:
                    System.out.println("That is not a valid option, please try again.");
            }
        }
        scanner.close();
    }
    // Prints out the main menu. Kept it simple and numbered so it's easy to use.
    private static void printMenu() {
        System.out.println("\n===================================");
        System.out.println(" MEDICARE HOSPITAL - PATIENT ADMISSION SYSTEM");
        System.out.println("===================================");
        System.out.println("1.  Register a new patient");
        System.out.println("2.  Search for a patient");
        System.out.println("3.  Update patient details");
        System.out.println("4.  Delete a patient");
        System.out.println("5.  Display all patients");
        System.out.println("6.  Allocate a bed to an inpatient");
        System.out.println("7.  Release a bed");
        System.out.println("8.  Display ward layout");
        System.out.println("9.  Display available beds");
        System.out.println("10. Display occupied beds");
        System.out.println("11. Display ward report (totals + occupancy %)");
        System.out.println("12. Sort and display patients");
        System.out.println("0.  Exit");
    }
    
    // ---------------- Menu option 1 ---------------
    
    private static void registerPatientMenu() {
        System.out.println("\n--- Register New Patient ---");
        
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        
        // check for duplicates straight away before we even ask for the rest
        if (system.patientIdExists(id)) {
            System.out.println("A patient with that ID already exists! Please use a unique ID.");
            return;
        }
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        int age = getIntInput("Enter Age: ");
        
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine();
        
        System.out.println("Select Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        int catChoice = getIntInput("Enter choice: ");
        
        Patient newPatient;
        
        if (catChoice == 1) {
            // Inpatients need a bed, so let's check one is even available first
            if (!system.hasAvailableBed()) {
                System.out.println("Sorry, no beds are available. Cannot register as Inpatient right now.");
                return;
            }
            System.out.print("Enter Ward Number: ");
            String ward = scanner.nextLine();
            System.out.print("Enter Bed Number to allocate (e.g. B01): ");
            String bedNumber = scanner.nextLine();
            
            newPatient = new Inpatient(id, firstName, lastName, age, gender, condition, ward, bedNumber);
            
            int result = system.allocateBed(bedNumber, id);
            if (result == 1) {
                System.out.println("That bed number does not exist. Registration cancelled.");
                return;
            } else if (result == 2) {
                System.out.println("That bed is already occupied. Registration cancelled.");
                return;
            }
            
        } else if (catChoice == 2) {
            newPatient = new Patient(id, firstName, lastName, age, gender, condition, PatientCategory.OUTPATIENT);
        } else if (catChoice == 3) {
            newPatient = new Patient(id, firstName, lastName, age, gender, condition, PatientCategory.EMERGENCY);
        } else {
            System.out.println("Invalid category choice. Registration cancelled.");
            return;
        }
        
        boolean success = system.registerPatient(newPatient);
        if (success) {
            System.out.println("Patient registered successfully!");
        } else {
            System.out.println("Something went wrong, patient ID might already exist.");
        }
    }
    
    // ---------------- Menu option 2 ---------------
    
    private static void searchPatientMenu() {
        System.out.print("\nEnter Patient ID to search: ");
        String id = scanner.nextLine();
        Patient p = system.searchPatient(id);
        if (p == null) {
            System.out.println("No patient found with that ID.");
        } else {
            System.out.println(p.displayDetails());
        }
    }
    
    // ---------------- Menu option 3 ---------------
    
    private static void updatePatientMenu() {
        System.out.print("\nEnter Patient ID to update: ");
        String id = scanner.nextLine();
        
        Patient p = system.searchPatient(id);
        if (p == null) {
            System.out.println("No patient found with that ID.");
            return;
        }
        
        System.out.println("Leave a field blank and press Enter to keep the current value.");
        
        System.out.print("First Name [" + p.getFirstName() + "]: ");
        String firstName = scanner.nextLine();
        if (firstName.isEmpty()) firstName = p.getFirstName();
        
        System.out.print("Last Name [" + p.getLastName() + "]: ");
        String lastName = scanner.nextLine();
        if (lastName.isEmpty()) lastName = (String) p.getLastName();
        
        System.out.print("Age [" + p.getAge() + "]: ");
        String ageInput = scanner.nextLine();
        int age = ageInput.isEmpty() ? p.getAge() : Integer.parseInt(ageInput);
        
        System.out.print("Gender [" + p.getGender() + "]: ");
        String gender = scanner.nextLine();
        if (gender.isEmpty()) gender = p.getGender();
        
        System.out.print("Medical Condition [" + p.getMedicalCondition() + "]: ");
        String condition = scanner.nextLine();
        if (condition.isEmpty()) condition = p.getMedicalCondition();
        
        system.updatePatient(id, firstName, lastName, age, gender, condition);
        System.out.println("Patient updated successfully!");
    }
    
    // ---------------- Menu option 4 ---------------
    
    private static void deletePatientMenu() {
        System.out.print("\nEnter Patient ID to delete: ");
        String id = scanner.nextLine();
        boolean success = system.deletePatient(id);
        if (success) {
            System.out.println("Patient deleted (and their bed released, if they had one).");
        } else {
            System.out.println("No patient found with that ID.");
        }
    }
    
    // ---------------- Menu option 6 ---------------
    
    private static void allocateBedMenu() {
        System.out.print("\nEnter Patient ID: ");
        String id = scanner.nextLine();
        
        Patient p = system.searchPatient(id);
        if (p == null) {
            System.out.println("No patient found with that ID.");
            return;
        }
        if (p.getCategory() != PatientCategory.INPATIENT) {
            System.out.println("Only Inpatients may be allocated a bed.");
            return;
        }
        if (!system.hasAvailableBed()) {
            System.out.println("Sorry, all beds are currently occupied.");
            return;
        }
        
        System.out.print("Enter Bed Number to allocate (e.g. B01): ");
        String bedNumber = scanner.nextLine();
        
        int result = system.allocateBed(bedNumber, id);
        if (result == 0) {
            System.out.println("Bed allocated successfully.");
        } else if (result == 1) {
            System.out.println("That bed number does not exist.");
        } else {
            System.out.println("That bed is already occupied.");
        }
    }
    
    // ---------------- Menu option 7 ---------------
    
    private static void releaseBedMenu() {
        System.out.print("\nEnter Bed Number to release (e.g. B01): ");
        String bedNumber = scanner.nextLine();
        boolean success = system.releaseBed(bedNumber);
        if (success) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("That bed does not exist or is already free.");
        }
    }
    
    // ---------------- Menu option 12 ---------------
    
    private static void sortMenu() {
        System.out.println("\nSort by:");
        System.out.println("1. Surname");
        System.out.println("2. Patient ID");
        int choice = getIntInput("Enter choice: ");
        
        Patient[] sorted;
        if (choice == 1) {
            sorted = system.sortPatientsBySurname();
        } else {
            sorted = system.sortPatientsById();
        }
        
        System.out.println("\n===== SORTED PATIENT LIST =====");
        for (Patient p : sorted) {
            System.out.println("----------------------------------");
            System.out.println(p.displayDetails());
        }
    }
    // Little helper method so I don't crash the whole program every time
    // someone types letters instead of numbers. Learnt this the hard way
    // after Scanner kept throwing exceptions on me during testing.
    private static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

}
