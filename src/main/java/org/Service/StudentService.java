package org.Service;

import java.sql.Date;
import java.util.Scanner;

import org.Exception.StudentInvalidDataException;
import org.dao.StudentDAO;
import org.entity.StudentDetails;

public class StudentService 
{
	Scanner scanner = new Scanner(System.in);
	StudentDAO studentDAO = new StudentDAO();
	
	public void studentRegistration() 
	{
		StudentDetails studentDetails = new StudentDetails();
		
		
		/*NAME VALIDATION*/
	     
	        System.out.println("Enter Student Name");
			String stuname = scanner.next();
			
	    	
	        boolean isValid=true;
			for(int i=0;i<=stuname.length()-1;i++)
			{
	            char ch=stuname.charAt(i);

				if(!((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') ||(ch==' ')))
				{
					isValid=false;
				}

			}
			
			if(isValid)
			{
				studentDetails.setStudentName(stuname);
			}
			else
			{
			    throw new StudentInvalidDataException("Invalid Name You Are Entered");
			}
			
			//Age Validation
			System.out.println("Enter Student Age");
			int stuage = scanner.nextInt();
			
			studentDetails.setStudentAge(stuage);
			
        //EMAIL VALIDATION
			
			System.out.println("Enter Student Emailid");
	    	String stuemailid = scanner.next();
		    	 
	
		    	if (!((stuemailid.endsWith("@gmail.com") || stuemailid.endsWith("@email.com")) && (stuemailid.charAt(0)>='a' && stuemailid.charAt(0)<='z'))) 
		    	{
		    		
		    		throw new StudentInvalidDataException("Invalid EmailId");
				}
		    	else
		    	{
		    		studentDetails.setStudentEmailId(stuemailid);
		    	}
		    	
		  //GENDER VALIDATION
			    	
			    	
		System.out.println("Enter Student Gender");
		String stugender = scanner.next();
					
	   if (stugender.equalsIgnoreCase("Male") || stugender.equalsIgnoreCase("Female") || stugender.equalsIgnoreCase("Others")) 
		{
			 studentDetails.setStudentGender(stugender);
		} 
		else 
		{
		      throw new StudentInvalidDataException("Invalid Gender You Entered");
		}
					  
		//PASSWORD VALIDATION
					  
		System.out.println("Enter Student Password");
		String stupassword = scanner.next();
						
	   boolean isPasswordValid=true;
						
	  if (stupassword.length()==4) 
	 {
		for (int i = 0; i < stupassword.length()-1; i++) 
		{
		  if (!(stupassword.charAt(0)>='A' && stupassword.charAt(0)<='Z')) 
			{
				isPasswordValid=false;
			}
		else if(!(stupassword.charAt(1)=='@' || stupassword.charAt(1)=='$' || stupassword.charAt(1)=='_'))
		{
			isPasswordValid=false;
		}
	else if(!(stupassword.charAt(2)>='a' && stupassword.charAt(2)<='z'))
		{
			isPasswordValid=false;
		}
	else
		{
		if (!(stupassword.charAt(3)>='0' && stupassword.charAt(3)<='9')) 
		{
			isPasswordValid=false;
		}
		}
								
	}
							
		if (isPasswordValid) 
		{
			studentDetails.setStudentPassword(stupassword);
		} 
		else 
		{
		     throw new StudentInvalidDataException("InValid Password You Entered");
		}
		}
		else
		{
			throw new StudentInvalidDataException("InValid Password Length.It Must be Exactly In 4 Characters");
		}
						
		//Mobile validation
	  System.out.println("Enter Student Mobile Number");
		long studentMobileNumber = scanner.nextLong();
		
			if (!(studentMobileNumber>=6000000000l && studentMobileNumber<=9999999999l)) 
	    	{
	    		throw new StudentInvalidDataException("Invalid Mobile Number");
				
			}
          else 
          {
          	studentDetails.setStudentMobileNumber(studentMobileNumber);
			}
						
						
							
		//YEAR OF PASSED OUT VALIDATION/	
							
		System.out.println("Enter Student Y.O.Passedout");
		String studentYOP = scanner.next();
							
		boolean yopValid=true;
     for (int i = 0; i < studentYOP .length()-1; i++) 
	{
		char ch=studentYOP .charAt(i);
	if (!((ch>='0' && ch<='9')||ch=='-'||ch=='/' )) 
	{
	 yopValid=false;
	} 
								
	}
	if (yopValid) 
	{
	    studentDetails.setYearOfPass(Date.valueOf(studentYOP ));
	} 
	else 
	{
	     throw new StudentInvalidDataException("Invalid Year Of PassedOut");
	}
	
	//DATE OF BIRTH VALIDATION/
	
	System.out.println("Enter Student Date Of Birth");
	String studentDOB = scanner.next();
	
	boolean dobValid=true;
	for (int i = 0; i < studentDOB.length()-1; i++) 
	{
		char ch=studentDOB.charAt(i);
		if (!((ch>='0' && ch<='9')||ch=='-' ||ch=='/')) 
		{
			dobValid=false;
		} 
		
	}
	if (dobValid) 
	{
         studentDetails.setDateOfBirth(Date.valueOf(studentDOB));
	} 
	else 
	{
         throw new StudentInvalidDataException("Invalid Date Of Birth");
	}
	
	System.out.println("Enter Student Stream");
	String stustream= scanner.next();
	
	studentDetails.setStream(stustream);
	
	
	System.out.println("Enter Student Degree");
	String studegree = scanner.next();
	
	studentDetails.setDegree(studegree);
	
	System.out.println("Enter Student Percentage");
	double stupercentage = scanner.nextDouble();

	
    studentDetails.setPercentage(stupercentage); 

	
	System.out.println("Enter Student Address");
	String stuaddress = scanner.next();
	
	studentDetails.setAddress(stuaddress);
	
	/*Call the method from DAO */
	studentDAO.insertStudentDetails(studentDetails);
	
	}
    
	public void updateStudentEmailidByUsingStudentId() 
	{
		
		System.out.println("Enter Student Id");
		int id=scanner.nextInt();
		System.out.println("Enter Student Emailid");
		String newemailid=scanner.next();
		System.out.println("Re-Enter Student Emailid For Confirmation");
		String confirmemailid=scanner.next();
		
		
		if (newemailid.equals(confirmemailid)) 
		{
			studentDAO.updateEmailidByUsingStudentId(id, confirmemailid);
		} 
		else 
		{
            System.out.println("Invalid Emailid");
		}
      
	}
	
	public void displayStudentRecordByUsingStudentId() 
	{
		
		System.out.println("Enter Student Id");
		int id=scanner.nextInt();
		
		studentDAO.selectStudentRecordByUsingStudentId(id);

	}
	
	public void deleteStudentRecordByUsingStudentId() 
	{
		System.out.println("Enter Id To Delete Particular Record From the Table");
		int id =scanner.nextInt();
		
		studentDAO.deleteStudentRecordByUsingStudentId(id);

	}

	public void updateStudentEmailIdByUsingMobileNumber()
	{
		System.out.println("enter the emailId");
		String emailId = scanner.next();
		System.out.println("enter the mobile number");
		long mb=scanner.nextLong();
		studentDAO.updateStudentEmailIdByUsingMobileNumber(emailId, mb);
	}
	
	public void updateStudentPercentageByUsingSteam()
	{
		System.out.println("enter the percentage");
		double percentage=scanner.nextDouble();
		System.out.println("enter the stream");
		String stream=scanner.next();
		studentDAO.updateStudentPercentageByUsingSteam(percentage, stream);
	}
	
	public void updateStudentPercentageByUsingEmailId()
	{
		System.out.println("enter the percentage");
		double percentage=scanner.nextDouble();
		System.out.println("enter the emailId");
		String emailId=scanner.next();
		studentDAO.updateStudentPercentageByUsingEmailId(percentage, emailId);
	}
	
	public void deleteStudentByUsingPercentage()
	{
		System.out.println("enter the percentage");
		double per=scanner.nextDouble();
		studentDAO.deleteStudentByUsingPercentage(per);
		
	}
	
	public void selectStudentDetailsByUsingMobileNumber()
	{
		System.out.println("enter the mobile number");
		long mb=scanner.nextLong();
		studentDAO.selectStudentDetailsByUsingMobileNumber(mb);
		
	}
	
	public void selectStudentdetailsByUsingGender()
	{
		System.out.println("enter the gender");
		String gender=scanner.next();
		studentDAO.selectStudentdetailsByUsingGender(gender);
	}
	
	public void selectStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrEmailIdOtAddress()
	{
		System.out.println("enter gender/name/stream/degree/emailid/address");
		String input=scanner.next();
		studentDAO.selectStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrEmailIdOtAddress(input);
	}


}
