# Unit 1 Programming Project #

## Program Overview: ##
The Monthly Carbon Footprint Calculator helps users estimate their carbon emissions based on various activities like driving, electricity consumption, meat consumption, and more. By inputting simple daily and weekly data, this program computes the total carbon emissions and compares it to the global average, offering users insights into their environmental impact.
## Features: ##
- **Driving Emissions:** Calculates CO2 emissions from daily driving distance.
- **Electricity Emissions:** Estimates emissions based on daily electricity usage.
- **Plane Emissions:** Computes emissions from yearly air travel.
- **Waste Emissions:** Accounts for emissions related to weekly waste production.
- **Bus Emissions:** Calculates emissions from daily bus travel.
- **Water Usage:** Estimates CO2 emissions from daily water consumption.
- **Beef Consumption:** Accounts for emissions from beef consumption.
- **Spending Emissions:** Computes emissions based on weekly spending.
## Program Flow: ##
1. Introduction: The program introduces itself to the user.
2. User Inputs: The user is prompted to input their driving distance, electricity usage, beef consumption, and other relevant data.
3. Carbon Emissions Calculation: Based on user inputs, the program computes the CO₂ emissions for each category.
4. Result Display: The program outputs the calculated emissions and compares them to the global monthly average CO₂ emissions.
## Key Calculations: ##
- Driving Emissions: `dailyDrivingDistance * CO2_PER_MILE_CAR * daysInMonth;`
- Electricity Emissions: `dailyElectricityUsage * CO2_PER_KWH * daysInMonth;`
- Plane Emissions: `(yearlyPlaneDistance / 12.0) * CO2_PER_MILE_PLANE;`
- Waste Emissions: `weeklyWaste * CO2_PER_KG_WASTE * 4;`
- Beef Emissions: `weeklyBeefConsumption * CO2_PER_KG_BEEF * 4;`
- Bus Emissions: `dailyBusDistance * CO2_PER_MILE_BUS * daysInMonth;`
- Water Emissions: `dailyWaterUsage * CO2_PER_LITER_WATER * daysInMonth;`
- Spending Emissions: `(weeklySpending / 100) * CO2_PER_100DOLLARS * 4;`
## Global Average Comparison: ##
Once the emissions are calculated, the program compares the user’s results with the global average emissions (391.67 kg CO₂/month) to encourage eco-friendly habits.
## How To Use: ##
1. Clone or download the repository.
2. Run the program in your Java environment.
3. Input the required data (e.g., daily driving distance, electricity usage, etc.).
4. View your monthly CO2 emissions and how they compare to the global average.

## Resources: ##
- From class:
  - OLI Modules 1-7
  - Lab 7 & Lab 8
- For project:
  - [San Diego Regional Plan - EPA](https://www.epa.gov/system/files/documents/2024-03/san-diego-regional-pcap.pdf)
  - [Per capita consumption of beef in the U.S. 2034 | Statista](https://www.statista.com/statistics/183539/per-capita-consumption-of-beef-in-the-us/)
  - [San Diego International Airport - Environmental Affairs](https://www.san.org/Airport-Projects/Environmental-Affairs)

