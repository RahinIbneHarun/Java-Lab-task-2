import java.lang.*;

public class Main{
   public static void main (String[] args){
	Vehicle v1=new Vehicle();
	v1.setId(2345);
	v1.setBrand("Ford");
	v1.setPrice(2000);
	v1.setColor("Red");
	
	System.out.println("ID    :"+v1.getId());
	System.out.println("Brand :"+v1.getBrand());
	System.out.println("Price :"+v1.getPrice());
	System.out.println("Color :"+v1.getColor());
	
		System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
	
	
	Vehicle v2=new Vehicle();
	v2.setId(6789);
	v2.setBrand("Tesla");
	v2.setPrice(56000);
	v2.setColor("Black");
	
	
	System.out.println("ID    :"+v2.getId());
	System.out.println("Brand :"+v2.getBrand());
	System.out.println("Price :"+v2.getPrice());
	System.out.println("Color :"+v2.getColor());
	    
		System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
		
	Vehicle v2=new Vehicle();
	v3.setId(6789);
	v3.setBrand("tOYOTA");
	v3.setPrice(456789);
	v3.setColor("Black");
	
	
	System.out.println("ID    :"+v3.getId());
	System.out.println("Brand :"+v3.getBrand());
	System.out.println("Price :"+v3.getPrice());
	System.out.println("Color :"+v3.getColor());
		
		
	
	
	v1.show();
	v2.show();
	v3.show();
	
   }
} 