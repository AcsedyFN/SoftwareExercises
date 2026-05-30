package javacheatsheet.abstracts.sealed;

public sealed abstract class DataProcessor permits CSVDataProcessor, JSONDataProcessor {
	
	public final void process() { //declaration as final to prevent override by subclasses, such that the ORDER of execution of the steps is preserved
		readData();
		processData();
		saveData();
	}
	
	public abstract void readData();
	public abstract void processData();
	public abstract void saveData();
	
	public static void main(String[] args) {
		DataProcessor processor = new CSVDataProcessor();
		processor.process();
	}
	
}

final class CSVDataProcessor extends DataProcessor {

    public void readData() { System.out.println("Reading CSV data"); }
    public void processData() { System.out.println("Processing CSV data"); }
    public void saveData() { System.out.println("Saving CSV data"); }
	
}

final class JSONDataProcessor extends DataProcessor {

	public void readData() { System.out.println("Reading JSON data"); }
	public void processData() { System.out.println("Processing JSON data"); }
	public void saveData() { System.out.println("Saving JSON data"); }
	
}
