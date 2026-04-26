package game.engine.weapons;

import java.util.PriorityQueue;

import game.engine.interfaces.Attacker;
import game.engine.titans.Titan;

public abstract class Weapon implements Attacker {
	private final int baseDamage;
	public int getBaseDamage() {
		return baseDamage;
	}
	public Weapon(int baseDamage){
		this.baseDamage=baseDamage;
	}
	
	@Override
	public int getDamage() {
		return this.getBaseDamage();
	}

	public abstract int turnAttack(PriorityQueue<Titan> laneTitans);
        
	
}
