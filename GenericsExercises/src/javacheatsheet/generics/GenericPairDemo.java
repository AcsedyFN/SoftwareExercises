package javacheatsheet.generics;

public class GenericPairDemo <K, V> { //this class accepts multiple type parameters
	private K key;
	private V value;
	
	public Pair(K key, V value) {
		this.key = key;
		this.value = value;
	}
	
	public K getKey() { return key; }
	public V getValue() { return value; }
}

record MyPair <K, V> (K key, V value){} //generics can also be records
