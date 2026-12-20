package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * PIT 100% гарсан ч SpecTest-д байхгүй хосолсон тохиолдлуудыг нэмсэн тестүүд.
 */
class TicketPricingMutationTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "finalPrice({0}, {1}, {2}) = {3}")
    @CsvSource({
        "12, false, 10, 4250",
        "70, false, 10, 3400",
        "70, true, 10, 4080",
        "3, true, 10, 0",
        "30, false, 100, 8500"
    })
    @DisplayName("finalPrice: бүх насны ангид бүлгийн хөнгөлөлт + нэмэгдэл")
    void finalPriceCombinedAcrossAgeClasses(int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }

    @ParameterizedTest(name = "finalPrice({0}, false, 1) -> exception")
    @ValueSource(ints = {-1, 121})
    @DisplayName("finalPrice: хүчингүй нас exception өгнө")
    void finalPriceInvalidAgeThrows(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, false, 1));
    }
}