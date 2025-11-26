import fr.einfolearning.tp2.metiers.TextBuffer;

import org.junit.jupiter.api.Test;



import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
public class TextBufferTest {
    @Test
    public void should_get_correct_to_string_when_instantiate_with_string(){
        //Arrange
        TextBuffer actualTextbuffer=new TextBuffer("je suis un string");
        String expectedString="je suis un string";

        //Act
        String actualString = actualTextbuffer.toString();

        //assert
        assertThat(actualString, equalTo(expectedString));
    }
    @Test
    public void should_insert_at_correct_position_when_given_correct_index(){
        //Arrange
        TextBuffer actualTextbuffer=new TextBuffer("je suis un string");
        String actualStringToInsert= "ENRIKE";
        int actualIndexToInsertAt=2;
        String exprectedString="jeENRIKE suis un string";


        //Act
        actualTextbuffer.ins(actualStringToInsert,actualIndexToInsertAt);
        String actualString=actualTextbuffer.toString();

        //Assert
        assertThat(actualString,equalTo(exprectedString));
    }
    @Test
    public void should_delete_form_param1_to_param2_when_using_del(){
        //Arrange
        TextBuffer actualTextbuffer=new TextBuffer("je suis un string");
        int actualFirstIndex=0;
        int actualSecondIndex=3;
        String expected = "suis un string";

        //Act
        actualTextbuffer.del(actualFirstIndex,actualSecondIndex);
        String actualString=actualTextbuffer.toString();
        //Assert
        assertThat(actualString,is(expected));
    }
    @Test
    public void should_get_correct_substring_when_using_substr_with_correct_params(){
        //Arrange
        TextBuffer actualTextbuffer=new TextBuffer("je suis un string");
        int actualFirstIndex=0;
        int actualSecondIndex=3;
        String expected = "je ";

        //Act
        String actualString=actualTextbuffer.substr(actualFirstIndex,actualSecondIndex);

        //Assert
        assertThat(actualString,is(expected));
    }

}
