package h1;

public class Grid {
	private Cell[][] gridArray;

	public Grid(Cell[] cells, int gridRows, int gridCols) { //Konstruktor inkl. Attributsetzung aller Zellen
		gridArray = new Cell[gridRows][gridCols];
		cellGridCreation(cells);
		
		for(int zeile = 0; zeile < gridArray.length; zeile++) {
			for(int spalte = 0; spalte < gridArray[0].length; spalte++) {
				gridArray[zeile][spalte].countLivingNeighbors(gridArray);
			}
		}
	}
	
	public void cellGridCreation(Cell[] cells) { //Erstellt Zellen im gridArray
		boolean zelleLebendig;
		for(int zeile = 0; zeile < gridArray.length; zeile++) {
			for(int spalte = 0; spalte < gridArray[0].length; spalte++) {
				
				zelleLebendig = false;
				
				for(int c = 0; c < cells.length; c++) {
					if(zeile == cells[c].getIndexRow() && spalte == cells[c].getIndexCol()) {
						zelleLebendig = true;
						break;
					}
				}
				gridArray[zeile][spalte] = new Cell(zeile, spalte, zelleLebendig);
			}
		}
	}
	
	public void computeNextGen() { //Nexte Iteration wird berechnet und Attribute angepasst
		for(int zeile = 0; zeile < gridArray.length; zeile++) {
			for(int spalte = 0; spalte < gridArray[0].length; spalte++) {
				gridArray[zeile][spalte].setAlive(gridArray[zeile][spalte].isAliveNextGen());
			}
		}
		
		for(int zeile = 0; zeile < gridArray.length; zeile++) {
			for(int spalte = 0; spalte < gridArray[0].length; spalte++) {
				gridArray[zeile][spalte].countLivingNeighbors(gridArray);
			}
		}
	}
	
	public void computeGeneration(int n) {
		for(int i = 0; i < n; i++) {
			computeNextGen();
		}
	}
	
	//Getters und Setters
	public Cell[][] getGridArray() {
		return gridArray;
	}
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
}
