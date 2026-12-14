package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void additionDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.add(5, 3);

        assertEquals(8, resultat);
    }

    @Test
    void soustractionAvecResultatNegatif() {
        Calculator calculator = new Calculator();

        int resultat = calculator.subtract(3, 5);

        assertEquals(-2, resultat);
    }

    @Test
    void multiplicationDeuxEntiers() {
        Calculator calculator = new Calculator();

        int resultat = calculator.multiply(6, 4);

        assertEquals(24, resultat);
    }

    @Test
    void divisionAvecResultatDecimal() {
        Calculator calculator = new Calculator();

        double resultat = calculator.divide(7, 2);

        assertEquals(3.5, resultat, 1e-9);
    }

    @Test
    void calculDuTotal() {
        Calculator calculator = new Calculator();

        double resultat = calculator.calculateTotal(120, 3);

        assertEquals(360.0, resultat, 1e-9);
    }

    @Test
    void applicationRemiseDeDixPourCent() {
        Calculator calculator = new Calculator();

        double resultat = calculator.applyDiscount(500, 10);

        assertEquals(450.0, resultat, 1e-9);
    }

    @Test
    void multiplicationParZero() {
        Calculator calculator = new Calculator();

        int resultat = calculator.multiply(8, 0);

        assertEquals(0, resultat);
    }

    @Test
    void divisionAvecNumerateurNul() {
        Calculator calculator = new Calculator();

        double resultat = calculator.divide(0, 5);

        assertEquals(0.0, resultat, 1e-9);
    }

    @Test
    void divisionParZeroRejetee() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void calculDuTotalAvecPrixNul() {
        Calculator calculator = new Calculator();

        double resultat = calculator.calculateTotal(0, 2);

        assertEquals(0.0, resultat, 1e-9);
    }

    @Test
    void calculDuTotalAvecPrixNegatifRejete() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void calculDuTotalAvecQuantiteNulleRejete() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void applicationRemiseDeZeroPourCent() {
        Calculator calculator = new Calculator();

        double resultat = calculator.applyDiscount(500, 0);

        assertEquals(500.0, resultat, 1e-9);
    }

    @Test
    void applicationRemiseDeCentPourCent() {
        Calculator calculator = new Calculator();

        double resultat = calculator.applyDiscount(500, 100);

        assertEquals(0.0, resultat, 1e-9);
    }

    @Test
    void applicationRemiseAvecMontantNegatifRejetee() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void applicationRemiseAvecTauxNegatifRejetee() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void applicationRemiseAvecTauxSuperieurACentRejetee() {
        Calculator calculator = new Calculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, 101));
    }
}
