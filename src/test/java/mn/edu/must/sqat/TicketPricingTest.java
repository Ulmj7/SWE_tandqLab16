package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TicketPricingTest {

    private final TicketPricing tp = new TicketPricing();

    @Test
    @DisplayName("basePrice: багачууд (3 нас) үнэгүй")
    void toddlerFree() {
        assertEquals(0, tp.basePrice(3));
    }

    @Test
    @DisplayName("basePrice: хүүхэд (12 нас) 5000")
    void childPrice() {
        assertEquals(5000, tp.basePrice(12));
    }

    @Test
    @DisplayName("basePrice: том хүн (30 нас) 10000")
    void adultPrice() {
        assertEquals(10000, tp.basePrice(30));
    }

    @Test
    @DisplayName("basePrice: ахмад (70 нас) 4000")
    void seniorPrice() {
        assertEquals(4000, tp.basePrice(70));
    }

    @Test
    @DisplayName("basePrice: сөрөг нас exception")
    void negativeAgeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("basePrice: 0 нас хүчинтэй бөгөөд үнэгүй")
    void newbornTicketIsFree() {
        assertEquals(0, tp.basePrice(0));
    }

    @ParameterizedTest(name = "basePrice({0}) = {1}")
    @CsvSource({"5, 0", "6, 5000", "17, 5000", "18, 10000", "64, 10000", "65, 4000", "120, 4000"})
    void basePriceAtAgeBoundaries(int age, int expectedPrice) {
        assertEquals(expectedPrice, tp.basePrice(age));
    }

    @Test
    @DisplayName("basePrice: 121 нас хүчингүй")
    void ageAboveMaximumThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @ParameterizedTest(name = "finalPrice({0}, {1}, {2}) rejects invalid age")
    @CsvSource({"-1, false, 1", "121, true, 10"})
    void finalPriceRejectsInvalidAge(int age, boolean weekend, int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, weekend, groupSize));
    }

    @Test
    @DisplayName("finalPrice: сөрөг бүлгийн хэмжээ хүчингүй")
    void negativeGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, -1));
    }

    @Test
    @DisplayName("finalPrice: groupSize 0 exception")
    void zeroGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("finalPrice: амралтын өдөр нэг том хүний тасалбар 12000")
    void oneAdultTicketCosts12000OnWeekend() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    @ParameterizedTest(name = "finalPrice(30, false, {0}) = {1}")
    @CsvSource({"1, 10000", "9, 10000", "11, 8500"})
    void adultPriceOnWeekday(int groupSize, int expectedPrice) {
        assertEquals(expectedPrice, tp.finalPrice(30, false, groupSize));
    }

    @Test
    @DisplayName("finalPrice: 10 хүний бүлэг, энгийн өдөр 8500")
    void groupDiscountWeekday() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @ParameterizedTest(name = "finalPrice({0}, true, {1}) = {2}")
    @CsvSource({
        "30, 9, 12000", "30, 10, 10200", "30, 11, 10200",
        "5, 10, 0", "6, 10, 5100", "65, 10, 4080"
    })
    void weekendPriceWithGroupDiscountBoundary(int age, int groupSize, int expectedPrice) {
        assertEquals(expectedPrice, tp.finalPrice(age, true, groupSize));
    }
}
