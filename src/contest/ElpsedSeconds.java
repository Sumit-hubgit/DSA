package contest;

public class ElpsedSeconds {
    public static void main(String[] args) {
        String startTime = "14:57:44";
        String endTime = "18:19:52";
        String[]arr = startTime.split(":");
        int seconds = 0;
        seconds += Integer.parseInt(arr[0]) * 3600;
        seconds += Integer.parseInt(arr[1]) * 60;
        seconds += Integer.parseInt(arr[2]);

        String[]arr2 = endTime.split(":");
        int seconds2 = 0;
        seconds2 += Integer.parseInt(arr2[0]) * 3600;
        seconds += Integer.parseInt(arr2[1]) * 60;
        seconds += Integer.parseInt(arr2[2]);
        System.out.println(Math.abs(seconds2-seconds));
    }
}
