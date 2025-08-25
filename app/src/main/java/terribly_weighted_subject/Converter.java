package terribly_weighted_subject;

public class Converter {
    String toPounds(int oz){
        double lbs = oz/16; //This version of "lbs" allows a decimal answer to be used.
        return (lbs + " lbs"); //Returns the value of "lbs".
    }

    String toPoundsAndOunces(int oz){
        int lbs = oz/16; //This version of "lbs" remains an integer as "oz" will be used alongside "lbs".
        int ounces = oz % 16; //Wthatever number of "oz" that cannot be converted to an lbs integer will remain as an oz unit.
        return (lbs + " lbs " + ounces + " oz"); //Returns lbs and oz.
    }
}
