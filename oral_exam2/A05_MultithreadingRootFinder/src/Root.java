/**
 *
 *
 * @author Zack Mulholland
 */
public class Root {
    private final double real;

    private final double imaginary;


    /**
     * Two-argument constructor that initializes all the real and imaginary parts of the number
     * @param real
     * @param imaginary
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

    @Override
    public String toString() {
        if (imaginary != 0) {
            return String.format("%f %s %fi", real, imaginary > 0 ? "+" : "-",
                    imaginary > 0 ? imaginary : (-1) * imaginary);
        }

        return String.format("%f", real);
    }
}
