package game.engine.weapons;

import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class PiercingCannon extends Weapon {
	public static final int WEAPON_CODE=1; 
	public PiercingCannon(int baseDamage){
		super(baseDamage);
	}
	@Override
	public int getDamage() {
		
		return super.getBaseDamage();
	}
	@Override
	public int turnAttack(PriorityQueue<Titan> laneTitans) {
		int sumofresources=0;
		PriorityQueue<Titan> pq =new PriorityQueue<Titan>();
		for(int i=0;i<5 && laneTitans.isEmpty()!=true ;i++){
			Titan x= laneTitans.poll();
			sumofresources= sumofresources+x.takeDamage(getDamage());
			if(x.isDefeated()==false){
				pq.add(x);
			}
		}
			while(laneTitans.isEmpty()!=true){
				pq.add(laneTitans.poll());
			}
			while(pq.isEmpty()!=true){
				laneTitans.add(pq.poll());
			}
		return sumofresources;		
	}
}
