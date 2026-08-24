/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientone;

/**
 *
 * @author amant
 */
public class Inpatient extends PatientOne {
    
    private String wardNumber;
 private String bedNumber; // e.g. B05
 
 public Inpatient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, String wardNumber, String bedNumber) {
 // super() sends the shared info up to the Patient class so I don't
 // have to repeat all that code again down here.
 super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
 this.wardNumber = wardNumber;
 this.bedNumber = bedNumber;
 }
 
 public String getWardNumber() {
 return wardNumber;
 }
 
 public void setWardNumber(String wardNumber) {
 this.wardNumber = wardNumber;
 }
 
 public String getBedNumber() {
 return bedNumber;
 }
 
 public void setBedNumber(String bedNumber) {
 this.bedNumber = bedNumber;
 }
 
 // Overriding displayDetails() so it shows the ward and bed too.
 // I call super.displayDetails() first so I don't have to copy-paste
 // all the normal patient fields again.
 @Override
 public String displayDetails() {
 return super.displayDetails() + "\n" +
 "Ward Number : " + wardNumber + "\n" +
 "Bed Number  : " + bedNumber;
 }
}
