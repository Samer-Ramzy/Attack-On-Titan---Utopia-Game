package game.engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

import game.engine.base.Wall;
import game.engine.dataloader.DataLoader;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.Titan;
import game.engine.titans.TitanRegistry;
import game.engine.weapons.Weapon;
import game.engine.weapons.WeaponRegistry;
import game.engine.weapons.factory.FactoryResponse;
import game.engine.weapons.factory.WeaponFactory;

public class Battle {
	private static final int[][] PHASES_APPROACHING_TITANS={{1,1,1,2,1,3,4},{2,2,2,1,3,3,4},{4,4,4,4,4,4,4}};
	private static final int WALL_BASE_HEALTH=10000;
	private int numberOfTurns;
	private int resourcesGathered;
	private BattlePhase battlePhase;
	private int numberOfTitansPerTurn;
	private int score;
	private int titanSpawnDistance;
	private final WeaponFactory weaponFactory;
	private final HashMap<Integer, TitanRegistry> titansArchives;
	private final ArrayList<Titan> approachingTitans;
	private final PriorityQueue<Lane> lanes;
	private final ArrayList<Lane> originalLanes;
	public Battle(int numberOfTurns, int score, int titanSpawnDistance, int initialNumOfLanes,
			int initialResourcesPerLane) throws IOException{
		this.numberOfTurns=numberOfTurns;
		this.score=score;
		this.titanSpawnDistance=titanSpawnDistance;
		this.resourcesGathered=initialNumOfLanes * initialResourcesPerLane;
		this.battlePhase=BattlePhase.EARLY;
		this.numberOfTitansPerTurn=1;
		this.titansArchives=DataLoader.readTitanRegistry();
		this.weaponFactory=new WeaponFactory();
		this.approachingTitans= new ArrayList<Titan>();
		this.lanes= new PriorityQueue<Lane>();
		this.originalLanes= new ArrayList<Lane>();
		initializeLanes(initialNumOfLanes);
	}
	private void initializeLanes(int numOfLanes){
		for(int i=0;i<numOfLanes;i++){
			Lane lane=new Lane(new Wall(WALL_BASE_HEALTH));
			lanes.add(lane);
			originalLanes.add(lane);
		}
	}
	public int getNumberOfTurns() {
		return numberOfTurns;
	}
	public void setNumberOfTurns(int numberOfTurns) {
		this.numberOfTurns = numberOfTurns;
	}
	public int getResourcesGathered() {
		return resourcesGathered;
	}
	public void setResourcesGathered(int resourcesGathered) {
		this.resourcesGathered = resourcesGathered;
	}
	public BattlePhase getBattlePhase() {
		return battlePhase;
	}
	public void setBattlePhase(BattlePhase battlePhase) {
		this.battlePhase = battlePhase;
	}
	public int getNumberOfTitansPerTurn() {
		return numberOfTitansPerTurn;
	}
	public void setNumberOfTitansPerTurn(int numberOfTitansPerTurn) {
		this.numberOfTitansPerTurn = numberOfTitansPerTurn;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public int getTitanSpawnDistance() {
		return titanSpawnDistance;
	}
	public void setTitanSpawnDistance(int titanSpawnDistance) {
		this.titanSpawnDistance = titanSpawnDistance;
	}
	public int[][] getPHASES_APPROACHING_TITANS() {
		return PHASES_APPROACHING_TITANS;
	}
	public int getWALL_BASE_HEALTH() {
		return WALL_BASE_HEALTH;
	}
	public WeaponFactory getWeaponFactory() {
		return weaponFactory;
	}
	public HashMap<Integer, TitanRegistry> getTitansArchives() {
		return titansArchives;
	}
	public ArrayList<Titan> getApproachingTitans() {
		return approachingTitans;
	}
	public PriorityQueue<Lane> getLanes() {
		return lanes;
	}
	public ArrayList<Lane> getOriginalLanes() {
		return originalLanes;
	}
	public void refillApproachingTitans(){
		int [][] a=this.getPHASES_APPROACHING_TITANS();
		BattlePhase x = this.getBattlePhase();
		if(x==BattlePhase.EARLY){
			int [] b = a [0];
			for (int i=0;i<b.length;i++){
				this.getApproachingTitans().add(this.getTitansArchives().get(b[i]).spawnTitan(this.getTitanSpawnDistance()));
			}
		}
		if(x==BattlePhase.INTENSE){
			int [] b = a [1];
			for (int i=0;i<b.length;i++){
				this.getApproachingTitans().add(this.getTitansArchives().get(b[i]).spawnTitan(this.getTitanSpawnDistance()));
			}
		}
		if(x==BattlePhase.GRUMBLING){
			int [] b = a [2];
			for (int i=0;i<b.length;i++){
				this.getApproachingTitans().add(this.getTitansArchives().get(b[i]).spawnTitan(this.getTitanSpawnDistance()));
			}
		}
	}
	
	public void purchaseWeapon(int weaponCode, Lane lane) throws InsufficientResourcesException, InvalidLaneException
	{
		if (!this.getLanes().contains(lane))
		{
			throw new InvalidLaneException("Weapon purchase failed");
		}

		FactoryResponse factoryResponse = this.getWeaponFactory().buyWeapon(getResourcesGathered(), weaponCode);
		Weapon purchasedWeapon = factoryResponse.getWeapon();

		if (purchasedWeapon != null)
		{
			lane.addWeapon(purchasedWeapon);
			this.setResourcesGathered(factoryResponse.getRemainingResources());
			performTurn();
		}
	}

	
	public void passTurn(){
		this.moveTitans();
		this.performWeaponsAttacks();
		this.performTitansAttacks();
		this.addTurnTitansToLane();
		this.updateLanesDangerLevels();
		this.finalizeTurns();
	}
	
	private void addTurnTitansToLane(){
		if(this.getApproachingTitans().isEmpty()){
			this.refillApproachingTitans();
		}
		for(int i=0; i<this.getNumberOfTitansPerTurn() ;i++){
			if(this.getApproachingTitans().isEmpty())
				this.refillApproachingTitans();
			this.getLanes().peek().addTitan(this.getApproachingTitans().remove(0));
		}	
			
		}
	
	
	private void moveTitans(){
		PriorityQueue<Lane> p= new PriorityQueue<Lane>();
		while(!this.getLanes().isEmpty()){
			Lane x= this.getLanes().poll();
			x.moveLaneTitans();
			p.add(x);
		}
		while(!p.isEmpty()){
			this.getLanes().add(p.poll());
		}
	}
	
	private int performWeaponsAttacks(){
		PriorityQueue<Lane> p= new PriorityQueue<Lane>();
		int resouses=0;
		while(!this.getLanes().isEmpty()){
			Lane x= this.getLanes().poll();
			resouses=resouses+x.performLaneWeaponsAttacks();
			p.add(x);
		}
		while(!p.isEmpty()){
			this.getLanes().add(p.poll());
		}
		setResourcesGathered(this.resourcesGathered+resouses);
		setScore(this.score+resouses);
		return(resouses);
	}
	
	private int performTitansAttacks(){
		PriorityQueue<Lane> p= new PriorityQueue<Lane>();
		int resouses=0;
		while(!this.getLanes().isEmpty()){
			Lane x= this.getLanes().poll();
			resouses=resouses+x.performLaneTitansAttacks();
			if(!x.isLaneLost()){
				p.add(x);
			}
			
		}
		while(!p.isEmpty()){
			this.getLanes().add(p.poll());
		}
		return(resouses);
	}
	
	private void updateLanesDangerLevels(){
		PriorityQueue<Lane> p= new PriorityQueue<Lane>();
		
		while(!this.getLanes().isEmpty()){
			Lane x= this.getLanes().poll();
			x.updateLaneDangerLevel();
			p.add(x);
		}
		while(!p.isEmpty()){
			this.getLanes().add(p.poll());
		}
		
	}
	
	private void finalizeTurns(){
		this.numberOfTurns++;
		if(this.getNumberOfTurns()<15){
			this.setBattlePhase(this.getBattlePhase().EARLY);
		}
		else
			if(this.getNumberOfTurns()<30){
				this.setBattlePhase(this.getBattlePhase().INTENSE);
			}
			else
				if(this.getNumberOfTurns()>30&&this.getNumberOfTurns() % 5==0){
					this.setBattlePhase(this.getBattlePhase().GRUMBLING);
					this.setNumberOfTitansPerTurn(this.getNumberOfTitansPerTurn()*2);
					
				}
				else{
					this.setBattlePhase(this.getBattlePhase().GRUMBLING);
				}
	}
	
	private void performTurn(){
		
		this.passTurn();
		
	}
	
	public boolean isGameOver(){
		return this.getLanes().isEmpty();
	}
	
	
}
