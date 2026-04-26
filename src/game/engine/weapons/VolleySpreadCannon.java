package game.engine.weapons;

import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class VolleySpreadCannon extends Weapon{
	public static final int WEAPON_CODE=3;
	private final int minRange;
	private final int maxRange;
	public VolleySpreadCannon(int baseDamage, int minRange, int maxRange){
		super(baseDamage);
		this.minRange=minRange;
		this.maxRange=maxRange;
		
	}
	public int getMinRange() {
		return minRange;
	}
	public int getMaxRange() {
		return maxRange;
	}
	@Override
	public int turnAttack(PriorityQueue<Titan> laneTitans) {
		int sumofresources=0;
		PriorityQueue<Titan> pq =new PriorityQueue<Titan>();
		while(laneTitans.isEmpty()!=true ){
			Titan x= laneTitans.poll();
			if(x.getDistance()>= getMinRange() &&x.getDistance() <= getMaxRange()){
			sumofresources= sumofresources+x.takeDamage(getDamage());
			if(x.isDefeated()==false){
				pq.add(x);
			}}
			else
			{
				pq.add(x);
		}}
			
			while(pq.isEmpty()!=true){
				laneTitans.add(pq.poll());
			}
		return sumofresources;		
	}
	}
	

