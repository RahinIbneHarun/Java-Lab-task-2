import java.lang.*;

public class Blood{
	private int id;
	private String name;
	private float litter;
	private String group;
	
	public Blood (){
	}
	
	public Blood (int id, String name, float litter, String group ){
		this.id= id;
		this.name= name;
		this.litter= litter;
		this.group= group;
		
		
		}
	
	
	public void setId(int id){
		this.id= id;
	}
	public int getId( ){
		return id;
	}
	
	public void setName(String name ){
		this.name= name;
	}
	public String getName( ){
		return name;
	}
	
	public void setLitter(float litter){
		this.litter= litter;
	}
	public float getLitter( ){
		return litter;
	}
	
	
	public void setGroup(String group){
		this.group= group;
	}
	public String getGroup( ){
		return group;
	}
	
	public void show(){
	System.out.println("Id       :" + id);
	System.out.println("Name    :" +  name);
	System.out.println("Litter   :" + litter );
	System.out.println("Color    :" + group );
	
	}
}
