package game.engine.weapons;

import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class SniperCannon extends Weapon{
	public static final int WEAPON_CODE=2;
	public SniperCannon(int baseDamage){
		super(baseDamage);

	}
	@Override
	public int turnAttack(PriorityQueue<Titan> laneTitans) {
		int resources=0;
		PriorityQueue<Titan> pq =new PriorityQueue<Titan>();
		if (laneTitans.isEmpty()!=true){ 
			Titan x= laneTitans.poll();
			resources= x.takeDamage(getDamage());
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
		return resources;		
	}
	}


