package service;
import java.util.Arrays;
import java.util.Random;

public class MainService {
	
	public static void main(String[] arguments) {
		// 0uzd
		System.out.println("0 uzdevums");
		String[] names = { "Elena", "Thomas", "Hamilton", "Suzie", "Phil", "Matt",
				"Alex", "Emma", "John", "James", "Jane", "Emily", "Daniel", "Neda", "Aaron",
				"Kate" };
		int[] times = { 341, 273, 278, 329, 445, 402, 388, 275, 243, 334, 412, 393,
				299, 343, 317, 265 };
		int how_many_elem = names.length;
		if (names.length > times.length) {
			how_many_elem = times.length;
			}
		for (int i = 0; i < how_many_elem; i++) {
			System.out.println(names[i] + " " + times[i] + " sec");
		}
		
		//1uzd
		System.out.println("1 uzdevums");
		
		double gravity = -9.81;
		double initialVelocity = 0.0;
		double fallingTime = 10.0;
		double initialPosition = 0.0;
		double finalPosition = 0.0;
		
		double res1 = positionCalc(gravity, initialVelocity, initialPosition, fallingTime);
		System.out.println(res1);
		
		//2uzd
		System.out.println("2 uzdevums");
		
		try {
			int faktorials = factorials(4);
			System.out.println("Faktorials: " + faktorials);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		//3uzd
		System.out.println("3 uzdevums");
		try {
			double[] mas = generateArray(10, 3, 10);
			System.out.println(Arrays.toString(mas));
			double videja = getMean(mas);
			System.out.println("videja vert: " + videja);
			double min = getMin(mas);
			System.out.println("min vert: " + min);
			double max = getMax(mas);
			System.out.println("max vert: " + max);
			double[] mas_sorted = arraySort(mas);
			for(double tempB : mas_sorted) {
				System.out.println(tempB);
			}

		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	private static double positionCalc(double gravity, double initialVelocity, double initialPosition, double fallingTime) {
		double end_pos = 0.5 * gravity * Math.pow(fallingTime, 2) + initialVelocity * fallingTime + initialPosition;
		return end_pos;
	}
	
	
	
	
	private static int factorials(int number) throws Exception{
		if (number < 1) {
			
			throw new Exception("Nevar aprekinat jo ievades dati ir negativi vai nulle");
			
		}
		else {
			int result = 0;
			for(int i = 0; number < i; i++) {
				result += result * i;
			}
			return result;
		}
	}
	private static double[] generateArray(int N, double lower, double upper) throws Exception{
		if (N <= 0) {
			throw new Exception("Iedots nederigs masiva lielums");
		}
		
		double[] arr = new double[N];
		Random rand = new Random();
		
		for (int i = 0; i < N; i++) {
			arr[i] = rand.nextDouble(lower, upper);
		}
		
		return arr;
	}
	
	private static double getMean(double[] array) throws Exception{
		if (array == null) { // ienakosais masivs ir bez references jeb nav notikusi inicializacija
			throw new Exception("Ienakosais masivs nav inicializets un tam nav adrese");
		}
		if (array.length == 0) {
			throw new Exception("nevar aprekinat videjo vertibu, jo masiva nav elementu");
		}
		double videjais = 0;
//		for (int i = 0; i < array.length; i++) {
//			videjais += array[i];
//		}
		for(double tempA : array) {
			videjais += tempA;
		}
		
		videjais = videjais / array.length;
		return videjais;
	}
	
	private static double getMin(double[] array) {
		double res = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] < res);
		}
		return res;
	}
	private static double getMax(double[] array) {
		double res = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] > res);
		}
		return res;
	}
	private static double[] arraySort(double[] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = i+1; j < array.length-1; j++) {
				if (array[i] > array[j]) {
					double temp = array[j];
					array[j] = array[i];
					array[i] = temp;
				}
			}
		}
		return array;
		
	}
}

