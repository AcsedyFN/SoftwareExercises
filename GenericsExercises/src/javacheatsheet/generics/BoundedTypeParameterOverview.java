package javacheatsheet.generics;

//Interfaces
import java.util.Collection;  // Root interface for all collections (e.g. List, Set, Queue)
import java.util.List;        // Interface for ORDERED, INDEXED collections (allows duplicates)
import java.util.Set;         // Interface for collections with NO DUPLICATES
import java.util.SortedSet;   // Interface for sets with SORTED elements (extends Set) -> TreeSet
import java.util.NavigableSet; // Interface for SORTED sets WITH NAVIGATION methods (extends SortedSet) -> TreeSet
import java.util.Queue;       // Interface for FIFO collections
import java.util.Deque;       // Interface for DOUBLE-ENDED QUEUES (can act as stack or queue)

// List implementations
import java.util.ArrayList;   // Resizable array implementation of List (fast random access)
import java.util.LinkedList;  // Doubly-linked list implementation of List and Deque
//import java.util.Vector;      // Legacy synchronized List implementation (rarely used now)
//import java.util.Stack;       // Legacy stack implementation (extends Vector, USE ARRAYDEQUE INSTEAD)

// Set implementations
import java.util.HashSet;     // Hash table implementation of Set (no ordering guarantees)
import java.util.LinkedHashSet; // HashSet with PREDICTABLE ITERATION ORDER (insertion order)
import java.util.EnumSet;     // Specialized Set for enum types (efficient)
import java.util.TreeSet;     // SortedSet implemented using a Red-Black tree (sorted elements)

// Queue / Deque implementations
import java.util.PriorityQueue; // Queue implementation that orders elements by NATURAL ORDERING OR COMPARATOR
import java.util.ArrayDeque;  // Resizable array implementation of Deque (recommended for stack/queue)

// Utilities
import java.util.Collections; // Utility class with static methods for operating on collections (e.g. sort, reverse)
import java.util.Collections; // Utility methods for Collections (e.g. sort, reverse)
import java.util.Arrays;      // Utility methods for arrays (e.g. sort, binarySearch, asList)
import java.util.Objects;     // Utility methods for null checks and object equality
import java.util.Optional;    // Utility API for handling nullable/optional values
import java.util.Comparator;  // Utility methods for building comparators (naturalOrder, reverseOrder, etc.)

// Concurrency-related utilities:
import java.util.concurrent.ThreadLocalRandom; // Utility for random numbers in concurrent programs
import java.util.concurrent.TimeUnit;         // Utility for working with time durations




//==============================
//Optional: Map types (not implementing Collection interface)
//Map is part of the Collections Framework but is a separate hierarchy.
//==============================

import java.util.Map;            // Interface for key-value mappings (not a subtype of Collection)
import java.util.HashMap;        // Hash table-based implementation of Map (no ordering guarantees)
import java.util.LinkedHashMap;  // HashMap with predictable iteration order (insertion order)
import java.util.TreeMap;        // Sorted map (keys sorted according to natural order or comparator)
import java.util.EnumMap;        // Specialized Map for enum keys (efficient for enum-based keys)
import java.util.WeakHashMap;    // Map with weak keys (keys can be garbage-collected when no longer referenced)
import java.util.IdentityHashMap; // Map that uses reference-equality (==) instead of equals() for keys


//Interfaces commonly used as generic constraints or in functional programming contexts

import java.lang.Comparable;  // Interface for natural ordering (compareTo method for sorting)
import java.util.Comparator;  // Interface for external/custom ordering (compare method for sorting/comparison)

import java.lang.Iterable;    // Interface for objects that can be iterated over (supports for-each loop)
import java.util.Iterator;    // Interface defining how to iterate (hasNext, next)

import java.util.concurrent.Callable;  // Interface for tasks that return a result and can throw an exception

import java.util.function.Supplier;    // Functional interface: provides a result (no input)
import java.util.function.Consumer;    // Functional interface: consumes an input (no output)
import java.util.function.Function;    // Functional interface: maps input T to output R

import java.lang.Readable;    // Interface for readable sources (character streams)


public class BoundedTypeParameterOverview <T extends Comparable<T>> { //this class accepts any element that implements the interface Comparable<T>
	
}
