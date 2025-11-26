package org.Exception;

public class StudentInvalidDataException extends  RuntimeException
{
     private String exception;
     
     public StudentInvalidDataException() {}

	public StudentInvalidDataException(String exception) 
	{
		
		this.exception = exception;
	}

	public String getException() 
	{
		return exception;
	}

	public void setException(String exception) 
	{
		this.exception = exception;
	}

	@Override
	public String toString() 
	{
		return "StudentInvalidDataException [exception=" + exception + "]";
	}
	
	
	
	
     
     
}
