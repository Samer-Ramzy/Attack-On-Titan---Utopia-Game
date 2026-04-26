package game.engine.weapons.factory;

import game.engine.dataloader.DataLoader;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.weapons.WeaponRegistry;

import java.io.IOException;
import java.util.HashMap;

public class WeaponFactory {
	private final HashMap<Integer, WeaponRegistry> weaponShop;
	 
	public WeaponFactory() throws IOException{
		this.weaponShop=DataLoader.readWeaponRegistry();
	}

	public HashMap<Integer, WeaponRegistry> getWeaponShop() {
		return weaponShop;
	}
	public FactoryResponse buyWeapon(int resources, int weaponCode) throws InsufficientResourcesException{
		 int price= weaponShop.get(weaponCode).getPrice();
		 if(resources>=price){
			 return new FactoryResponse(weaponShop.get(weaponCode).buildWeapon(),resources-price);
		 }
		 else{
			 throw new InsufficientResourcesException(resources);
        }
	 }
	 public void addWeaponToShop(int code, int price){
		 WeaponRegistry w= new WeaponRegistry(code,price);
		 weaponShop.put(code, w);
	 }
	 public void addWeaponToShop(int code, int price, int damage, String name){
		 WeaponRegistry w= new WeaponRegistry(code,price,damage,name);
		 weaponShop.put(code, w);
	 }
	 public void addWeaponToShop(int code, int price, int damage, String name, int minRange,int maxRange){
		 WeaponRegistry w= new WeaponRegistry(code,price,damage,name,minRange,maxRange);
		 weaponShop.put(code, w);
	 }
	 
}
