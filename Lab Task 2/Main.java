import java.lang.*;

public class Main{
   public static void main (String[] args){
	Blood b1=new Blood();
	b1.setId(315);
	b1.setName("rakib");
	b1.setLitter(0.8F);
	b1.setGroup("O+");
	
	
	
	
	
	System.out.println("ID    :"+b1.getId());
	System.out.println("Name  :"+b1.getName());
	System.out.println("Litter :"+b1.getLitter());
	System.out.println("Group :"+b1.getGroup());
	
		System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
	
	
	Blood b2=new Blood();
	b2.setId(385);
	b2.setName("rahin");
	b2.setLitter(1.0F);
	b2.setGroup("O+");
	
	
	System.out.println("ID    :"+b2.getId());
	System.out.println("Name  :"+b2.getName());
	System.out.println("Litter :"+b2.getLitter());
	System.out.println("Group :"+b2.getGroup());
	
	
	    System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
		
		
	Blood b3=new Blood();
	b3.setId(385);
	b3.setName("TARIN");
	b3.setLitter(0.80F);
	b3.setGroup("O+");
	
	
	System.out.println("ID    :"+b3.getId());
	System.out.println("Name  :"+b3.getName());
	System.out.println("Litter :"+b3.getLitter());
	System.out.println("Group :"+b3.getGroup());	
	
	
	b1.show();
	b2.show();
	b3.show();
   }
} 