/********************************************
*	AUTHORS:	<your names>
* COLLABORATORS: <name of peer, tutor, instructor, anyone else who helped>
*	LAST MODIFIED:	3-18-2025
********************************************/

/********************************************
*	Monthly Carbon FootPrint Calculator!
*********************************************
*	PROGRAM DESCRIPTION:
*	This program calculates a user's monthly carbon dioxide (CO2) emissions 
  based on their daily activities, such as driving, electricity usage, beef consumption, 
  transportation, and spending. It then compares the user's total emissions to the global 
  monthly average and provides feedback on their environmental impact.
*********************************************
*	ALGORITHM:
*	START  
* Get user inputs  
    ASK user for name  
    ASK user for the current month  
    ASK user for daily driving distance (miles)  
    ASK user for yearly plane travel distance (miles)  
    ASK user for daily electricity usage (kWh)  
    ASK user for weekly waste production (kg)  
    ASK user for daily bus travel distance (miles)  
    ASK user for daily water usage (liters)  
    ASK user for weekly spending ($)  
    ASK user for weekly beef consumption (kg)  

* Get the number of days in the given month  
    daysInMonth = getDaysInMonth(currentMonth)  

* Calculate emissions  
    drivingEmissions = dailyDrivingDistance * CO2_PER_MILE_CAR * daysInMonth  
    electricityEmissions = dailyElectricityUsage * CO2_PER_KWH * daysInMonth  
    planeEmissions = (yearlyPlaneDistance / 12) * CO2_PER_MILE_PLANE  
    wasteEmissions = weeklyWaste * CO2_PER_KG_WASTE * 4  
    busEmissions = dailyBusDistance * CO2_PER_MILE_BUS * daysInMonth  
    waterEmissions = dailyWaterUsage * CO2_PER_LITER_WATER * daysInMonth  
    beefEmissions = weeklyBeefConsumption * CO2_PER_KG_BEEF * 4  
    spendingEmissions = (weeklySpending / 100) * CO2_PER_100DOLLARS * 4  

* Calculate total emissions  
    totalEmissions = drivingEmissions + electricityEmissions + planeEmissions +   
                     wasteEmissions + busEmissions + waterEmissions +   
                     beefEmissions + spendingEmissions  

    // Display results  
    PRINT "=== Monthly CO2 Emissions Report ==="  
    PRINT "Month: ", currentMonth, " (", daysInMonth, " days)"  
    PRINT "Driving emissions: ", drivingEmissions, " kg CO2"  
    PRINT "Plane emissions: ", planeEmissions, " kg CO2"  
    PRINT "Electricity emissions: ", electricityEmissions, " kg CO2"  
    PRINT "Waste emissions: ", wasteEmissions, " kg CO2"  
    PRINT "Bus emissions: ", busEmissions, " kg CO2"  
    PRINT "Water emissions: ", waterEmissions, " kg CO2"  
    PRINT "Spending emissions: ", spendingEmissions, " kg CO2"  
    PRINT "Beef consumption emissions: ", beefEmissions, " kg CO2"  
    PRINT "TOTAL monthly CO2 Emissions: ", totalEmissions, " kg CO2"  

    //Compare to global average  
    IF totalEmissions < GLOBAL_AVERAGE_EMISSIONS THEN  
        PRINT "Your emissions are BELOW the global average!"  
    ELSE  
        PRINT "Your emissions are ABOVE the global average!"  
        PRINT "Consider ways to reduce your carbon footprint."  
    ENDIF  
* END
*********************************************
*	STATIC METHODS:
* calculateDrivingEmissions(int dailyDrivingDistance, int daysInMonth)  
 * - Calculates CO₂ emissions from driving. (Mya)  
  
* calculateElectricityEmissions(int dailyElectricityUsage, int daysInMonth)  
 * - Calculates CO₂ emissions from electricity use. (Janelle)  
  
* calculatePlaneEmissions(int yearlyPlaneDistance)  
 * - Calculates monthly CO₂ emissions from air travel. (Janelle)  
  
* calculateWasteEmissions(int weeklyWaste)  
 * - Calculates CO₂ emissions from waste disposal. (Mya)  
  
* calculateBusEmissions(int dailyBusDistance, int daysInMonth)  
 * - Calculates CO₂ emissions from bus travel. (Alex)  
  
* calculateWaterEmissions(int dailyWaterUsage, int daysInMonth)  
 * - Calculates CO₂ emissions from water usage. (Alex)  
  
* calculateBeefEmissions(int weeklyBeefConsumption)  
 * - Calculates CO₂ emissions from beef consumption. (Alex)  
  
* calculateSpendingEmissions(int weeklySpending)  
 * - Calculates CO₂ emissions from spending on clothes. (Alex)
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
    
    /***** INTRO SECTION *****/

    displayIntroduction();

    /***** DECLARATION SECTION *****/

  String name, currentMonth;
  int dailyDrivingDistance, dailyElectricityUsage, weeklySpending, weeklyBeefConsumption, 
      dailyBusDistance, yearlyPlaneDistance, dailyWaterUsage, weeklyWaste; 
  double drivingEmissions, electricityEmissions, beefEmissions, busEmissions, spendingEmissions, 
         planeEmissions, waterEmissions, wasteEmissions, totalEmissions;  

    /***** INITIALIZATION SECTION *****/

    name = UtilityBelt.readString("Enter your name: ", 1, 30);
    currentMonth = UtilityBelt.readString("What is the current month: ", 3,12);
    dailyDrivingDistance = UtilityBelt.readInt("Enter your daily driving distance (in miles): ", 0, 500);
    yearlyPlaneDistance = UtilityBelt.readInt("Enter your yearly plane distace (in miles): ", 0, 5000);
    dailyElectricityUsage = UtilityBelt.readInt("Enter how much electricity you use (in kWh): ", 0, 500);
    weeklyWaste = UtilityBelt.readInt("Enter how much waste (trash) you throw away weekly (in kilograms): ", 0, 500);
    dailyBusDistance = UtilityBelt.readInt("Enter your daily bus distance (in miles): ", 0, 500);
    dailyWaterUsage = UtilityBelt.readInt("Enter how much water you use daily (in liters):", 0, 500);
    weeklySpending = UtilityBelt.readInt("Enter how much money you spend in a week (round to nearest whole dollar): $", 0, 999);
    weeklyBeefConsumption = UtilityBelt.readInt("Enter how much beef you consume in a week (in kilograms):", 0, 200 );

   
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
    System.out.printf("TOTAL monthly CO2 Emissions: %.2f kg CO2\n", totalEmissions);

    System.out.println("\n===== The Global Average =====");
    if (totalEmissions < GLOBAL_AVERAGE_EMISSIONS) {
      System.out.printf("✅ Your emissions (%.2f kg CO2) are BELOW the global monthly average (%.2f kg CO2)!\n", totalEmissions, GLOBAL_AVERAGE_EMISSIONS);
      System.out.println("Great job! Keep up your eco-friendly habits! ");
    } else {
      System.out.printf("❌ Your emissions (%.2f kg CO2) are ABOVE the global monthly average (%.2f kg CO2).\n", totalEmissions, GLOBAL_AVERAGE_EMISSIONS);
      System.out.println("Consider reducing your carbon footprint by driving less, using energy-efficient appliances, and eating less beef! ");
      }
  }
  
  /***** STATIC METHODS *****/

  public static void displayIntroduction() { 
    System.out.println("=================================================");
    System.out.println("🌍 Welcome to the Carbon Footprint Calculator! 🌱");
    System.out.println("This program calculates your monthly CO2 emissions ");
    System.out.println("based on your daily habits, such as driving, electricity use,");
    System.out.println("food consumption, and more.");
    System.out.println("Try to keep your emissions below the global average! ");
    System.out.println("=================================================\n");
    
  }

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
    return dailyDrivingDistance * CO2_PER_MILE_CAR * daysInMonth;
  }

  public static double calculateElectricityEmissions(int dailyElectricityUsage, int daysInMonth) {
    return dailyElectricityUsage * CO2_PER_KWH * daysInMonth;
  }

  public static double calculatePlaneEmissions(int yearlyPlaneDistance) {
    return (yearlyPlaneDistance / 12.0) * CO2_PER_MILE_PLANE ;
  }

  public static double calculateWasteEmissions(int weeklyWaste) {
    return weeklyWaste * CO2_PER_KG_WASTE * 4 ;// 4 weeks in month 
  }
  public static double calculateBusEmissions(int dailyBusDistance, int daysInMonth) {
  return dailyBusDistance * CO2_PER_MILE_BUS * daysInMonth;
  }

  public static double calculateWaterEmissions(int dailyWaterUsage, int daysInMonth) {
  return dailyWaterUsage * CO2_PER_LITER_WATER * daysInMonth; 
  }

  public static double calculateBeefEmissions(int weeklyBeefConsumption) {
    return weeklyBeefConsumption * CO2_PER_KG_BEEF * 4;
  }

   public static double calculateSpendingEmissions(int weeklySpending) {
    return (weeklySpending / 100) * CO2_PER_100DOLLARS * 4;
  }
}
