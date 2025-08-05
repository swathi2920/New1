package June_15;

import org.testng.annotations.Test;

public class GroupsDemo 
{
  @Test(groups= {"smoke"})
  public void A()
  {
	  System.out.println("A ");
  }
  
  @Test(groups= {"smoke"})
  public void B()
  {
	  System.out.println("B ");
  }
  
  @Test(groups= {"Regression"})
  public void C()
  {
	  System.out.println("C ");
  }
  
  @Test(groups= {"Regression","functional"})
  public void D()
  {
	  System.out.println("D ");
  }
  
  @Test(groups= {"functional"})
  public void E()
  {
	  System.out.println("E ");
  }
}
