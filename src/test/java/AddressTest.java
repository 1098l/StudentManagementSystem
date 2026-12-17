import enums.Province;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Address class.
 */
class AddressTest {

    /**
     * Tests valid and invalid Canadian postal codes.
     */
    @Test
    void isPostalCodeValid_checksPostalCodeFormat() {
        assertTrue(Adress.isPostalCodeValid("A1B2C3"));
        assertTrue(Adress.isPostalCodeValid("a1b2c3"));
        assertFalse(Adress.isPostalCodeValid("123456"));
        assertFalse(Adress.isPostalCodeValid("INVALID"));
        assertFalse(Adress.isPostalCodeValid(null));
    }

    /**
     * Tests construction with a valid postal code.
     */
    @Test
    void constructor_validAddress_createsAddress() {
        Adress address = new Adress(
                123, "Main Street", "Montreal",
                Province.QC, "a1b2c3");

        assertEquals(123, address.getStreetNo());
        assertEquals("Main Street", address.getStreet());
        assertEquals("Montreal", address.getCity());
        assertEquals(Province.QC, address.getProvince());
        assertEquals("A1B2C3", address.getPostalCode());
    }

    /**
     * Tests that an invalid postal code causes default field values.
     */
    @Test
    void constructor_invalidPostalCode_setsDefaultValues() {
        Adress address = new Adress(
                123, "Main Street", "Montreal",
                Province.QC, "INVALID");

        assertEquals(0, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }

    /**
     * Tests postal code setter validation and equality.
     */
    @Test
    void setPostalCodeAndEquals_workCorrectly() {
        Adress first = new Adress(
                123, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        Adress second = new Adress(
                123, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        assertEquals(first, second);

        first.setPostalCode("b2c3d4");
        assertEquals("B2C3D4", first.getPostalCode());

        first.setPostalCode("INVALID");
        assertNull(first.getPostalCode());
    }
}