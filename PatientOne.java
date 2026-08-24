/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.patientone;

/**
 *
 * @author amant
 */
public class PatientOne {

   private String patientId;
 private String firstName;
 private String lastName;
 private int age;
 private String gender;
 private String medicalCondition;
 private PatientCategory category;
 
 // Normal constructor, just takes in everything and assigns it
 public PatientOne(String patientId, String firstName, String lastName, int age,
 String gender, String medicalCondition, PatientCategory category) {
     
 this.patientId = patientId;
 this.firstName = firstName;
 this.lastName = lastName;
 this.age = age;
 this.gender = gender;
 this.medicalCondition = medicalCondition;
 this.category = category;
 }
 
 // ----------- Getters and Setters -----------
 // (a bit repetitive but this is what encapsulation needs)
 public String getPatientId() {
 return patientId;
 }
 
 public void setPatientId(String patientId) {
 this.patientId = patientId;
 }
 
 public String getFirstName() {
 return firstName;
 }
 
 public void setFirstName(String firstName) {
 this.firstName = firstName;
 }
 
 public String getLastName() {
 return lastName;
 }
 
 public void setLastName(String lastName) {
 this.lastName = lastName;
 }
 
 public int getAge() {
 return age;
 }
 
 public void setAge(int age) {
 this.age = age;
 }
 
 public String getGender() {
 return gender;
 }
 
 public void setGender(String gender) {
 this.gender = gender;
 }
 
 
 public String getMedicalCondition() {
 return medicalCondition;
 }
 
 public void setMedicalCondition(String medicalCondition) {
 this.medicalCondition = medicalCondition;
 }
 
 public PatientCategory getCategory() {
 return category;
 }
 
 public void setCategory(PatientCategory category) {
 this.category = category;
 }
 
 // This method prints out all the patient's info nicely.
 // I made it so that Inpatient can override it and add ward/bed info on top.
 public String displayDetails() {
 return "Patient ID : " + patientId + "\n" +
 "Name : " + firstName + " " + lastName + "\n" +
 "Age : " + age + "\n" +
 "Gender : " + gender + "\n" +
 "Condition : " + medicalCondition + "\n" +
 "Category : " + category;
 }
}

