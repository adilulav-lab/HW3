package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;

	public Polynomial() {
        this.coefficients = new double[]{0.0};
    }


    public Polynomial(double[] coefficients) {
        int degree = coefficients.length - 1;
        while (degree > 0 && coefficients[degree] == 0.0) {
            degree--;
        }
        this.coefficients = new double[degree + 1];
        for (int i = 0; i <= degree; i++) {
            this.coefficients[i] = coefficients[i];
        }
    }

    public int getDegree() {
        return this.coefficients.length - 1;
    }


    public double getCoefficient(int n) {
        if (n >= this.coefficients.length) {
            return 0.0;
        }
        return this.coefficients[n];
    }

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length) {
			if (c == 0.0) {
				return; }
        this.coefficients = Arrays.copyOf(this.coefficients, n + 1);
        this.coefficients[n] = c; }
     else {
        this.coefficients[n] = c;
        if (n == this.coefficients.length - 1 && c == 0.0) {
            int newDegree = this.coefficients.length - 1;
            while (newDegree > 0 && this.coefficients[newDegree] == 0.0) {
                newDegree--;
            }
            this.coefficients = Arrays.copyOf(this.coefficients, newDegree + 1);
        }
    }
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] result = new double[maxDegree + 1];
		
		for (int i = 0; i <= maxDegree; i++) {
			result[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(result);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0) {
        return new Polynomial();}
		double[] result = new double[this.coefficients.length];
		for (int i = 0; i < this.coefficients.length; i++) {
			result[i] = this.coefficients[i] * a;
		}
    
    	return new Polynomial(result);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int i = this.coefficients.length - 1; i >= 0; i--) {
			result = result * x + this.coefficients[i];
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0) {
        return new Polynomial();
		}
		double[] derived = new double[this.coefficients.length - 1];
		for (int i = 1; i < this.coefficients.length; i++) {
			derived[i - 1] = i * this.coefficients[i];
		}
		return new Polynomial(derived);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();
		
		return firstDerivative.computePolynomial(x) == 0.0 
			&& secondDerivative.computePolynomial(x) != 0.0;
		}
}
