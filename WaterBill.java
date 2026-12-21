class WaterBill
{
public static double calculateUsageCharge(double usageKL)
{
double slab1 = Math.min(usageKL, 20.0) * 15.0;
double slab2 = Math.max(0.0,Math.min(usageKL, 50.0)-20.0) * 28.0;
double slab3 = Math.max(0.0, usageKL-50.0) * 42.0;
return slab1+slab2+slab3;
}

public static void main(String[] args)
{
double usageKL=65.0;
double usageCharge=calculateUsageCharge(usageKL);
double rebate=0.0;
double levy=0.0;
if(usageKL < 15.0)
{
rebate=100.0;
}
if(usageKL > 60.0)
{
levy = usageCharge*0.12;
}
double total=Math.max(0.0, usageCharge-rebate+levy);
System.out.printf("Usage Charge: Rs%.2f | Levy(12%%): Rs %.2f | Total:Rs %.2f%n", usageCharge,levy,total);
}
}