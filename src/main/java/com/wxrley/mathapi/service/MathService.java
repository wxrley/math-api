package com.wxrley.mathapi.service;

import org.springframework.stereotype.Service;

/**
 * Contém a lógica de negócio da aplicação.
 * Chamado pelo Controller para processar operações.
 */
@Service
public class MathService {

    /**
     * Valida se os valores recebidos são números finitos.
     * Rejeita NaN e Infinity, que são aceitos pelo Java mas não fazem
     * sentido como entrada em operações matemáticas.
     */
    private void validateFinite(Double... values) {
        for (Double v : values) {
            if (v == null || !Double.isFinite(v)) {
                throw new ArithmeticException("Value must be a finite number.");
            }
        }
    }

    public double sum(Double n1, Double n2) {
        validateFinite(n1, n2);
        return n1 + n2;
    }

    public double subtraction(Double n1, Double n2) {
        validateFinite(n1, n2);
        return n1 - n2;
    }

    public double multiplication(Double n1, Double n2) {
        validateFinite(n1, n2);
        return n1 * n2;
    }

    public double division(Double n1, Double n2) {
        validateFinite(n1, n2);
        if (Double.compare(n2, 0.0) == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return n1 / n2;
    }

    public double squareRoot(Double n) {
        validateFinite(n);
        if (n < 0) {
            throw new ArithmeticException("Square root of a negative number is not allowed.");
        }
        return Math.sqrt(n);
    }

    public double cubeRoot(Double n) {
        validateFinite(n);
        return Math.cbrt(n);
    }

    public double power(Double base, Double exponent) {
        validateFinite(base, exponent);
        if (Double.compare(base, 0.0) == 0 && Double.compare(exponent, 0.0) == 0) {
            throw new ArithmeticException("0 raised to the power of 0 is undefined.");
        }
        if (Double.compare(base, 0.0) == 0 && exponent < 0) {
            throw new ArithmeticException("Zero cannot be raised to a negative exponent.");
        }
        if (base < 0 && Double.compare(exponent, Math.floor(exponent)) != 0) {
            throw new ArithmeticException("Negative base with fractional exponent is not allowed.");
        }
        return Math.pow(base, exponent);
    }

    public double powerOfTen(Double exponent) {
        validateFinite(exponent);
        return Math.pow(10, exponent);
    }

    public String binary(Double n) {
        validateFinite(n);
        if (Double.compare(n, Math.floor(n)) != 0) {
            throw new ArithmeticException("Binary conversion requires an integer value.");
        }
        if (n < 0) {
            throw new ArithmeticException("Binary conversion of a negative number is not allowed.");
        }
        if (n > Integer.MAX_VALUE) {
            throw new ArithmeticException("Value out of integer range.");
        }
        return Integer.toBinaryString(n.intValue());
    }

    public double factorial(Double n) {
        validateFinite(n);
        if (Double.compare(n, Math.floor(n)) != 0) {
            throw new ArithmeticException("Factorial requires an integer value.");
        }
        if (n < 0) {
            throw new ArithmeticException("Factorial of a negative number does not exist.");
        }
        if (n > 170) {
            throw new ArithmeticException("Factorial value exceeds supported range.");
        }

        int num = n.intValue();
        double result = 1;
        for (int i = 2; i <= num; i++) {
            result *= i;
        }
        return result;
    }

    public double piValue() {
        return Math.PI;
    }
}
