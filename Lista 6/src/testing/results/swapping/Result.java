package testing.results.swapping;

import SavingResults.ResultWriter;

public class Result extends testing.results.Result {

    private double avgSwaps;
    private double swapsStdDev;

    public Result(double avgTime, double timeStdDev, double avgComparisons, double comparisonsStdDev,
                      double avgSwaps, double swapsStdDev, boolean sorted, boolean stable) {
        super(avgTime, timeStdDev, avgComparisons, comparisonsStdDev, sorted, stable);

        this.avgSwaps = avgSwaps;
        this.swapsStdDev = swapsStdDev;
    }

    public String toString(){
        String string = resultToString() + ";" + avgSwaps + ";" + swapsStdDev + ";";
        string.replace(".",",");
        return string;
    }

    public void saveResult(String fileName){
        super.saveResult(fileName);
    }

    public double averageSwaps() {
        return avgSwaps;
    }

    public double swapsStandardDeviation() {
        return swapsStdDev;
    }
}
