package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] co;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.co = new double[1];
		this.co[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.co = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.co[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = this.co.length - 1; i >= 0; i--) {
			if (this.co[i] != 0.0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < this.co.length) {
			return this.co[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.co.length) {
			if (c == 0.0) {
				return;
			}
			// Allocate and copy old coefficients
			double[] newCoefficients = new double[n + 1];
			for (int i = 0; i < this.co.length; i++) {
				newCoefficients[i] = this.co[i];
			}
			// Replace old internal data
			this.co = newCoefficients;
		}
		// Set the new coefficient
		this.co[n] = c;
		// ... you could also shrink the array to berid of trailing zeros
		// (which would allow for a more efficent getDegree() impl.)
		// but who cares?
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		final boolean isLarger = this.co.length >= polynomial.co.length;
		final double[] l = (isLarger) ? this.co : polynomial.co,
			s = (isLarger) ? polynomial.co : this.co;
		double[] sum = new double[l.length];
		for (int i = 0; i < s.length; i++) {
			sum[i] = l[i] + s[i];
		}
		for (int i = s.length; i < l.length; i++) {
			sum[i] = l[i];
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] prod = new double[this.co.length];
		for (int i = 0; i < prod.length; i++) {
			prod[i] = this.co[i] * a;
		}
		return new Polynomial(prod);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double r = .0;
		double prod = 1.0;
		for (int i = 0; i < this.co.length; i++) {
			r += this.co[i] * prod; // a_i \cdot x^i
			prod *= x; // ...looks good enough. An overflow stems from bad user input
		}
		return r;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.co.length == 1) {
			return new Polynomial();
		}

		double[] d = new double[this.co.length - 1];
		for (int i = 1; i < this.co.length; i++) {
			d[i - 1] = i * this.co[i];
		}

		// Could use some cleanup work here too...
		// but 5 points aren't even worth it.
		return new Polynomial(d);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstD = getFirstDerivation(),
			secondD = firstD.getFirstDerivation();
		return firstD.computePolynomial(x) == 0.0 &&
			secondD.computePolynomial(x) != 0.0;
	}
}
