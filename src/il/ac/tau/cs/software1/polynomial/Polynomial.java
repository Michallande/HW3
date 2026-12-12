package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
private double[] coefficients;

public Polynomial() {
		his.coefficients = new double[] { 0.0 };
}

public Polynomial(double[] coefficients) {
	this.coefficients = new double[coefficients.length];
	for (int i = 0; i < coefficients.length; i++) {
		this.coefficients[i] = coefficients[i];
		}
	}

public int getDegree() {
	int i = this.coefficients.length - 1;
	while (i > 0 && this.coefficients[i] == 0.0) {
		i--;
	}
	return i;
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
		if (n < this.coefficients.length) {
			this.coefficients[n] = c;
		} else if (c != 0.0) {
			double[] newCoefficients = new double[n + 1];
			for (int i = 0; i < this.coefficients.length; i++) {
				newCoefficients[i] = this.coefficients[i];
			}
			newCoefficients[n] = c;
			this.coefficients = newCoefficients;
		}
	}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int m = Math.max(this.coefficients.length, polynomial.coefficients.length);
		double[] newCoefficients = new double[m];
		for (int i = 0; i < m; i++) {
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	public Polynomial multiply(double a) {
		double[] newCoefficients = new double[this.coefficients.length];
		for (int i = 0; i < this.coefficients.length; i++) {
			newCoefficients[i] = this.coefficients[i] * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double summ = 0.0;
		for (int i = 0; i < this.coefficients.length; i++) {
			summ += this.coefficients[i] * Math.pow(x, i);
		}
		return summ;
	}
	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int deg = this.getDegree();
		if (deg == 0) {
			return new Polynomial();
		}
		double[] derivCoefficients = new double[deg];
		for (int i = 1; i <= deg; i++) {
			derivCoefficients[i - 1] = this.coefficients[i] * i;
		}
		return new Polynomial(derivCoefficients);
	}
	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDeriv = this.getFirstDerivation();
		Polynomial secondDeriv = firstDeriv.getFirstDerivation();
		return firstDeriv.computePolynomial(x) == 0.0 && secondDeriv.computePolynomial(x) != 0.0;
	}
}
