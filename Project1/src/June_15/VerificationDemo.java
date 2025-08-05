package June_15;

import org.testng.Assert;
import org.testng.annotations.Test;

public class VerificationDemo 
{
  @Test
  public void display() 
  {
	  String s1="java";
	  String s2="Java";
	  
	  if(s1.matches(s2))
	  {
		  System.out.println("matched...");
	  }
	  else
	  {
		  System.out.println("mismatched...");
	  }
	  System.out.println("done 1...");
  }
  
  @Test
  public void display2() 
  {
	  String s1="java";
	  String s2="Kava";
	  
	  Assert.assertEquals(s1, s2,"check values...");
	  
	  System.out.println("done.2..");
	  Assert.assertTrue(10 == 10);
	  Assert.assertFalse( 10>5 , "plz check the condition");
	  
  }
}
