import java.util.Arrays;

public class trainPlatfrom 
{
    public static int getMinPlatformCount(int[] arrivalTimes, int[] departureTimes) 
    {
        int maxPlatformsOccupiedSoFar = 0;
        int currentPlatformOccupiedCount = 0;


        Arrays.sort(arrivalTimes);
        Arrays.sort(departureTimes);
        int arrivalIndex = 0;
        int departureIndex = 0;
        
        // for(int i = 0; i < arrivalTimes.length; i++) 
        // {
        //     System.out.println("Arrival Time: " + arrivalTimes[i] + ", Departure Time: " + departureTimes[i]);
        // }

        while (arrivalIndex < arrivalTimes.length) 
        {
            if (arrivalTimes[arrivalIndex] <= departureTimes[departureIndex]) 
            {
                currentPlatformOccupiedCount++;
                maxPlatformsOccupiedSoFar = Math.max( currentPlatformOccupiedCount, maxPlatformsOccupiedSoFar);
                arrivalIndex++;
                System.out.println("one train arried: "+currentPlatformOccupiedCount);
            } 
            else 
            {
                currentPlatformOccupiedCount--;
                departureIndex++;
                System.out.println("one train departed: "+currentPlatformOccupiedCount);
            }
        }
    
        return maxPlatformsOccupiedSoFar;
    }
     public static void main(String[] args) 
    {
        int[] arrival   = {1030, 1050, 1035, 1050, 1037};
        int[] departure = {1045, 1055, 1040, 1110, 1058};

        int minplatfromCount =  getMinPlatformCount(arrival, departure);
        System.out.println("Minimum number of platforms required is: " + minplatfromCount);
    }
} 
