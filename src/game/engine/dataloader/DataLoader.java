package game.engine.dataloader;


import game.engine.titans.TitanRegistry;
import game.engine.weapons.WeaponRegistry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

	public class DataLoader {
		private static final String TITANS_FILE_NAME="titans.csv";
		private static final String WEAPONS_FILE_NAME="weapons.csv";
	    public static HashMap<Integer, TitanRegistry> readTitanRegistry() throws IOException {
	        String csvFilePath = TITANS_FILE_NAME; // Replace with the actual CSV file path

	        HashMap<Integer, TitanRegistry> titanRegistryMap = new HashMap<>();

	        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
	            String line;
	            while ((line = br.readLine()) != null) {
	                String[] fields = line.split(",");
	                if (fields.length == 7) {
	                    int code = Integer.parseInt(fields[0].trim());
	                    int baseHealth= Integer.parseInt(fields[1].trim());
	                    int baseDamage= Integer.parseInt(fields[2].trim());
	                    int heightInMeters= Integer.parseInt(fields[3].trim());
	                    int speed= Integer.parseInt(fields[4].trim());
	                    int resourcesValue= Integer.parseInt(fields[5].trim());
	                    int dangerLevel= Integer.parseInt(fields[6].trim());
	           
	                    TitanRegistry titan = new TitanRegistry(code, baseHealth, baseDamage, heightInMeters, speed, resourcesValue,dangerLevel);
	                    titanRegistryMap.put(code, titan);
	                }
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return titanRegistryMap;
	    }
	    public static HashMap<Integer, WeaponRegistry> readWeaponRegistry() throws IOException {
	        String csvFilePath = WEAPONS_FILE_NAME; // Replace with the actual CSV file path

	        HashMap<Integer, WeaponRegistry> weaponRegistryMap = new HashMap<>();

	        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
	            String line;
	            while ((line = br.readLine()) != null) {
	                String[] fields = line.split(",");
	                if (fields.length == 4) {
	                	int code=Integer.parseInt(fields[0].trim());
	                	int price= Integer.parseInt(fields[1].trim());
	                	int damage=Integer.parseInt(fields[2].trim());
	                	String name=(fields[3].trim());
			                WeaponRegistry weapon = new WeaponRegistry(code, price, damage, name);
		                    weaponRegistryMap.put(code, weapon);
	                }
	                else if(fields.length == 6) {
	                	int code=Integer.parseInt(fields[0].trim());
	         
	                	int price= Integer.parseInt(fields[1].trim());
	                	int damage=Integer.parseInt(fields[2].trim());
	                	String name=(fields[3].trim());
	                	int maxRange= Integer.parseInt(fields[4].trim());
	                	int minRange= Integer.parseInt(fields[5].trim());
			                WeaponRegistry weapon = new WeaponRegistry(code, price, damage, name,maxRange,minRange);
		                    weaponRegistryMap.put(code, weapon);
	                	
	                }
	                else{
	                	int code=Integer.parseInt(fields[0].trim());
	                	int price= Integer.parseInt(fields[1].trim());
			                WeaponRegistry weapon = new WeaponRegistry(code, price);
		                    weaponRegistryMap.put(code, weapon);
	                }
	             
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return weaponRegistryMap;
	    }
	}