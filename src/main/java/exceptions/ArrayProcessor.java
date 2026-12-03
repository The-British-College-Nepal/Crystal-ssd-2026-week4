
package exceptions;

/**
 * ArrayProcessor provides array manipulation methods.
 *
 * @author mdixon
 */
public class ArrayProcessor {

    /**
     * Gets the length of the given array.
     *
     * @param a the array for which the length is required.
     * @return the length of the array, or 0 if array is null.
     */
    public int getArrayLength(Object[] a) {

        // Check if the array is null
        if (a == null) {
            return 0;
        }

        // Return the length of the array
        return a.length;
    }
}
