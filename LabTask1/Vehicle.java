import java.lang.*;

public class Vehicle{
	private int id;
	private String brand;
	private float price;
	private String color;
	
	
	public Vehicle (){
	}
	
	public Vehicle(int id, String brand, float price, String color ){
		this.id= id;
		this.brand= brand;
		this.price= price;
		this.color= color;
		
		
		}
	
	
	
	
	public void setId(int id){
		this.id= id;
	}
	public int getId( ){
		return id;
	}
	
	public void setBrand(String brand){
		this.brand= brand;
	}
	public String getBrand( ){
		return brand;
	}
	
	public void setPrice(float price){
		this.price= price;
	}
	public float getPrice( ){
		return price;
	}
	
	
	public void setColor(String color){
		this.color= color;
	}
	public String getColor( ){
		return color;
	}
	
	public void show(){
	System.out.println("Id       :" + id);
	System.out.println("Brand    :" + brand );
	System.out.println("Price    :" + price );
	System.out.println("Color    :" + color );
	
	}
	
}
