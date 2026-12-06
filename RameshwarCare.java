import java.util.Arrays;
public class RameshwarCare 
{
    static int minimumSeats(int[] arrivalTimes) 
    {
        int[] time = new int[arrivalTimes.length];

        // Convert HHMM into total minutes
        for (int i = 0; i < arrivalTimes.length; i++) 
        {
            int departureTime = arrivalTimes[i]; 
            int hours = departureTime / 100;
            int minutes = departureTime % 100; 

            time[i] = hours * 60 + minutes; 
        }

        Arrays.sort(time);

        int maxSeats = 0;
        int left = 0;

        for (int right = 0; right < time.length; right++)
        {
            while (time[right] - time[left] >= 10)
            {
                left++;
            }

            int occupied = right - left + 1;

            if (occupied > maxSeats)
            { 
                maxSeats = occupied;
            }
        }

        return maxSeats;
    }

    public static void main(String[] args)
    {
        int[] arrival = {600, 600, 601, 601, 601,615, 616, 616, 617, 617};

        System.out.println("Minimum seating capacity: " + minimumSeats(arrival));
    }
} 

