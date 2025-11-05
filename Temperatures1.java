import static java.lang.System.out;
import java.util.*;
class Temperatures1
{
	public static void main(String[] args) 
	{
		out.println("TEMPERATURES\n");
		// input tool
		Scanner in = new Scanner(System.in);
		in.useLocale(Locale.US);
		// enter the number of weeks and measurements
		out.print("number of weeks: ");
		int nofWeeks = in.nextInt();
		out.print("number of measurements per week: ");
		int nofMeasurementsPerWeek = in.nextInt();
		// storage space for temperature data
		double[][] t = new double[nofWeeks + 1]
		                         [nofMeasurementsPerWeek + 1];
		// read the temperatures
		for (int week = 1; week <= nofWeeks; week++)
		{
			out.println("temperatures - week " + week + ":");
			for (int measurement = 1; 
			     measurement <= nofMeasurementsPerWeek; 
			     measurement++)
			{
				t[week][measurement] = in.nextDouble();
			}
			out.println("");
			
		}
		// show the temperatures
			out.println("the temperatures");
		for (int week = 1; week <= nofWeeks; week++)
		{
			for(int measurment = 1;  measurment <= nofMeasurementsPerWeek; measurment++)
			{
				out.print(t[week][measurment] + " ");
				out.println(" ");
			}

		}
		out.println("");
		// the least, greatest and average temperatures - weekly
		
		double [] minT = new double[nofWeeks + 1];
		double [] maxT = new double[nofWeeks + 1];
		double [] sumT = new double[nofWeeks + 1];
		double [] avgT = new double[nofWeeks + 1];
		// add code here
		for(int week = 1; week<=nofWeeks; week++)
		{
			minT[week] = t[week][1];
			maxT[week] = t[week][1];
			sumT[week] = 0.0;
			for(int measurement = 1; measurement <= nofMeasurementsPerWeek; measurement++)
			{
				if(t[week][measurement] < minT[week])
				{
					minT[week] = t[week][measurement];
				}
				if(t[week][measurement] > maxT[week])
				{
					maxT[week] = t[week][measurement];
				}
				sumT[week] += t[week][measurement];
				avgT[week]=sumT[week]/nofMeasurementsPerWeek;
			}
		}
		// show the least, greatest and average temperatures
		out.println("the least, greatest and average temperatures" + " - weekly");
		for (int week = 1; week <= nofWeeks; week++)
		{
			out.println(minT[week] + " ");

		}
		for (int week = 1; week <= nofWeeks; week++)
		{
			out.println(maxT[week] + " ");

		}
		for (int week = 1; week <= nofWeeks; week++) 
		{
			avgT[week] = sumT[week] / nofMeasurementsPerWeek;
			out.println(avgT[week] + " ");

		}
		out.println(" ");
		// the least, greatest and average temperatures - whole period
		double minTemp = minT[1];
		double maxTemp = maxT[1];
		double sumTemp = sumT[1];
		double avgTemp = avgT[1];
		// add code here
		for(int week= 2; week<= nofWeeks; week++)
		{
			if(minT[week] < minTemp)
			{
				minTemp = minT[week];
			}
			if(maxT[week] > maxTemp)
			{
				maxTemp = maxT[week];
			}
			sumTemp += sumT[week];
			
		}
		//show the least, greatest and average temperature for the whole period
		out.println("the least, greatest and average temperature" + " - whole period");
		out.println(minTemp + "\n" + maxTemp);
		avgTemp = sumTemp /  (nofWeeks*nofMeasurementsPerWeek);
		out.println(avgTemp);
		
	}

}
