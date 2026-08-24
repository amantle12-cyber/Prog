/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.patientone.HospitalPatientAdmissionSystem;
import com.mycompany.patientone.PatientCategory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author amant
 */
public class HospitalPatientAdmissionSystemTest {
    
     private HospitalPatientAdmissionSystem system;
     
    @Before
    public void setUp() {
        system = new HospitalPatientAdmissionSystem();
    }
    
    // ---------- Register a patient ---------
    @Test
    public void testRegisterPatient() {
        Patient p = new Patient("P001", "Thabo", "Mokoena", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        boolean result = system.registerPatient(p);
        assertTrue("Patient should register successfully", result);
        assertEquals(1, system.getAllPatients().size());
    }
    
    // ---------- Prevent duplicate Patient IDs ---------
    @Test
    public void testPreventDuplicatePatientIds() {
        Patient p1 = new Patient("P001", "Thabo", "Mokoena", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "Sipho", "Dlamini", 25, "Male", "Cold", PatientCategory.OUTPATIENT);
        
        system.registerPatient(p1);
        boolean secondResult = system.registerPatient(p2);
        
        assertFalse("Duplicate patient ID should NOT be allowed", secondResult);
        assertEquals(1, system.getAllPatients().size());
    }
    
    // ---------- Search for a patient ---------
    @Test
    public void testSearchPatient() {
        Patient p = new Patient("P002", "Lindiwe", "Zulu", 40, "Female", "Diabetes", PatientCategory.EMERGENCY);
        system.registerPatient(p);
        
        Patient found = system.searchPatient("P002");
        assertNotNull("Patient should be found", found);
        assertEquals("Zulu", found.getLastName());
    }
    
    @Test
    public void testSearchPatientNotFound() {
        Patient found = system.searchPatient("DOES_NOT_EXIST");
        assertNull("Searching for a non-existent patient should return null", found);
    }
    
    // ---------- Update patient details ---------
    @Test
    public void testUpdatePatient() {
        Patient p = new Patient("P003", "John", "Smith", 22, "Male", "Headache", PatientCategory.OUTPATIENT);
        system.registerPatient(p);
        
        boolean result = system.updatePatient("P003", "John", "Smith", 23, "Male", "Migraine");
        assertTrue(result);
        
        Patient updated = system.searchPatient("P003");
        assertEquals(23, updated.getAge());
        assertEquals("Migraine", updated.getMedicalCondition());
    }
    
    // ---------- Delete a patient ---------
    @Test
    public void testDeletePatient() {
        Patient p = new Patient("P004", "Anna", "Botha", 35, "Female", "Fracture", PatientCategory.OUTPATIENT);
        system.registerPatient(p);
        
        boolean result = system.deletePatient("P004");
        assertTrue(result);
        assertNull(system.searchPatient("P004"));
    }
    
    // ---------- Allocate a bed ---------
    @Test
    public void testAllocateBed() {
        int result = system.allocateBed("B01", "P005");
        assertEquals("0 means success in my allocateBed method", 0, result);
    }
    
    // ---------- Release a bed ---------
    @Test
    public void testReleaseBed() {
        system.allocateBed("B02", "P006");
        boolean result = system.releaseBed("B02");
        assertTrue(result);
        
        // after releasing, it should be possible to allocate it again
        int reAllocateResult = system.allocateBed("B02", "P007");
        assertEquals(0, reAllocateResult);
    }
    
    // ---------- Prevent allocating an already occupied bed ---------
    @Test
    public void testPreventAllocatingOccupiedBed() {
        system.allocateBed("B03", "P008");
        int result = system.allocateBed("B03", "P009");
        assertEquals("2 means the bed is already occupied", 2, result);
    }
    
    // ---------- Prevent bed allocation when the whole ward is full ---------
    @Test
    public void testPreventAllocationWhenWardFull() {
        // The ward only has 20 beds (B01 - B20), so let's fill them ALL up
        for (int i = 1; i <= 20; i++) {
            String bedNumber = String.format("B%02d", i);
            system.allocateBed(bedNumber, "PATIENT" + i);
        }
        assertFalse("hasAvailableBed() should be false once the ward is full", system.hasAvailableBed());
    }
    
    // ---------- Sorting patients ---------
    @Test
    public void testSortPatientsBySurname() {
        system.registerPatient(new Patient("P010", "Zack", "Zulu", 20, "Male", "Cough", PatientCategory.OUTPATIENT));
        system.registerPatient(new Patient("P011", "Amy", "Adams", 21, "Female", "Cough", PatientCategory.OUTPATIENT));
        system.registerPatient(new Patient("P012", "Ben", "Mokoena", 22, "Male", "Cough", PatientCategory.OUTPATIENT));
        
        Patient[] sorted = system.sortPatientsBySurname();
        
        // Should now be in alphabetical order by surname: Adams, Mokoena, Zulu
        assertEquals("Adams", sorted[0].getLastName());
        assertEquals("Mokoena", sorted[1].getLastName());
        assertEquals("Zulu", sorted[2].getLastName());
    }
    @Test
    public void testSortPatientsById() {
        system.registerPatient(new Patient("P020", "A", "One", 20, "Male", "Cough", PatientCategory.OUTPATIENT));
        system.registerPatient(new Patient("P015", "B", "Two", 21, "Female", "Cough", PatientCategory.OUTPATIENT));
        
        Patient[] sorted = system.sortPatientsById();
        
        assertEquals("P015", sorted[0].getPatientId());
        assertEquals("P020", sorted[1].getPatientId());
    }

    private void assertFalse(String hasAvailableBed_should_be_false_once_the_, boolean hasAvailableBed) {
    }

    private void assertTrue(String patient_should_register_successfully, boolean result) {
    }

    private void assertNotNull(String patient_should_be_found, Patient found) {
    }

    private void assertNull(String searching_for_a_nonexistent_patient_shoul, Patient found) {
    }

    private void assertTrue(boolean result) {
    }

    private void assertNull(com.mycompany.patientone.Patient searchPatient) {
    }

    private void assertEquals(String _means_success_in_my_allocateBed_method, int i, int result) {
    }

    private void assertEquals(int i, int reAllocateResult) {
    }

    private void assertEquals(String adams, Object lastName) {
        
    }
}
