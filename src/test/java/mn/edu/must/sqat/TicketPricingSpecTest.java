package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Спецификациас (test-design.md) гаргасан EP + BVA тестүүд.
 */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "basePrice({0}) = {1}")
    @CsvSource({
        "0, 0",
        "5, 0",
        "6, 5000",
        "17, 5000",
        "18, 10000",
        "64, 10000",
        "65, 4000",
        "120, 4000"
    })
    @DisplayName("basePrice: ангиудын зааг утгууд (T3-T10)")
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest(name = "basePrice({0}) -> exception")
    @ValueSource(ints = {-1, 121})
    @DisplayName("basePrice: хүчингүй нас (T1, T2)")
    void basePriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age));
    }

    @ParameterizedTest(name = "finalPrice(30, false, {0}) -> exception")
    @ValueSource(ints = {0, -1})
    @DisplayName("finalPrice: groupSize < 1 (T11, T12)")
    void finalPriceInvalidGroupThrows(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest(name = "finalPrice({0}, false, 1) = {1}")
    @CsvSource({
        "30, 10000",
        "12, 5000"
    })
    @DisplayName("finalPrice: энгийн өдөр, ганц хүн (T13)")
    void finalPriceWeekdaySingle(int age, int expected) {
        assertEquals(expected, tp.finalPrice(age, false, 1));
    }

    @ParameterizedTest(name = "finalPrice({0}, true, 1) = {1}")
    @CsvSource({
        "30, 12000",
        "12, 6000",
        "70, 4800",
        "3, 0"
    })
    @DisplayName("finalPrice: амралтын өдрийн яг 20% нэмэгдэл (T14-T17)")
    void finalPriceWeekendSurcharge(int age, int expected) {
        assertEquals(expected, tp.finalPrice(age, true, 1));
    }

    @ParameterizedTest(name = "finalPrice(30, {0}, {1}) = {2}")
    @CsvSource({
        "false, 9, 10000",
        "false, 10, 8500",
        "true, 9, 12000",
        "true, 10, 10200"
    })
    @DisplayName("finalPrice: бүлгийн хөнгөлөлтийн зааг 9/10 (T18-T21)")
    void finalPriceGroupDiscountBoundary(boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, weekend, groupSize));
    }
}