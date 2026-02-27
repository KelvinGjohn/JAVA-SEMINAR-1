package service;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class Main_service {
	
	
	private static final double GRAVITY = -9.81 ;

	public static void main(String[] args) {
	
		try
		{
		double resultFromFunc1 = positionCalc(0.5, 0,100);
		System.out.println(resultFromFunc1);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
			
		}
		
		try
		{
		int resultFromFunc2 = factorialForLoop(4);
		System.out.println(resultFromFunc2);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		System.out.println("kelvinnnnnnnnnnnnnnnn");
		try
		{
		
		double[] resultFromFunc3 = generateArray(7, 0.99, 1.23);
		System.out.println(Arrays.toString(resultFromFunc3));
		double resultFromFunc4 = calculateAverage(resultFromFunc3);
		System.out.println("Avg:" + resultFromFunc4);
		double resultFromFunc5 = getmin(resultFromFunc3);
		System.out.println("min:  " + resultFromFunc5);
	    }
		catch (Exception e) {
			// TODO: handle exception
			System.out.print(e.getMessage());
		}
		
		
		
		
		
	}		
		public static double positionCalc(double initialVelocity, 
				double initialPosition, double fallingTime) throws Exception {
			
			if(initialVelocity > 0 && initialPosition >= 0 && fallingTime > 0) {
					double result = 0.5 * GRAVITY * fallingTime * fallingTime + 
							initialVelocity * fallingTime + initialPosition;
							return result;
							
				}
				else
				{
					
					
					
						Exception myExc = new Exception("Input params are not correct");
						throw myExc;
				}

	}
	public static int factorialForLoop(int N) throws Exception {
			if (N >= 0) {
				
				int result = 1;
				for (int i = 2; i <= N; i++) {
					result = result * i;
				}
				return result;
			}
			else
			{
				Exception myExc = new Exception
						("It is ni=================");
				throw myExc;
			}
			}
	
	public static double[] generateArray
			(int N, double lower, double upper) throws Exception{
		
		if (N > 0 && lower <= upper) {
			Random myRandom = new Random();
			
			double[] result = new double[N];
			
			for (int i = 0; i < result.length; i++) {
				result[i] = myRandom.nextDouble(lower, upper);
			}
			return result;
			
			}
		else {
				Exception 	myExc = new Exception("Kelvinnnnnnnnnnnnnnnnnnnnnnn");
						throw myExc;
		}
		}
	public static double calculateAverage(double[] array)throws Exception {
			if (array.length != 0) {
				double sum = 0;
				for (int i = 0; i < array.length; i++) {
					sum = sum + array[i];
					
				}
				double result = sum/array.length;
				return result;
			}
			else {
				Exception myExc = new Exception("Johnnnnnnnnnnnnnnnnn");
				throw myExc;
			}
	
	
		

}
	public static double min(double[] array)throws Exception {
		if (array.length != 0) {
			
			double minvalue = array[0];
			for (int i = 1; i < array.length; i++) {
				if (array[i] < minvalue) {
					minvalue = array[i];
				}
			}
			return minvalue;
			
		}
		else {
			Exception myExc = new Exception("ahhhhhhhhhhhhhhh");
			throw myExc;
		}
			
	}
	public static double max(double[] array)throws Exception {
if (array.length != 0) {
			
			double minvalue = array[0];
			for (int i = 1; i < array.length; i++) {
				if (array[i] > minvalue) {
					minvalue = array[i];
				}
			}
			return minvalue;
			
		}
		else {
			Exception myExc = new Exception("ahhhhhhhhhhhhhhh");
			throw myExc;
		}
			
	}
	public static double[][] generateMatrix(int N) throws Exception{
		if (N > 0) {
			
			Random myRandom = new Random();
			double[][] result = new double[][];
			
			for (int i = 0; i < result.length; i++) {
				for (int j = 0; j < result[i].length; j++) {
					result[i][j] = myRandom.nextDouble();
				}
			}
			return result;
		}
	}
}