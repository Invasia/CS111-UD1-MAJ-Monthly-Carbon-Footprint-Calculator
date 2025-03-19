/********************************************
*	AUTHORS:	<your names>
* COLLABORATORS: <name of peer, tutor, instructor, anyone else who helped>
*	LAST MODIFIED:	<date of last change>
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

//testing
//testing

public class Main 
{
  /***** CONSTANT SECTION *****/
//public static final String CO2_PER_MILE = "CO2 Per Mile", 
//String CO2_PER_KWH = "CO2 Per KWH",

    public static final double co2PerMileCar = 0.411;   // kg CO2 per mile driven (car)
    public static final double CO2PerKwh = 0.92;         // kg CO2 per kWh of electricity
    public static final double co2PerKgBeef = 36.0;     // kg CO2 per kg of beef
    public static final double co2PerMileBus = 0.15;    // kg CO2 per mile by bus
    public static final double co2perMilePlane = 0.254; // kg CO2 per mile by air travel
    public static final double co2PerLiterWater = 0.0003; // kg CO2 per liter of water
    public static final double co2PerKgWaste = 2.5;     // kg CO2 per kg of waste
    public static final double co2Per100Dollars = 10.0; // kg CO₂ per $100 spent on goods
    public static final double globalAverageEmissions = 4000.0; // kg CO2 per year
    
  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/
  String name, currentMonth;
  int dailyDrivingDistance, dailyElectricityUsage, monthlySpending, weeklyBeefConsumption,dailyBusDistance, yearlyPlaneDistance, dailyWaterUsage, weeklyWaste; 
  double drivingEmissions, electricityEmissions, beefEmissions, busEmissions, planeEmissions, waterEmissions, wasteEmissions, totalEmissions;  

    /***** INITIALIZATION SECTION *****/

    name = UtilityBelt.readString("Enter your name: ", 1, 30);
    currentMonth = UtilityBelt.readString("What is the current Month: ", 3,12);
    dailyDrivingDistance = UtilityBelt.readInt("Enter your daily driving distance in miles: ", 0,500);
    //yearlyPlaneDistance =
    //dailyElectricityUsage = 
    //weeklyWaste =
    //dailyBusDistance =
    //dailyWaterUsage = 
    //weeklySpending = 
    //weeklyBeefConsumption = 

    /***** INTRO SECTION *****/

    /***** PROCESSING SECTION *****/
  
    int daysInMonth = getDaysInMonth(currentMonth);


    drivingEmissions = calculateDrivingEmissions(dailyDrivingDistance, daysInMonth);

    /***** OUTPUT SECTION *****/

    System.out.printf("\n=== Monthly CO2 Emissions Report for %s ===\n", name);
    System.out.printf("Month: %s (%d days)\n", currentMonth, daysInMonth);
    System.out.printf("Your monthly driving emissions: %.2f kg CO2\n", drivingEmissions);
    

    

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

  public static double calculateDrivingEmissions(int miles, int daysInMonth) {
  return miles * co2PerMileCar * daysInMonth;
  }


}
