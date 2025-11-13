import java.lang.*;

public class Main{
   public static void main (String[] args){
	Fish f1=new Fish();
	f1.setId(6743);
	f1.setName("Ilish");
	f1.setPrice(200);
	f1.setWeight(234);
	f1.setPice(8);
	
	
		
	

	System.out.println("ID        :"+f1.getId());
	System.out.println("Name :"+f1.getName());
	System.out.println("Price :"+f1.getPrice());
	System.out.println("Wight :"+f1.getWeight());
	System.out.println("Pice :"+f1.getPice());
	
	System.out.println("//////////////////////////");
	System.out.println("//////////////////////////");
	
	
 Fish f2=new Fish();
	f2.setId(6743);
	f2.setName("katla");
	f2.setPrice(200);
	f2.setWeight(56);
	f2.setPice(3);
	
	
		
	

	System.out.println("ID    :"+f2.getId());
	System.out.println("Name :"+f2.getName());
	System.out.println("Price :"+f2.getPrice());
	System.out.println("Wight  :"+f2.getWeight());
	System.out.println("Pice :"+f2.getPice());
	
	
	System.out.println("//////////////////////////");
	System.out.println("//////////////////////////");
	
    Fish f3=new Fish();
	f3.setId(6743);
	f3.setName("Shrimp");
	f3.setPrice(200);
	f3.setWeight(2);
	f3.setPice(78);
	
	
		
	

	System.out.println("ID         :"+f3.getId());
	System.out.println("Name       :"+f3.getName());
	System.out.println("Price      :"+f3.getPrice());
	System.out.println("Wight      :"+f3.getWeight());
	System.out.println("Pice       :"+f3.getPice());
	
	f1.show();
	f2.show();
	f3.show();
   }
} 