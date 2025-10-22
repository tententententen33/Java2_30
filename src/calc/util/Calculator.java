package calc.util;

public class Calculator {
	
	static int memory;

	static int add(int a, int b) {
		return a + b;
	}
	
	static int sub(int a, int b) {
		return a - b;
	}
	
	static int mul(int a, int b) {
		return a * b;
	}
	
	static double div(double a, double b) {
		return a / b;
	}
	
	static void saveResult(int value) {
		memory = value;
	}
}
