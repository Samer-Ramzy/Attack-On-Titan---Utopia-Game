package game.engine.interfaces;

public interface Attacker  {
	int getDamage();
	
	
  public default int attack(Attackee target){
	return target.takeDamage(getDamage());
  }
}
