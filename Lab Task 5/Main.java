import java.lang.*;

public class Main{
   public static void main (String[] args){
	Book b1=new Book();
	b1.setId(2901);
	b1.setName("AI");
	b1.setPrice(200);
	b1.setPage(800);

	System.out.println("ID    :"+b1.getId());
	System.out.println("Name  :"+b1.getName());
	System.out.println("Price :"+b1.getPrice());
	System.out.println("Pice  :"+b1.getPage());
	
	System.out.println("//////////////////////////");
	System.out.println("//////////////////////////");
	
	
    Book b2=new Book();
	b2.setId(2901);
	b2.setName("Toc");
	b2.setPrice(200);
	b2.setPage(67);
	
		
	

	System.out.println("ID           :"+b2.getId());
	System.out.println("Name         :"+b2.getName());
	System.out.println("Price        :"+b2.getPrice());
	System.out.println("Pice         :"+b2.getPage());
	
	
	    System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
	
    Book b3=new Book();
	b3.setId(7801);
	b3.setName("Algorithm");
	b3.setPrice(200);
	b3.setPage(1000);
	
	
		
	

	System.out.println("ID           :"+b3.getId());
	System.out.println("Name         :"+b3.getName());
	System.out.println("Price        :"+b3.getPrice());
	System.out.println("Pice         :"+b3.getPage());
	
	b1.show();
	b2.show();
	b3.show();
	
	
   }
} 