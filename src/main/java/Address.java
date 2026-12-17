
import enums.Province;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
/**
 * Represents an address containing street number, street name, city, province nad postal code
 *
 * Postal codes are validated before being assigned and are stored in uppercase
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {

    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    /**
     * Checks whether a postal code follows the Canadian postal code format.
     *
     * @param postalCode the postal code to validate.
     * @return true if the postal code follows the required format, false otherwise.
     */
    public static boolean isPostalCodeValid(String postalCode) {

        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        return postalCode.matches("[A-Za-z]\\d[A-Za-z]\\d[A-Za-z]\\d");
    }

    // all argument constructor
    public Address(int streetNo, String street, String city,
                   Province province, String postalCode) {

        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Sets the postal code if it follows the required Canadian format
     * A valid postal code is converted to uppercase. If invalid,
     * the postal code is set to null.
     *
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {

        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.postalCode = null;
        }
    }
}
