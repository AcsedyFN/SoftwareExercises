package javacheatsheet.patterns.singleton;

public class Database {
	private static Database instance;
	
	private Database() {
		//empty constructor made private
	}
	
	public static synchronized Database getInstance() {
		if(instance != null) {
			return instance;
		} else {
			return instance = new Database();
		}
	}
	
	public void connect() {
		System.out.println("Hello, I am connecting to the Database, if you don't mind...");
	}
	
	public static void main(String[] args) {
		Database.getInstance().connect();
	}
}
