/**
 *
 *
 * @author Zack Mulholland
 */
public class Root {
    private final double magnitude;

    private final boolean imaginary;


    /**
     * Two-argument constructor that initializes all the magnitudes and "imaginary" signs of the number
     * @param magnitude
     * @param imaginary
     */
    public Root(double magnitude, boolean imaginary) {
        this.magnitude = magnitude;
        this.imaginary = imaginary;
    }

    /**
     * Getter method for rootMagnitude
     * @return The magnitude of the root
     */
    public double getMagnitude() {
        return magnitude;
    }

    /**
     * Getter method for imaginary
     * @return A boolean signifying if the number is imaginary
     */
    public boolean getImaginary() {
        return imaginary;
    }

    @Override
    public String toString() {
        if (imaginary) {
            return String.format("%f%s", magnitude, "i");
        }

        return String.format("%f", magnitude);
    }
}
