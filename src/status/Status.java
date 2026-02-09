/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

import java.util.Scanner;
import status.StausUser.UserStatus; // import enum

/** This class takes String input from user 
 * and calls method statusDetail to print the 
 * status of User-Rejected,Pending,Processing and Approved.
 * if the input is not given in String, 
 * program will accept and produce wrong results. 
 * change the code to use enums which avoids String input 
 * then print the status details. 
 * @author srinivsi 
 */
public class Status {

    /**
     * @param args the command line arguments
     */
    
    /* old code 
    public static void main(String[] args)
    {
    Scanner in =new Scanner(System.in);
    System.out.println("Enter the user status code (zero,one,two,three) in string");
    String code = in.next();
    StausUser t= new StausUser();
    t.statusDetail(code); 
    }
    */
    
    // new code
    public static void main(String[] args) {
        System.out.println("Current User Statuses:");
        // print out all status in enum
        for (UserStatus s : UserStatus.values()) {
            System.out.println("Code: " + s.name() + " -> Status: " + s.getDetail());
        }
        // keep user input
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the user status code (zero,one,two,three, four): "); // added four
        String code = in.next().toUpperCase(); // formats string to proper format
        
        UserStatus selectedStatus = null; // stores result from input
        
        for (UserStatus s : UserStatus.values()) {
            if (s.name().equals(code)) {
                selectedStatus = s;
                break;
            }
        }
        
        if (selectedStatus != null) {
            StausUser user = new StausUser();
            user.statusDetail(selectedStatus);
        } 
        else {
            System.out.println("NOT VALID CODE");
        }
        
        
        in.close();
    }
}
