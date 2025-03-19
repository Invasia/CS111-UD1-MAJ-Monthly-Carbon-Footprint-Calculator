/********************************************
*	AUTHORS:	<your names>
* COLLABORATORS: <name of peer, tutor, instructor, anyone else who helped>
*	LAST MODIFIED:	3-18-2025
********************************************/

/********************************************
*	Yearly Carbon FootPrint Calculator!
*********************************************
*	PROGRAM DESCRIPTION:
*	<1-2 sentences describing overall program>
*********************************************
*	ALGORITHM:
*	<Pseudocode here>
*********************************************
*	STATIC METHODS:
* <list of static methods and which teammate made each>
*********************************************/

public class Main 
{
  /***** CONSTANT SECTION *****/

    public static final double CO2_PER_MILE_CAR = 0.404;   // kg CO2 per mile driven (car) 
    public static final double CO2_PER_KWH = 0.92;         // kg CO2 per kWh of electricity
    public static final double CO2_PER_KG_BEEF = 36.4;     // kg CO2 per kg of beef
    public static final double CO2_PER_MILE_BUS = 0.15;    // kg CO2 per mile by bus
    public static final double CO2_PER_MILE_PLANE = 0.195; // kg CO2 per mile by air travel
    public static final double CO2_PER_LITER_WATER = 0.0003; // kg CO2 per liter of water
    public static final double CO2_PER_KG_WASTE = 2.5;     // kg CO2 per kg of waste
    public static final double CO2_PER_100DOLLARS = 5.0; // kg CO2 per $100 spent on clothes
    public static final double GLOBAL_AVERAGE_EMISSIONS = 391.67; // 4700 kg CO2 per year (monthly average)


  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/

  String name, currentMonth;
  int dailyDrivingDistance, dailyElectricityUsage, weeklySpending, weeklyBeefConsumption, dailyBusDistance, yearlyPlaneDistance, dailyWaterUsage, weeklyWaste; 
  double drivingEmissions, electricityEmissions, beefEmissions, busEmissions, spendingEmissions, planeEmissions, waterEmissions, wasteEmissions, totalEmissions;  

    /***** INITIALIZATION SECTION *****/

    name = UtilityBelt.readString("Enter your name: ", 1, 30);
    currentMonth = UtilityBelt.readString("What is the current Month: ", 3,12);
    dailyDrivingDistance = UtilityBelt.readInt("Enter your daily driving distance (in miles): ", 0, 500);
    yearlyPlaneDistance = UtilityBelt.readInt("Enter your yearly plane distace (in miles): ", 0, 5000);
    dailyElectricityUsage = UtilityBelt.readInt("Enter how much electricity you use (in kWh): ", 0, 500);
    weeklyWaste = UtilityBelt.readInt("Enter how much waste (trash) you throw away weekly (in kilograms): ", 0, 500);
    dailyBusDistance = UtilityBelt.readInt("Enter your daily bus distance (in miles): ", 0, 500);
    dailyWaterUsage = UtilityBelt.readInt("Enter how much water you use daily (in liters):", 0, 500);
    weeklySpending = UtilityBelt.readInt("Enter how much money you spend in a week: $", 0, 999);
    weeklyBeefConsumption = UtilityBelt.readInt("Enter how much beef you consume in a week (in kilograms):", 0, 200 );

    /***** INTRO SECTION *****/

    /***** PROCESSING SECTION *****/
  
      int daysInMonth = getDaysInMonth(currentMonth);
  
      drivingEmissions = calculateDrivingEmissions(dailyDrivingDistance, daysInMonth);
      electricityEmissions = calculateElectricityEmissions(dailyElectricityUsage, daysInMonth);
      planeEmissions = calculatePlaneEmissions(yearlyPlaneDistance);
      wasteEmissions = calculateWasteEmissions(weeklyWaste);
      busEmissions = calculateBusEmissions(dailyBusDistance, daysInMonth);
      waterEmissions = calculateWaterEmissions(dailyWaterUsage, daysInMonth);
      beefEmissions = calculateBeefEmissions(weeklyBeefConsumption);
      spendingEmissions = calculateSpendingEmissions(weeklySpending); 
      totalEmissions = drivingEmissions + electricityEmissions + planeEmissions + wasteEmissions +
                       busEmissions + waterEmissions + beefEmissions + spendingEmissions;


    /***** OUTPUT SECTION *****/

    System.out.printf("\n=== Monthly CO2 Emissions Report for %s ===\n", name);
    System.out.printf("Month: %s (%d days)\n", currentMonth, daysInMonth);
    System.out.printf("Your monthly driving emissions: %.2f kg CO2\n", drivingEmissions);
    System.out.printf("Your plane emissions(monthly Average): %.2f kg CO2\n", planeEmissions);
    System.out.printf("Your monthly electricity emissions: %.2f kg CO2\n", electricityEmissions);
    System.out.printf("Your monthly waste emissions: %.2f kg CO2\n", wasteEmissions);
    System.out.printf("Your monthly bus emissions: %.2f kg CO2\n", busEmissions);
    System.out.printf("Your monthly water emissions: %.2f kg CO2\n", waterEmissions);
    System.out.printf("Your monthly spending emissions: %.2f kg CO2\n", spendingEmissions);
    System.out.printf("Your monthly beef consumption: %.2f kg CO2\n", beefEmissions);
    System.out.printf("TOTAL monthly CO2 Emissions: %.2f kg CO₂\n", totalEmissions);

    System.out.println("\n===== The Global Average =====");
    if (totalEmissions < GLOBAL_AVERAGE_EMISSIONS) {
      System.out.printf("✅ Your emissions (%.2f kg CO2) are BELOW the global monthly average (%.2f kg CO₂)!\n", totalEmissions, GLOBAL_AVERAGE_EMISSIONS);
      System.out.println("Great job! Keep up your eco-friendly habits! ");
    } else {
      System.out.printf("❌ Your emissions (%.2f kg CO2) are ABOVE the global monthly average (%.2f kg CO₂).\n", totalEmissions, GLOBAL_AVERAGE_EMISSIONS);
      System.out.println("Consider reducing your carbon footprint by driving less, using energy-efficient appliances, and eating less beef! ");
      }
  }
  
  /***** STATIC METHODS *****/

  public static int getDaysInMonth(String month) {
    switch (month.toLowerCase()) {
        case "january": case "march": case "may": case "july": 
        case "august": case "october": case "december":
            return 31;
        case "april": case "june": case "september": case "november":
            return 30;
        case "february":
            return 28; // if non-leap year
        default:
            return 30; // Default to 30 days if input is invalid
    }
  }


  public static double calculateDrivingEmissions(int dailyDrivingDistance, int daysInMonth) {
    return dailyDrivingDistance * CO2_PER_MILE_CAR * daysInMonth; //Mya
  }

  public static double calculateElectricityEmissions(int dailyElectricityUsage, int daysInMonth) {
    return dailyElectricityUsage * CO2_PER_KWH * daysInMonth; //Janelle
  }

  public static double calculatePlaneEmissions(int yearlyPlaneDistance) {
    return (yearlyPlaneDistance / 12.0) * CO2_PER_MILE_PLANE ; //Janelle
  }

  public static double calculateWasteEmissions(int weeklyWaste) {
    return weeklyWaste * CO2_PER_KG_WASTE * 4 ;// 4 weeks in month (Mya)
  }
  public static double calculateBusEmissions(int dailyBusDistance, int daysInMonth) {
  return dailyBusDistance * CO2_PER_MILE_BUS * daysInMonth; //Alex
  }

  public static double calculateWaterEmissions(int dailyWaterUsage, int daysInMonth) {
  return dailyWaterUsage * CO2_PER_LITER_WATER * daysInMonth; //Alex
  }

  public static double calculateBeefEmissions(int weeklyBeefConsumption) {
    return weeklyBeefConsumption * CO2_PER_KG_BEEF * 4; //Alex
  }

   public static double calculateSpendingEmissions(int weeklySpending) {
    return weeklySpending * (CO2_PER_100DOLLARS / 100) * 4; //Alex
  }
}
