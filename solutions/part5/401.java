import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> validTimes = new ArrayList<>();
        
        // Check all possible hours (0-11) and minutes (0-59)
        for (int hour = 0; hour < 12; hour++) {
            for (int minute = 0; minute < 60; minute++) {
                // Count total active LEDs (1-bits) for the current hour and minute
                if (Integer.bitCount(hour) + Integer.bitCount(minute) == turnedOn) {
                    // Format minute with a leading zero if it is less than 10
                    validTimes.add(String.format("%d:%02d", hour, minute));
                }
            }
        }
        
        return validTimes;
    }
}
