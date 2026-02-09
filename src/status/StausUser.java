/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

/**
 * MidTerm-Exam
 * @author srinivsi
 */
public class StausUser 
{
    /* Old code/ replaced with enums
   public void statusDetail(String code) {
    switch(code.toUpperCase())
        {
        case "ZERO": System.out.println("REJECTED");
        break;
        case "ONE": System.out.println("PENDING");
        break;
        case "TWO":
        System.out.println("PROCESSING");
        break;
        case "THREE": 
            System.out.println("APPROVED");
        break;
        default:
         System.out.println("NOT VALID CODE");
        break;
        }
} */
    // code refactored using enums
    public enum UserStatus {
        ZERO("REJECTED"),
        ONE("PENDING"),
        TWO("PROCESSING"),
        THREE("APPROVED"),
        FOUR("COMPLETED"); // added four 
        
        private final String statusDetail;
        
        UserStatus(String statusDetail){
            this.statusDetail = statusDetail;
        }
        
        public String getDetail() {
            return this.statusDetail;
        }
        
    }
    
    // method to get enum
    public void statusDetail(UserStatus status) {
        System.out.println("Status: " + status.getDetail());
        System.out.println("New status has been created.");
    }
 
}
