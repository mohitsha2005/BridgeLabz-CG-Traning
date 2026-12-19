
class HotelTariffCalculator
{
    public static void main(String[] args)
    {
        char room = 'D';
        int nights = 3;

        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double baseRate;

        switch(Character.toUpperCase(room))
        {
            case 'S':
                baseRate = 2500;
                break;

            case 'D':
                baseRate = 4000;
                break;

            case 'U':
                baseRate = 7000;
                break;

            default:
                System.out.println("Invalid Room Type");
                return;
        }

        if(peakSeason)
        {
            baseRate = baseRate + (baseRate * 0.25);
        }

        double nightlyRate = baseRate;

        if(weekend)
        {
            nightlyRate = nightlyRate + 500;
        }

        if(breakfast)
        {
            nightlyRate = nightlyRate + 350;
        }

        double total = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("3-Night Total: Rs %.2f%n", total);
    }
}
