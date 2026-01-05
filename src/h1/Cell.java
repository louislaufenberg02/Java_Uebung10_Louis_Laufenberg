package h1;

public class Cell {
	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;
	
	public Cell(int indexRow, int indexCol, boolean alive) { //Konstruktor 1
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}
	public Cell(int indexRow, int indexCol) { //Konstruktor 2
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}
	
	public void countLivingNeighbors(Cell[][] gridArray) { //Setzt numLivingNeighbors und isAliveNextGen via decideNextStatus()
		int livingNeighbors = 0;
		
		for(int i = indexRow - 1; i <= indexRow + 1; i++) {
			for(int j = indexCol - 1; j <= indexCol + 1; j++) {
				
				if(i >= 0 && j >= 0 && i < gridArray.length && j < gridArray[0].length) {
					if (i == indexRow && j == indexCol) {
						continue;
					}
					if(gridArray[i][j].isAlive()) {
						livingNeighbors++;
					}
				}
			}
		}
		this.setNumLivingNeighbors(livingNeighbors);
		
		decideNextStatus();
	}
	
	private void decideNextStatus() { //Setzt isAliveNextgen -> Hilfsmethode für countLivingNeighbors
		if(alive && numLivingNeighbors > 3) { //Überbevölkerung
			this.setAliveNextGen(false);
		}
		if(alive && numLivingNeighbors < 2) { //Einsamkeit
			this.setAliveNextGen(false);
		}
		if(!alive && numLivingNeighbors == 3) { //Fortpflanzung
			this.setAliveNextGen(true);
		}
		if(alive && (numLivingNeighbors == 3 || numLivingNeighbors == 2)) { //Überleben
			this.setAliveNextGen(true);
		}
	}
	
	//Getters and Setters
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
}
