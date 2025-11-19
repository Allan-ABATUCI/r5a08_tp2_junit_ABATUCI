import fr.einfolearning.tp2.metiers.EmacsKillRing;
import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EmacsKillRingTest {
    @Test
    public void should_get_correct_to_string_when_instantiate_with_string() throws EmacsKillRingOverflowException {
        //Arrange
        EmacsKillRing actualEmacsKillRing=new EmacsKillRing();
        actualEmacsKillRing.add("je suis");
        String expectedString="[je suis]";

        //Act
        String actualString = actualEmacsKillRing.toString();

        //assert
        Assertions.assertEquals(actualString,expectedString);

    }
}
