package testing.results;

import SavingResults.ResultWriter;

public class Result {

	private double avgTime;
	private double timeStdDev;
	
	private double avgComparisons;
	private double comparisonsStdDev;
	
	private boolean srted;
	private boolean stble;
	
	public Result(double avgTime, double timeStdDev, double avgComparisons, double comparisonsStdDev, 
			      boolean sorted, boolean stable) {
		this.avgTime = avgTime;
		this.timeStdDev = timeStdDev;
		
		this.avgComparisons = avgComparisons;
		this.comparisonsStdDev = comparisonsStdDev;
		
		this.srted = sorted;
		this.stble = stable;
	}

	public String toString(){
		String string= resultToString()+ ";0,0" + ";0,0;";
		string.replace(".", ",");
		return string;
	}

	public void saveResult(String fileName){
		ResultWriter.writeALine(fileName,(int)avgTime*1000000);
		ResultWriter.writeALine(fileName,(int)timeStdDev*1000000);
		ResultWriter.writeALine(fileName,avgComparisons);
		ResultWriter.writeALine(fileName,comparisonsStdDev);
	}

	public String resultToString(){
		return avgTime + ";" + timeStdDev + ";" + avgComparisons + ";" + comparisonsStdDev;
	}

	public double averageTimeInMilliseconds() {
		return avgTime;
	}
	
	public double timeStandardDeviation() {
		return timeStdDev;
	}
	
	public double averageComparisons() {
		return avgComparisons;
	}
	
	public double comparisonsStandardDeviation() {
		return comparisonsStdDev;
	}
	
	public boolean sorted() {
		return srted;
	}
	
	public boolean stable() {
		return stble;
	}
}
