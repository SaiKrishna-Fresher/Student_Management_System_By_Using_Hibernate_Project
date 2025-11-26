package org;

import java.util.Scanner;

import org.Service.StudentService;

/**
 * Hello world!
 *
 */
    public class App 
   {
    	 public static void main( String[] args )
    	 {
    	    	
    		 Scanner scanner = new Scanner(System.in);
 	    	
 	    	StudentService studentService = new StudentService();
 	    	
 	        System.out.println( "Choose Options"
 	        		                       + "\n Enter 1 For Student Registration."
 	        		                       + "\n Enter 2 For Update Student EmailId."
 	        		                       + "\n Enter 3 For To Display Wanted Record From the Table."
 	        		                       + "\n Enter 4 For Delete Particular Record From Table"
 	        		                       + "\n Enter 5 For Update Student EmailId by using Mobile Numbetr"
 	        		                       + "\n Enter 6 for Update Student Percentage by using stream"
 	        		                       + "\n Enter 7 for Update Student Percentage by using emailId"
 	        		                       + "\n Enter 8 for delete Student  by using percentge"
 	        		                       + "\n Enter 9 for select Student Details by using mobileNumber"
 	        		                       + "\n Enter 10 for select Student Details by using gender"
 	        		                       + "\n Enter 11 for select Student Details By Using Gender Or Name Or Stream Or Degree Or EmailId Or Address" );
 	        switch (scanner.nextInt()) 
 	       {
 			case 1: studentService.studentRegistration();
 			break;
 			
 			case 2: studentService.updateStudentEmailidByUsingStudentId();
 		    break;
 		    
 			case 3: studentService.displayStudentRecordByUsingStudentId();
 			break;
 		    
 	        case 4: studentService.deleteStudentRecordByUsingStudentId();
 			break;
 			
 	       case 5: studentService.updateStudentEmailIdByUsingMobileNumber();
			break;
			
 	      case 6: studentService.updateStudentPercentageByUsingSteam();
			break;
			
 	     case 7: studentService.updateStudentPercentageByUsingEmailId();
			break;
			
 	    case 8: studentService.deleteStudentByUsingPercentage();
		break;
		
 	   case 9: studentService.selectStudentDetailsByUsingMobileNumber();;
		 break;
		 
 	  case 10: studentService.selectStudentdetailsByUsingGender();;
		 break;
		 
 	 case 11: studentService.selectStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrEmailIdOtAddress();;
	 break;

 			default:
 				
 					System.out.println(" REQUEST DENIED \n Try Again");
 				break;
 	    }
    				
    	    
    	}
   }

  

