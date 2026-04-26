package game.engine.lanes;

import java.util.ArrayList;
import java.util.PriorityQueue;

import game.engine.base.Wall;
import game.engine.titans.Titan;
import game.engine.weapons.Weapon;

public class Lane implements Comparable<Lane>{
	private final Wall laneWall;
	private int dangerLevel;
	private final PriorityQueue<Titan> titans;
	private final ArrayList<Weapon> weapons;	
	public Lane(Wall laneWall){
		titans=new PriorityQueue<Titan>();
		weapons=new ArrayList<Weapon>();
		this.laneWall=laneWall;
		this.dangerLevel=0;
	}

	public int getDangerLevel() {
		return dangerLevel;
	}

	public void setDangerLevel(int dangerLevel) {
		if (dangerLevel<0)
			this.dangerLevel=0;
		else
			this.dangerLevel = dangerLevel;
	}
	public Wall getLaneWall() {
		return laneWall;
	}

	public PriorityQueue<Titan> getTitans() {
		return titans;
	}

	public ArrayList<Weapon> getWeapons() {
		return weapons;
	}

	public int compareTo(Lane o){
		return this.dangerLevel-o.dangerLevel;
	}
	
	public void addTitan(Titan titan){
		this.titans.add(titan);
	}
	public void addWeapon(Weapon weapon){
		this.weapons.add(weapon);
	}
	public void moveLaneTitans(){
		PriorityQueue<Titan> p =new PriorityQueue<Titan>();
		while(this.titans.isEmpty()!= true){
			Titan x= this.titans.poll();
			if (x.hasReachedTarget()==false){
				x.move();
				
			}
			p.add(x);
		}
		while(p.isEmpty()!=true){
			this.titans.add(p.poll());
		}
		
	}

	 public int performLaneTitansAttacks(){
		int sum=0;
		 PriorityQueue<Titan> p =new PriorityQueue<Titan>();
		 while(this.titans.isEmpty()!= true){
			 Titan x= this.titans.poll();
			 if(x.hasReachedTarget()==true){
				sum=sum+ x.attack(laneWall);
			 }
			 p.add(x);
		 }
		 while(p.isEmpty()!=true){
				this.titans.add(p.poll());
			}
		 return sum;
	}
	 public int performLaneWeaponsAttacks(){
		 int sum=0;
		 for(int i=0;i<this.weapons.size();i++){
			 Weapon f=this.weapons.get(i);
			 sum=sum+f.turnAttack(getTitans());
		 }
		 return sum;
		 
	 }
	 public boolean isLaneLost(){
		return laneWall.isDefeated();
	 }
	 
	 public void updateLaneDangerLevel(){
	 int sum = 0;
	 PriorityQueue<Titan> p =new PriorityQueue<Titan>();
	 while(this.titans.isEmpty()!=true){
		 Titan x= this.titans.poll();
		 sum=sum+x.getDangerLevel();
		 p.add(x);
		 
	 }
	 while(p.isEmpty()!=true){
			this.titans.add(p.poll());
		}
         this.setDangerLevel(sum);
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
