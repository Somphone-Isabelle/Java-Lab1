package p1_converting;

public class Convert {
    static double massResult;
    static double tempResult;

    private static double getKilogramValue(double pounds) {
        return pounds/2.2;
    }

    private static double getPoundValue(double kg) {
        return kg * 2.2;
    }

    private static double getFahrenheitValue(double celsius) {
        return (celsius*9/5) + 32;
    }

    private static double getCelsiusValue(double fahren) {
        return (fahren-32)*5/9;
    }

    public static double getTemperature(double temp, int user_choice)  {
        if (user_choice == 1) {
            tempResult = getFahrenheitValue(temp);
        }
        else if (user_choice == 2) {
            tempResult = getCelsiusValue(temp);
        }
        else {
            System.err.println("Invalid Choice! Only 1 or 2 is allowed");
            tempResult = 0;
        }
        return tempResult;
    }

    public static double getMass(double weight, int user_choice) {
        if (user_choice == 1) {
            massResult = getKilogramValue(weight);
        }
        else if (user_choice == 2) {
            massResult = getPoundValue(weight);
        }
        else {
            System.err.println("Invalid Choice! Only 1 or 2 is allowed");
            massResult = 0;
        }
        return massResult;
    }
}


