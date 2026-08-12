package GenericUtility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JavaUtility {
	public static void main(String[] args)
	{
		System.out.println(getCurrentDateTime());

		System.out.println(getCurrentDateTimeNow());
	}

    // This method generates a random number between 0 and 999
    public int generateRandomNumber() {

        // Generates a random decimal value between 0.0 and 1.0
        double randomDouble = Math.random();

        // Multiplies the decimal value by 1000
        double ran = randomDouble * 1000;

        // Converts the decimal value into an integer
        int random = (int) ran;

        // Returns the generated random number
        return random;
    }

    
    public  static String getCurrentDateTime() {

    	LocalDateTime dateTime = LocalDateTime.of(2026, 7, 20, 13, 51, 20);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HHmmss_ddMMyyyy");

        return dateTime.format(formatter);
    }
    
    
    public static String getCurrentDateTimeNow() {

        // Gets the current system date and time
        LocalDateTime dateTime = LocalDateTime.now();

        // Format: HourMinuteSecond_DayMonthYear
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HHmmss_ddMMyyyy");

        // Returns the current date and time in the required format
        return dateTime.format(formatter);
    }
    
}