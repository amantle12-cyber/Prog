/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientone;

import java.util.ArrayList;
/**
 *
 * @author amant
 */
public class HospitalPatientAdmissionSystem {
    
    
 private ArrayList<Patient> patients;
 
 // The ward is 20 beds arranged 4 rows x 5 columns, just like the brief
 // showed (B01 - B20). A 2D array fits this perfectly.
 private static final int ROWS = 4;
 private static final int COLS = 5;
 private Bed[][] ward;
 
 public HospitalPatientAdmissionSystem() {
 patients = new ArrayList<>();
 ward = new Bed[ROWS][COLS];
 setupBeds();
 }
 
 // Fills up the ward array with beds B01 - B20 using nested loops.
 private void setupBeds() {
    int bedCounter = 1;
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
 // String.format so it prints as B01, B02... B20 (2 digits)
            String bedNumber = String.format("B%02d", bedCounter);
            ward[row][col] = new Bed(bedNumber);
            bedCounter++;
        }
    }
 }
 // ================= FEATURE 1: PATIENT MANAGEMENT =================
 // Checks if a patient ID is already used. Needed to stop duplicates.
 public boolean patientIdExists(String patientId) {
    for (Patient p : patients) {
        if (p.getPatientId().equalsIgnoreCase(patientId)) {
            return true;
        }
    }
    return false;
 }
 
 // Registers either a normal Patient or an Inpatient (passed in already
 // built by the Main class, since Main knows which menu option was picked).
 public boolean registerPatient(Patient newPatient) {
    if (patientIdExists((String) newPatient.getPatientId())) {
        // Not allowed - duplicate Patient ID
        return false;
    }
    patients.add(newPatient);
    return true;
 }
 
 // Loops through the ArrayList looking for a matching ID.
 // Returns null if not found (Main.java checks for this).
 public Patient searchPatient(String patientId) {
    for (Patient p : patients) {
        if (p.getPatientId().equalsIgnoreCase(patientId)) {
        return p;
        }
    }
    return null;
}
 
 // Updates the basic fields of a patient. Doesn't let you change the ID
 // or the category on purpose, that would get messy.
 public boolean updatePatient(String patientId, String firstName, String lastName,
                              int age, String gender, String medicalCondition) {
    Patient p = searchPatient(patientId);
    if (p == null) {
        return false;
    }
    p.setFirstName(firstName);
    p.setLastName(lastName);
    p.setAge(age);
    p.setGender(gender);
    p.setMedicalCondition(medicalCondition);
    return true;
 }
 
 // Deletes a patient AND frees up their bed if they had one (Inpatient).
 public boolean deletePatient(String patientId) {
    Patient p = searchPatient(patientId);
    if (p == null) {
        return false;
    }
    if (p instanceof Inpatient) {
        Inpatient inpatient = (Inpatient) p;
        releaseBed(inpatient.getBedNumber());
    }
    patients.remove(p);
    return true;
 }
 
 public ArrayList<Patient> getAllPatients() {
    return patients;
 }
 
 // ================= FEATURE 2: BED MANAGEMENT =================
 
 // Finds the Bed object that matches a bed number like "B07".
 // I loop through the 2D array with nested loops to find it.
 private Bed findBed(String bedNumber) {
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
            if (ward[row][col].getBedNumber().equalsIgnoreCase(bedNumber)) {
                return ward[row][col];
            }
        }
    }
    return null; // bed number typed in wrong
 }
 
 // Checks if there is at least one free bed anywhere in the ward.
 public boolean hasAvailableBed() {
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
            if (!ward[row][col].isOccupied()) {
                return true;
            }
        }
    }
    return false;
 }
 
 // Allocates a specific bed to an inpatient.
 // Returns a simple result code so Main.java can print the right message:
 // 0 = success, 1 = bed doesn't exist, 2 = bed already occupied
 public int allocateBed(String bedNumber, String patientId) {
    Bed bed = findBed(bedNumber);
    if (bed == null) {
        return 1;
    }
    if (bed.isOccupied()) {
        return 2;
    }
    bed.occupy(patientId);
    return 0;
 }
 
 // Releases a bed (used when a patient is discharged or deleted)
 public boolean releaseBed(String bedNumber) {
    Bed bed = findBed(bedNumber);
    if (bed == null || !bed.isOccupied()) {
        return false;
    }
    bed.release();
    return true;
 }
 
 // Prints the whole 4x5 ward layout using nested loops, showing which
 // beds are free (---) and which ones have a patient ID in them.
 public void displayWardLayout() {
    System.out.println("\n===== WARD LAYOUT =====");
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
            Bed bed = ward[row][col];
            if (bed.isOccupied()) {
                System.out.print(bed.getBedNumber() + "[" + bed.getPatientId() + "]\t");
            } else {
                System.out.print(bed.getBedNumber() + "[---]\t");
            }
        }
        System.out.println(); // new line after each row
    }
 }
 public void displayAvailableBeds() {
    System.out.println("\n===== AVAILABLE BEDS =====");
    boolean anyFound = false;
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
            if (!ward[row][col].isOccupied()) {
                System.out.println(ward[row][col].getBedNumber());
                anyFound = true;
            }
        }
    }
    if (!anyFound) {
    System.out.println("Sorry, no beds are available right now.");
    }
 }
 public void displayOccupiedBeds() {
    System.out.println("\n===== OCCUPIED BEDS =====");
    boolean anyFound = false;
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
            if (ward[row][col].isOccupied()) {
                System.out.println(ward[row][col].getBedNumber() + " -> Patient " + ward[row][col].getPatientId());
                anyFound = true;
            }
        }
    }
    if (!anyFound) {
    System.out.println("No beds are occupied yet.");
    }
 }
 
 // Counts how many beds are occupied right now (used for reports)
 public int countOccupiedBeds() {
    int count = 0;
    for (int row = 0; row < ROWS; row++) {
        for (int col = 0; col < COLS; col++) {
            if (ward[row][col].isOccupied()) {
                count++;
            }
        }
    }
    return count;
 }
 
 public int getTotalBeds() {
    return ROWS * COLS;
 }
 
 // ================= FEATURE 3: REPORTS =================
 
 public void displayAllPatients() {
    System.out.println("\n===== ALL REGISTERED PATIENTS =====");
    if (patients.isEmpty()) {
        System.out.println("No patients registered yet.");
        return;
    }
    for (Patient p : patients) {
        System.out.println("----------------------------------");
        System.out.println(p.displayDetails());
    }
    System.out.println("----------------------------------");
 }
 
 public void displayReportSummary() {
    int occupied = countOccupiedBeds();
    int total = getTotalBeds();
 // had to cast to double otherwise Java does integer division and
 // I just get 0% every time, learnt that one the hard way :)
 double occupancyPercentage = ((double) occupied / total) * 100;
 
 System.out.println("\n===== WARD REPORT =====");
 System.out.println("Total registered patients : " + patients.size());
 System.out.println("Total occupied beds : " + occupied + " / " + total);
 System.out.printf("Ward occupancy percentage : %.2f%%\n", occupancyPercentage);
 }
 
 // ================= SORTING (LU: sorting arrays / nested loops) =================
 
 // The brief wants patients sorted by surname or by Patient ID.
 // We were taught how sorting works with arrays and nested loops, so I
 // wrote my own simple bubble sort instead of using a built-in sort,
 // just to show I understand how it actually works underneath.
 public Patient[] sortPatientsBySurname() {
    Patient[] arr = patients.toArray(new Patient[0]);
    
 // Classic bubble sort: keep swapping neighbours until sorted
    for (int i = 0; i < arr.length - 1; i++) {
        for (int j = 0; j < arr.length - 1 - i; j++) {
            if (arr[j].getLastName().compareToIgnoreCase(arr[j + 1].getLastName()) > 0) {
                // swap them
                Patient temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
    return arr;
 }
 
 public Patient[] sortPatientsById() {
    Patient[] arr = patients.toArray(new Patient[0]);
    
    for (int i = 0; i < arr.length - 1; i++) {
        for (int j = 0; j < arr.length - 1 - i; j++) {
            if (arr[j].getPatientId().compareToIgnoreCase(arr[j + 1].getPatientId()) > 0) {
                Patient temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
    return arr;
  }

    public boolean registerPatient(Patient p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean registerPatient(Patient p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void registerPatient(Patient p1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void registerPatient(Patient p1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean registerPatient(Patient p2) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
