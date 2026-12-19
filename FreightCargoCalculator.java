
class FreightCargoCalculator
{
    public static void main(String[] args)
    {
        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        switch(Character.toUpperCase(zone))
        {
            case 'N':
                rate = 12;
                break;

            case 'S':
                rate = 15;
                break;

            case 'E':
                rate = 18;
                break;

            case 'W':
                rate = 14;
                break;

            default:
                System.out.println("Invalid Zone");
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if(weight > 50)
        {
            heavyFee = baseCharge * 0.10;
        }

        if(hazardous)
        {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if(priority)
        {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}