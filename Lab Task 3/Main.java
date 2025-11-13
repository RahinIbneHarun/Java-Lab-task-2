import java.lang.*;

public class Main{
   public static void main (String[] args){
	Ticket t1=new Ticket();
	t1.setId(6743);
	t1.setName("Ford");
	t1.setPrice(2000);
	t1.setSeatNum("er456");
	t1.setTime("Friday");
	
	
	
	
	System.out.println("ID    :"+t1.getId());
	System.out.println("Name :"+t1.getName());
	System.out.println("Price :"+t1.getPrice());
	System.out.println("Seat Number :"+t1.getSeatNum());
	System.out.println("Time :"+t1.getTime());
	
		System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
	
	
	Ticket t2=new Ticket();
	t2.setId(4322);
	t2.setName("hap");
	t2.setPrice(2000);
	t2.setSeatNum("ds406");
	t2.setTime("Todayday");
	
	
		System.out.println("ID    :"+t2.getId());
	System.out.println("Name :"+t2.getName());
	System.out.println("Price :"+t2.getPrice());
	System.out.println("Seat Number :" +t2.getSeatNum());
	System.out.println("Time :"+t2.getTime());
	
	
	System.out.println("//////////////////////////");
	    System.out.println("//////////////////////////");
	
	Ticket t3=new Ticket();
	t3.setId(9090);
	t3.setName("lima");
	t3.setPrice(340);
	t3.setSeatNum("ar545");
	t3.setTime("sunday");
	
	
	System.out.println("ID           :"+t3.getId());
	System.out.println("Name         :"+t3.getName());
	System.out.println("Price        :"+t3.getPrice());
	System.out.println("Seat Number  :" +t3.getSeatNum());
	System.out.println("Time         :"+t3.getTime());
	
	t1.show();
	t2.show();
	t3.show();
   }
 } 