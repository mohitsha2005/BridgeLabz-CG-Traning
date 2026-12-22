import java.util.Scanner;
class TrainArrival
{
public static void main(String[] args)
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Departure Hour(0-23): ");
    int hour=sc.nextInt();
    System.out.println("Enter Departure Minute(0-59): ");
    int minute=sc.nextInt();
    System.out.println("Enter Travel Duration(Minutes): ");
    int duration=sc.nextInt();
    sc.close();
    int total=(hour*60 +minute)+duration;
    int days=total/1440;
    int remainingMinutes=total%1440;
    if(remainingMinutes<0)
    {
        remainingMinutes+=1440;
        days-=1;
    }
    int arrivalHour=remainingMinutes/60;
    int arrivalMinute=remainingMinutes%60;
    System.out.printf("Arrival Time:%02d:%02d(+%d %s)%n", arrivalHour, arrivalMinute, days, days==1? "day" :"days");
}
}