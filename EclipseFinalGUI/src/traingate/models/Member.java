package traingate.models;

import java.util.Date;

/**
 * Member class representing a gym member.
 * Demonstrates inheritance and encapsulation.
 */
public class Member extends User {
    private String memberId;
    private String contactNumber;
    private String membershipType;
    private Date membershipStart;
    private Date membershipExpiry;
    private boolean isActive;
    
    public Member(String username, String password, String fullName, String memberId, 
                  String contactNumber, String membershipType) {
        super(username, password, fullName);
        this.memberId = memberId;
        this.contactNumber = contactNumber;
        this.membershipType = membershipType;
        this.membershipStart = new Date();
        this.isActive = true;
        calculateExpiryDate();
    }
    
    // Calculate expiry based on membership type
    private void calculateExpiryDate() {
        long currentTime = membershipStart.getTime();
        long daysInMillis = 24 * 60 * 60 * 1000;
        
        switch (membershipType) {
            case "Monthly":
                membershipExpiry = new Date(currentTime + (30 * daysInMillis));
                break;
            case "Quarterly":
                membershipExpiry = new Date(currentTime + (90 * daysInMillis));
                break;
            case "Yearly":
                membershipExpiry = new Date(currentTime + (365 * daysInMillis));
                break;
            default:
                membershipExpiry = new Date(currentTime + (30 * daysInMillis));
        }
    }
    
    @Override
    public String getUserType() {
        return "Member";
    }
    
    // Getters and setters
    public String getMemberId() {
        return memberId;
    }
    
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    public String getMembershipType() {
        return membershipType;
    }
    
    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
        calculateExpiryDate();
    }
    
    public Date getMembershipStart() {
        return membershipStart;
    }
    
    public void setMembershipStart(Date membershipStart) {
        this.membershipStart = membershipStart;
    }
    
    public Date getMembershipExpiry() {
        return membershipExpiry;
    }
    
    public void setMembershipExpiry(Date membershipExpiry) {
        this.membershipExpiry = membershipExpiry;
    }
    
    public boolean isActive() {
        // Check if membership is still valid
        Date now = new Date();
        return isActive && now.before(membershipExpiry);
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    @Override
    public String toString() {
        return memberId + "," + getUsername() + "," + getPassword() + "," + 
               getFullName() + "," + contactNumber + "," + membershipType + "," +
               membershipStart.getTime() + "," + membershipExpiry.getTime() + "," + isActive;
    }
}
