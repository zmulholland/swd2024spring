/**
 *
 *
 * @author Zack Mulholland
 */

class MetricAndEnglishConversion {
    public static boolean isMetric(String unit) {
        // All metric units and abbreviations that the system supports
        if (unit.equals("millimeters") || unit.equals("mm") || unit.equals("centimeters") || unit.equals("cm")
        || unit.equals("meters") || unit.equals("m") || unit.equals("kilometers") || unit.equals("km")
        || unit.equals("milligrams") || unit.equals("mg") || unit.equals("centigrams") || unit.equals("cg")
        || unit.equals("grams") || unit.equals("g") || unit.equals("kilograms") || unit.equals("kg")
        || unit.equals("tonne") || unit.equals("t") || unit.equals("milliliters") || unit.equals("ml")
        || unit.equals("centiliters") || unit.equals("cl") || unit.equals("liters") || unit.equals("l")
        || unit.equals("kiloliters") || unit.equals("kl")) {
            return true;
        }

        return false;
    }
}