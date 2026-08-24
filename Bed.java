/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patientone;

/**
 *
 * @author amant
 */
public class Bed {
    
    private String bedNumber; // e.g. "B01"
    private boolean occupied;
    private String patientId; // who is in the bed right now, null if empty
    
 public Bed(String bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patientId = null;
    }
 
 public String getBedNumber() {
 return bedNumber;
 }
 
 public boolean isOccupied() {
 return occupied;
 }
 
 public String getPatientId() {
 return patientId;
 }
 
 // Puts a patient in this bed
 public void occupy(String patientId) {
    this.occupied = true;
    this.patientId = patientId;
 }
 
 // Empties the bed out again (when patient is discharged)
 public void release() {
    this.occupied = false;
    this.patientId = null;
   
}

    
}
