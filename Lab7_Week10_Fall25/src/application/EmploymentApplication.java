package application;

import java.time.LocalDate;

public class EmploymentApplication {
    private int id;
    private String fullName;
    private String currentAddress;
    private String contactNumber;
    private String highestEducation;
    private String emailAddress;
    private String gender;
    private LocalDate dateAvailable;
    private String desiredPosition;
    private double desiredSalary;
    private boolean workAuthorized;
    private boolean hasRelatives;
    private String relativesDetails;
    private String signature;
    
    // Constructors
    public EmploymentApplication() {}
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getCurrentAddress() { return currentAddress; }
    public void setCurrentAddress(String currentAddress) { this.currentAddress = currentAddress; }
    
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    
    public String getHighestEducation() { return highestEducation; }
    public void setHighestEducation(String highestEducation) { this.highestEducation = highestEducation; }
    
    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public LocalDate getDateAvailable() { return dateAvailable; }
    public void setDateAvailable(LocalDate dateAvailable) { this.dateAvailable = dateAvailable; }
    
    public String getDesiredPosition() { return desiredPosition; }
    public void setDesiredPosition(String desiredPosition) { this.desiredPosition = desiredPosition; }
    
    public double getDesiredSalary() { return desiredSalary; }
    public void setDesiredSalary(double desiredSalary) { this.desiredSalary = desiredSalary; }
    
    public boolean isWorkAuthorized() { return workAuthorized; }
    public void setWorkAuthorized(boolean workAuthorized) { this.workAuthorized = workAuthorized; }
    
    public boolean isHasRelatives() { return hasRelatives; }
    public void setHasRelatives(boolean hasRelatives) { this.hasRelatives = hasRelatives; }
    
    public String getRelativesDetails() { return relativesDetails; }
    public void setRelativesDetails(String relativesDetails) { this.relativesDetails = relativesDetails; }
    
    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }
}