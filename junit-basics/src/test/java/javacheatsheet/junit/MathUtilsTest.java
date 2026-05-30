package javacheatsheet.junit;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;

@TestInstance(TestInstance.Lifecycle.PER_CLASS) //determines if a new instance of the test class is instantiated for each method or if it reuses a single instance (PER_METHOD vs PER_CLASS)
class MathUtilsTest { //right click and select RUN AS, depending on the file scope all tests in one file or multiple files can be run
	
	// there are life cycle hooks -> what should happen before and afer each and all
	// BeforeEach, AfterEach, BeforeAll, AfterAll
	
	MathUtils mathUtils;
	TestInfo testInfo;
	TestReporter testReporter; //instantiate testreporter and testinfo here
	
	@BeforeAll //the beforeall and afterall life cycle hooks need to be static to work, since they are executed before instantiation
	static void beforeAllInit() {
		System.out.println("Create something before everything else");
	}
	
	@BeforeEach //before each of the tests is executed, the mathUtils is instantiated, therefore the instantiation can be deleted from all the tests
	void init(TestInfo testInfo, TestReporter testReporter) {
//		testInfo.getDisplayName(); //testinfo has several data points it can access, such as the displayname, the tags and other @ annotations: can be useful for output to see what is running where
//		testReporter.getClass(); ...
		
		this.testInfo = testInfo;
		this.testReporter = testReporter;
		mathUtils = new MathUtils();
	}
	
	@AfterEach //do something after each is done
	void cleanup() {
		System.out.println("Cleaning up...");
	}
	
	@Test //test annotation tells that this is a test
	@EnabledOnOs(OS.LINUX) //only if the OS is Linux, this test will be conducted
	//@EnabledOnJre(JRE.JAVA_22) -> only on JAVA version 22
	//@EnabledIf -> only enabled if a set condition is true
	//@EnabledIfSystemProperty -> only enabled if certain system properties exist
	//@EnabledIfEnvironmentVariable -> only enabled if certain environment variable is set
	@DisplayName("Addition")
	void test() {
//		MathUtils mathUtils = new MathUtils(); //this instantiation can be done via the life cycle hook "as can be seen in init()"
		int expected = 5;
		int actual = mathUtils.add(2, 3);

		assertEquals(expected, actual); //makes sure expected and actual are the same (output is the same)
	}
	/*
	 * assertArrayEquals(expectedArray, actualArray) -> verifies for each item in the arrays, that they are in the same position
	 * assertIterableEquals(expectedArray, actualArray) -> verifies each item of the iterable are in the equal corresponding positions
	 * 
	 * Other options : assertNotEquals, assertFalse, assertTrue, assertNull, assertNotSame, assertSame, assertTimeout, fail... (Look at junit docs if need be)
	 */
	
	@Test
	@DisplayName("Compute Circle Radius Method") //by convention each method should have a name like that to make it more descriptive
	void testComputeCircleRadius() { //in test driven development (TDD), for each method a test will exist even before the implementation (expected output is first)
//		MathUtils mathUtils = new MathUtils();
		assertEquals(Math.PI*100, mathUtils.computeCircleArea(10), "Should return right circle area");
	}
	
	//Maven integration via RUN AS: Maven Build -> then do the test ... for this integrate maven-surefire-plugin in the pom.xml
	
	
	@Test //If there is parts in your code you do not want to be executed, use fail once it reaches that part _> a better way for that is assertThrows
	@Disabled //the test is skipped (distinction to fail, where it fails the tests, here it does not run at all
	@DisplayName("Division")
	void testDivide() {
		assumeTrue(true); //if the assumption is not true, then the test will not be conducted (assumption code inside the method can be constructed for that purpose) switch to boolean variable
		assertThrows(ArithmeticException.class, () -> mathUtils.divide(1, 0), "divide by zero is not possible"); //make sure you use the correct exception types
	}
	
	
	@Test
	@Tag("Math") //tags can be used to classify sections of tests, to make them easier to find ->> can be done via Run Configurations: Include Tags to select only tags
	//can also be done via maven-surefire-plugin configuration (look it up if needed)
	@DisplayName("Multiplication")
	void testMultiply() {
		testReporter.publishEntry("Running " + testInfo.getDisplayName() + "with tags" + testInfo.getTags());
		assertAll( // use assertAll to use lambda expressions, which enable you to create multiple asserts in a row and only care if one of them fails
				() -> assertEquals(-64, mathUtils.multiply(-2, 32)),
				() -> assertEquals(100, mathUtils.multiply(25, 4)),
				() -> assertEquals(4, mathUtils.multiply(2, 2)),
				() -> assertEquals(6, mathUtils.multiply(2, 3))
				);
	}
	
	@Nested
	class AddTest { //creating a class inside this test class, will be denoted as a nested test. it contains multiple tests and provides possibility for sub test classifications
		@Test
		void testAddPositive() {
			assertEquals(2, mathUtils.add(1, 1), "Should return a positive sum"); //every time the test runs the string will be printed, which might be resource intensive -> use a lambda see below
		}
		
		@RepeatedTest(3) //this runs the test 3 times, repeated test means it does the test a specified amount of times
		void testAddNegative(RepetitionInfo repetitionInfo) { //argument of repetitioninfo will contain the value of the current repetition
			repetitionInfo.getCurrentRepetition(); //can give the number -> might be useful to do certain things upon a specific number of repetitions (think if else)
			assertEquals(-2, mathUtils.add(-1, -1), () -> "Should return a negative sum"); //if the test fails, the string is printed, otherwise not thanks to the lambda 
		}
	}
	
	@Test
	void testSubtract() {
		//something
	}
	
}
