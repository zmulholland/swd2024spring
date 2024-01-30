/**
 *
 *
 * @author Zack Mulholland
 */

class MetricAndEnglishConversion {
    public static boolean isMetric(String unit) {
        if (unit.equals("millimeters") || unit.equals("mm") || unit.equals("centimeters") || unit.equals("cm")
        || unit.equals("meters") || unit.equals("m") || unit.equals("kilometers") || unit.equals("km")) {

        }
        return true;
    }
}