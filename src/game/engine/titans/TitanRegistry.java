package game.engine.titans;

public class TitanRegistry {
private final int code;
private int baseHealth;
private int baseDamage;
private int heightInMeters;
private int speed;
private int resourcesValue;
private int dangerLevel;
public TitanRegistry(int code, int baseHealth, int baseDamage, int heightInMeters,
int speed, int resourcesValue, int dangerLevel){
	this.code=code;
	this.baseHealth=baseHealth;
	this.baseDamage=baseDamage;
	this.heightInMeters=heightInMeters;
	this.speed=speed;
	this.resourcesValue=resourcesValue;
	this.dangerLevel=dangerLevel;
}
public int getCode() {
	return code;
}
public int getBaseHealth() {
	return baseHealth;
}
public int getBaseDamage() {
	return baseDamage;
}
public int getHeightInMeters() {
	return heightInMeters;
}
public int getSpeed() {
	return speed;
}
public int getResourcesValue() {
	return resourcesValue;
}
public int getDangerLevel() {
	return dangerLevel;
 }
public Titan spawnTitan(int distanceFromBase){
	if (this.getCode()==1){
		Titan z = new PureTitan(this.getBaseHealth(),this.getBaseDamage(),this.getHeightInMeters(),distanceFromBase,this.getSpeed(),this.getResourcesValue(),this.getDangerLevel());
		return z;
	}else if (this.getCode()==2){
		Titan z = new AbnormalTitan(this.getBaseHealth(),this.getBaseDamage(),this.getHeightInMeters(),distanceFromBase,this.getSpeed(),this.getResourcesValue(),this.getDangerLevel());
		return z;
	}else if (this.getCode()==3){
		Titan z = new ArmoredTitan(this.getBaseHealth(),this.getBaseDamage(),this.getHeightInMeters(),distanceFromBase,this.getSpeed(),this.getResourcesValue(),this.getDangerLevel());
		return z;
	}else if(this.getCode()==4){
		Titan z = new ColossalTitan(this.getBaseHealth(),this.getBaseDamage(),this.getHeightInMeters(),distanceFromBase,this.getSpeed(),this.getResourcesValue(),this.getDangerLevel());
		return z;
	}
	else{
		return null;
	}
	
	
}
}
