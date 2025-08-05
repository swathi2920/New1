package June_15;

import org.testng.annotations.Test;

public class ParallelDemo 
{
  @Test(groups= {"Regression"})
  public void A()
  {
	 long id=  Thread.currentThread().getId();
	  System.out.println("A --"+id);
  }
  
  @Test(groups= {"Regression"})
  public void B()
  {
	  long id=  Thread.currentThread().getId();
	  System.out.println("B --"+id);
  }
  
  @Test(groups= {"Regression"})
  public void C()
  {
	  long id=  Thread.currentThread().getId();
	  System.out.println("C --"+id);
  }
  
  @Test(groups= {"Regression"})
  public void D()
  {
	  long id=  Thread.currentThread().getId();
	  System.out.println("D --"+id);
  }
  
  @Test(groups= {"Regression"})
  public void E()
  {
	  long id=  Thread.currentThread().getId();
	  System.out.println("E --"+id);
  }
}
