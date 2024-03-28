/**
 * Contains a two-argument constructor and three public methods
 *
 * @author Zack Mulholland
 */
public class Root {
    /**
     * The real part of the complex number
     */
    private final double real;

    /**
     * The imaginary part of the complex number
     */
    private final double imaginary;


    /**
     * Two-argument constructor that initializes all the real and imaginary parts of the number
     * @param real The real part of the number
     * @param imaginary The imaginary part of the number
     */
    public Root(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    /**
     * Getter method for real
     * @return The real part of the root
     */
    public double getReal() {
        return real;
    }

    /**
     * Getter method for imaginary
     * @return The imaginary part of the root
     */
    public double getImaginary() {
        return imaginary;
    }

    /**
     * Returns a string of the number in a + bi format
     * @return String representation of the complex number
     */
    @Override
    public String toString() {
        // If the imaginary part isn't zero, have to put it into the string
        if (imaginary != 0) {
            // Dealing with whether the imaginary part is positive or negative
            return String.format("%f %s %fi", real, imaginary > 0 ? "+" : "-",
                    imaginary > 0 ? imaginary : (-1) * imaginary);
        }

        // Else just return the real part
        return String.format("%f", real);
    }
}
