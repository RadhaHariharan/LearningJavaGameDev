package thinmatrix.toolbox.readWrite.realCsv;

public class RealCsvLine {
	
	private String[] lineParts;
	private int pointer = 0;
	
	protected RealCsvLine(String[] lineParts) {
		this.lineParts = lineParts;
	}
	
	protected String next() {
		if(!hasNext())
			return null;
		String currentPart = lineParts[pointer++];
		if(!currentPart.startsWith("\""))
			return currentPart;
		while(!currentPart.endsWith("\"")) {
			currentPart += ","+lineParts[pointer++];
		}
		return currentPart.substring(1, currentPart.length()-1);
	}
	
	protected boolean hasNext() {
		return pointer < lineParts.length;
	}
	
	protected static RealCsvLine create(String line) {
		String[] lineParts = line.split(",");
		return new RealCsvLine(lineParts);
	}

}
