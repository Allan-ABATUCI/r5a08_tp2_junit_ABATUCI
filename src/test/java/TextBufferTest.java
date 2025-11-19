import fr.einfolearning.tp2.metiers.TextBuffer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextBufferTest {
    @Test
    public void should_get_correct_to_string_when_instantiate_with_string(){
        //Arrange
        TextBuffer actualTextbuffer=new TextBuffer("je suis un string");
        String expectedString="je suis un string";

        //Act
        String actualString = actualTextbuffer.toString();

        //assert
        Assertions.assertEquals(actualString,expectedString);

    }
}
