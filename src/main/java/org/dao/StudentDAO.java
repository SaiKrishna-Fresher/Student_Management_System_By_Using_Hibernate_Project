package org.dao;

import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.entity.StudentDetails;

import antlr.collections.List;

public class StudentDAO 
{
    public void insertStudentDetails(StudentDetails studentDetails)
    {
       //1.load the persistence.xml file
    	EntityManagerFactory entityManagerFactory
    	=Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
    	
    	//2.establish the connection
    	//3.create the platform
    	EntityManager entityManager=entityManagerFactory.createEntityManager();
    	
    	//4.Begin Transaction
    	EntityTransaction entityTransaction=entityManager.getTransaction();
    	entityTransaction.begin();
    	
    	//5.Perform the operation -> insert,update,delete,select
    	
    	        
        entityManager.persist(studentDetails);
        System.out.println("data inserted successfully");
        
    	
    	//6.commit the transaction
    	entityTransaction.commit();
    }
    
    public void updateEmailidByUsingStudentId(int id,String emailid) 
	{
		
		EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		//Selection Operation
		
		 StudentDetails studentDetails =
				 entityManager.find(StudentDetails.class, id);
		 
		   if (studentDetails!=null) 
		   {
			   //OVER RIDING THE EMAIL ID IN THE OBJECT/
			   
			   studentDetails.setStudentEmailId(emailid);
			   
			   //MAPPING UPDATE OPERATION IN TABLE/
			   
			   entityManager.merge(studentDetails);
			   
			   System.out.println("Student Emailid Updated Successfully");
		   } 
		   else 
		   {
                System.out.println("Data Not Found");
		   }
		   
		   transaction.commit();

	}
    
    public void selectStudentRecordByUsingStudentId(int id) 
	{
		EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		//Selection Operation/
		
		StudentDetails studentDetails =
				 entityManager.find(StudentDetails.class, id);
		

		if (studentDetails !=null) 
		{
			System.out.println(studentDetails.getStudentName());
			System.out.println(studentDetails.getStudentAge());
			System.out.println(studentDetails.getStudentEmailId());
			System.out.println(studentDetails.getStream());
			System.out.println(studentDetails.getDegree());
		} 
		else 
		{
            System.out.println("No Data Found");
		}

	}
    
    public void deleteStudentRecordByUsingStudentId(int id) 
	{
		
		EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		//Selection Operation/
		
		StudentDetails studentDetails =
				 entityManager.find(StudentDetails.class, id);
		
		if (studentDetails !=null) 
		{
			//remove() is Used to map the deletion operation in database/
			
			entityManager.remove(studentDetails);
			
			System.out.println("Student Record Deleted Successfully");
		} 
		else 
		{
			System.out.println("No Data Found");
		}
		
		transaction.commit();
	}
    
    public void updateStudentEmailIdByUsingMobileNumber(String emailId,long mb)
    {
    	//update
    	String update=
    	"update StudentDetails student set student.studentEmailId= '"+emailId + "' where student.studentMobileNumber="+mb;
    	EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		//Convert the jpql to sql
		    Query query=entityManager.createQuery(update);
		 //Execute write operation query in database by using executeUpdate() method
		    int result =query.executeUpdate();
		    if(result!=0)
		    	System.out.println("emialid updated");
		    else
		    	System.out.println("data not found");
		    transaction.commit();
    	}
    
    public void updateStudentPercentageByUsingSteam(double percentage,String stream) 
    {
    	  String update=
    	"update StudentDetails student set student.percentage=?1 where student.stream=?2";
    	  EntityManagerFactory entityManagerFactory=
  				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
  		
  		EntityManager entityManager =
  				entityManagerFactory.createEntityManager();
  		
  		EntityTransaction transaction =
  				entityManager.getTransaction();
  		transaction.begin();
  		
  	    //Convert the jpql to sql
	    Query query=entityManager.createQuery(update);
	    
	    // Set the values to position of parameter
	    query.setParameter(1, percentage);
	    query.setParameter(2, stream);
	    
	    int result=query.executeUpdate();
	    if(result!=0)
	    	System.out.println("percentage updated successfully..");
	    else
	    	System.out.println("data not found..");
	    
	    transaction.commit();
	}
    
    public void updateStudentPercentageByUsingEmailId(double percentage,String emailId)
    {
    	String update="update StudentDetails student set student.percentage=:percentage where student.studentEmailId=:emailId";
    	  EntityManagerFactory entityManagerFactory=
    				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
    		
    		EntityManager entityManager =
    				entityManagerFactory.createEntityManager();
    		
    		EntityTransaction transaction =
    				entityManager.getTransaction();
    		transaction.begin();
    		
    	    //Convert the jpql to sql
  	    Query query=entityManager.createQuery(update);
  	    
  	// Set the values to position of parameter
	    query.setParameter("percentage",percentage );
	    query.setParameter("emailId",emailId );
	    
	    
	    int result=query.executeUpdate();
	    if(result!=0)
	    	System.out.println("percentage updated successfully..");
	    else
	    	System.out.println("data not found..");
	    
	    transaction.commit();
    }
    
    
    public void deleteStudentByUsingPercentage(double percentage)
    {
    	String delete="delete from StudentDetails student where student.percentage<:percentage";
    	EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
	    //Convert the jpql to sql
	    Query query=entityManager.createQuery(delete);
	    
	    query.setParameter("percentage",percentage );
	    
	    int result=query.executeUpdate();
	    if(result!=0)
	    	System.out.println("student deleted successfully..");
	    else
	    	System.out.println("data not found..");
	    
	    transaction.commit();
	    
    }
    
    public void selectStudentDetailsByUsingMobileNumber(long mb)
    {
    	String select="select student from StudentDetails student where student.studentMobileNumber=?1";
    	EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		 //Convert the jpql to sql
	    Query query=entityManager.createQuery(select);
	    
	    query.setParameter(1,mb);
	    try 
	    {
	    	StudentDetails studentDetails=(StudentDetails) query.getSingleResult();
		    System.out.println("student name    :"+studentDetails.getStudentName());
		    System.out.println("student emailid :"+studentDetails.getStudentEmailId());
	    }
	    catch (Exception e) {
			System.out.println("no data found");
		}
	    
	    transaction.commit();
	    
    }
    
    //write a prg to print the details of student by using gender
    
    public void selectStudentdetailsByUsingGender(String gender)
    {
    	String select="select student from StudentDetails student where student.studentGender=?1";
    	EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		 //Convert the jpql to sql
	    Query query=entityManager.createQuery(select);
	    
	    query.setParameter(1, gender);
	    
	    
	    ArrayList<StudentDetails> studentdetails=  (ArrayList<StudentDetails>) query.getResultList();
	   for(StudentDetails s : studentdetails)
	   {
		   System.out.println("student name     :"+s.getStudentName());
		    System.out.println("student emailid :"+s.getStudentEmailId());
	   }
	  
	   
    }
    
    public void selectStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrEmailIdOtAddress(String input)
    {
    	String select="select student from StudentDetails student where student.studentGender=?1 or student.studentName=?2 "
    			+ " or student.stream=?3 or student.degree=?4 or student.studentEmailId=?5 or student.address=?6";
    	EntityManagerFactory entityManagerFactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager =
				entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction =
				entityManager.getTransaction();
		transaction.begin();
		
		 //Convert the jpql to sql
	    Query query=entityManager.createQuery(select);
	    
	    query.setParameter(1, input);
	    query.setParameter(2, input);
	    query.setParameter(3, input);
	    query.setParameter(4, input);
	    query.setParameter(5, input);
	    query.setParameter(6, input);
	    
	    ArrayList<StudentDetails> studentdetails=  (ArrayList<StudentDetails>) query.getResultList();
		   for(StudentDetails s : studentdetails)
		   {
			   System.out.println("student name     :"+s.getStudentName());
			    System.out.println("student emailid :"+s.getStudentEmailId());
			    System.out.println("student address :"+s.getAddress());
		   }
    }

}
